package com.radyo.turkiyeradyolari

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StationClassifierTest {
    @Test
    fun turkishLanguageDoesNotMakeForeignStationTurkish() {
        val radio = radio(
            name = "Çınar FM 91.8",
            content = "Türkçe haber ve müzik",
            location = "Gümülcine, Yunanistan",
            website = "https://www.cinarfm.gr/"
        )

        assertFalse(StationClassifier.isFromTurkey(radio))
    }

    @Test
    fun websiteWordDoesNotPutPopStationInRockCategory() {
        val radio = radio(
            name = "Pop FM",
            content = "Pop müzik ve güncel hitler",
            location = "Berlin, Almanya",
            website = "https://rocking-example.test/"
        )

        assertFalse(StationClassifier.isRockOrMetal(radio))
    }

    @Test
    fun secondaryRockWordDoesNotTurnPrimaryPopStationIntoRock() {
        val radio = radio("Mixed Hits", "Pop ve rock", "İstanbul, Türkiye")

        assertFalse(StationClassifier.isRockOrMetal(radio))
    }

    @Test
    fun rockContentIsIncluded() {
        assertTrue(StationClassifier.isRockOrMetal(radio("Hard Rock FM", "Hard rock ve metal", "ABD")))
    }

    @Test
    fun multiCountryLocationUsesFirstDisplayedCountry() {
        val radio = radio("Japan Canada Radio", "Pop", "Japonya / Kanada")

        assertEquals("jp", StationInfoLocalizer.countryCode(radio, radio.location))
    }

    @Test
    fun newlySupportedCountryHasFlagCode() {
        val radio = radio("Radio 9", "Karma", "Paramaribo, Surinam")

        assertEquals("sr", StationInfoLocalizer.countryCode(radio, radio.location))
    }

    private fun radio(
        name: String,
        content: String,
        location: String,
        website: String = ""
    ) = Radio(name, "https://example.test/stream", 0, website = website, content = content, location = location)
}
