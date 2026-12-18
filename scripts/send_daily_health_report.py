#!/usr/bin/env python3
import datetime as dt
import html
import json
import os
import smtplib
from email.message import EmailMessage
from pathlib import Path
from zoneinfo import ZoneInfo

HEALTH = Path("health.json")
EVENTS = Path("health-events.json")
ISTANBUL = ZoneInfo("Europe/Istanbul")


def required(name):
    value = os.environ.get(name, "").strip()
    if not value:
        raise SystemExit(f"Gerekli gizli değer eksik: {name}")
    return value


def event_time(value):
    return dt.datetime.fromisoformat(value.replace("Z", "+00:00"))


def main():
    health = json.loads(HEALTH.read_text(encoding="utf-8"))
    events = []
    if EVENTS.exists():
        loaded = json.loads(EVENTS.read_text(encoding="utf-8"))
        if isinstance(loaded, list):
            events = loaded

    now = dt.datetime.now(dt.timezone.utc)
    since = now - dt.timedelta(hours=24)
    recovered = sorted(
        (
            item for item in events
            if item.get("type") == "recovered"
            and event_time(item.get("at", "1970-01-01T00:00:00Z")) >= since
        ),
        key=lambda item: item.get("name", "").casefold(),
    )
    offline = sorted(
        (
            item for item in health.get("stations", {}).values()
            if item.get("status") == "offline"
        ),
        key=lambda item: item.get("name", "").casefold(),
    )

    local_date = now.astimezone(ISTANBUL).strftime("%d.%m.%Y")
    subject = f"RadiOnline günlük yayın raporu — {local_date}"

    offline_names = [item.get("name", "Bilinmeyen radyo") for item in offline]
    recovered_names = [item.get("name", "Bilinmeyen radyo") for item in recovered]
    text_lines = [
        f"RadiOnline günlük yayın raporu — {local_date}",
        "",
        f"Şu anda yayını olmayan radyolar: {len(offline_names)}",
        *([f"- {name}" for name in offline_names] or ["- Yok"]),
        "",
        f"Son 24 saatte yeniden çalışan radyolar: {len(recovered_names)}",
        *([f"- {name}" for name in recovered_names] or ["- Yok"]),
        "",
        "Not: Bir radyo ancak üç ardışık kontrolde başarısız olursa yayını yok sayılır.",
    ]

    def html_list(names):
        if not names:
            return "<p>Yok</p>"
        return "<ul>" + "".join(f"<li>{html.escape(name)}</li>" for name in names) + "</ul>"

    html_body = f"""
    <h2>RadiOnline günlük yayın raporu — {html.escape(local_date)}</h2>
    <h3>Şu anda yayını olmayan radyolar: {len(offline_names)}</h3>
    {html_list(offline_names)}
    <h3>Son 24 saatte yeniden çalışan radyolar: {len(recovered_names)}</h3>
    {html_list(recovered_names)}
    <p><small>Bir radyo ancak üç ardışık kontrolde başarısız olursa yayını yok sayılır.</small></p>
    """

    username = required("SMTP_USERNAME")
    message = EmailMessage()
    message["Subject"] = subject
    message["From"] = username
    message["To"] = required("REPORT_RECIPIENT")
    message.set_content("\n".join(text_lines))
    message.add_alternative(html_body, subtype="html")

    host = os.environ.get("SMTP_HOST", "").strip() or "smtp.gmail.com"
    port = int(os.environ.get("SMTP_PORT", "").strip() or "465")
    with smtplib.SMTP_SSL(host, port, timeout=30) as smtp:
        smtp.login(username, required("SMTP_APP_PASSWORD"))
        smtp.send_message(message)


if __name__ == "__main__":
    main()
