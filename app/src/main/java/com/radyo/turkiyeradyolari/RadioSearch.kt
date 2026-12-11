package com.radyo.turkiyeradyolari

import java.text.Normalizer
import java.util.Locale

/** Telefon, TV ve Android Auto için tek ve tutarlı radyo arama kuralı. */
object RadioSearch {
    private val turkishLocale = Locale.forLanguageTag("tr-TR")
    private val combiningMarks = Regex("\\p{M}+")
    private val separators = Regex("[^a-z0-9]+")

    fun normalize(value: String): String = Normalizer
        .normalize(value.lowercase(turkishLocale).replace('ı', 'i'), Normalizer.Form.NFD)
        .replace(combiningMarks, "")
        .replace(separators, " ")
        .trim()
        .replace(Regex("\\s+"), " ")

    fun matches(radio: Radio, query: String): Boolean {
        val words = normalize(query).split(' ').filter(String::isNotBlank)
        if (words.isEmpty()) return true

        val searchable = normalize(
            listOf(radio.name, radio.frequency, radio.location, radio.content, radio.website)
                .joinToString(" ")
        )
        return words.all(searchable::contains)
    }

    /** Tam ad ve ad başlangıcı TV aramasında daima ilk sırada görünür. */
    fun score(radio: Radio, query: String): Int {
        if (!matches(radio, query)) return 0
        val normalizedQuery = normalize(query)
        val normalizedName = normalize(radio.name)
        val nameWords = normalizedName.split(' ')
        return when {
            normalizedName == normalizedQuery -> 1000
            normalizedName.startsWith("$normalizedQuery ") -> 900
            nameWords.any { it == normalizedQuery } -> 850
            nameWords.any { it.startsWith(normalizedQuery) } -> 800
            normalizedName.contains(normalizedQuery) -> 700
            else -> 100
        }
    }
}
