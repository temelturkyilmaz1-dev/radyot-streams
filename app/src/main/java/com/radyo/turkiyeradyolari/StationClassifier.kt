package com.radyo.turkiyeradyolari

import java.text.Normalizer
import java.util.Locale

/** Telefon ve TV listelerinde aynı ülke ve tür kurallarını kullanır. */
object StationClassifier {
    fun isFromTurkey(radio: Radio): Boolean {
        val location = StationInfoResolver.resolve(radio).location
        return StationInfoLocalizer.countryCode(radio, location) == "tr"
    }

    fun isRockOrMetal(radio: Radio): Boolean {
        val name = fold(radio.name)
        val content = fold(radio.content)
        val primaryGenre = content.split(Regex("[,;/•]|\\s+(?:ve|and|und)\\s+"), limit = 2).firstOrNull().orEmpty()
        return NAME_MARKERS.any(name::contains) || ROCK_TERMS.any { term -> containsTerm(primaryGenre, term) }
    }

    private fun containsTerm(value: String, term: String): Boolean =
        Regex("(?:^|\\s)${Regex.escape(term)}(?:$|\\s)").containsMatchIn(value)

    private fun fold(value: String): String = Normalizer
        .normalize(value.lowercase(Locale.forLanguageTag("tr-TR")).replace('ı', 'i'), Normalizer.Form.NFD)
        .replace(Regex("\\p{M}+"), "")
        .replace(Regex("[^a-z0-9]+"), " ")
        .trim()

    private val ROCK_TERMS = listOf(
        "rock", "metal", "alternative rock", "hard rock", "classic rock",
        "heavy metal", "thrash", "death metal", "black metal", "grunge", "punk"
    )
    private val NAME_MARKERS = listOf("rock", "metal", "grunge", "punk")
}
