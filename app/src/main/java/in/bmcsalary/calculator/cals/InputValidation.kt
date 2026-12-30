package `in`.bmcsalary.calculator.cals

/**
 * Reads a required numeric input and rejects blank, malformed and non-finite values.
 * Optional fields should use optionalDouble with an explicit, documented default.
 */
internal fun Map<String, String>.requiredDouble(key: String): Double {
    val label = mapOf(
        "basic" to "मूळ वेतन", "da" to "DA दर", "ta" to "प्रवास भत्ता",
        "pension" to "मूळ निवृत्तीवेतन", "income" to "वार्षिक उत्पन्न",
        "deduction" to "वजावट", "oldDed" to "जुन्या पद्धतीतील वजावट",
        "newDed" to "नव्या पद्धतीतील वजावट", "years" to "सेवा वर्षे",
        "elDays" to "EL दिवस", "hplDays" to "HPL दिवस",
        "rate" to "दर", "months" to "महिने", "claim" to "दावा रक्कम",
        "interestPaid" to "भरलेले व्याज", "commuted" to "कम्युटेशन पर्याय",
        "fitment" to "फिटमेंट गुणक", "rounding" to "राउंडिंग युनिट",
        "commutationFactor" to "कम्युटेशन फॅक्टर"
    )[key] ?: key
    val raw = this[key]?.trim()
        ?: throw IllegalArgumentException("$label उपलब्ध नाही.")
    if (raw.isEmpty()) throw IllegalArgumentException("$label भरा.")
    val value = raw.toDoubleOrNull()
        ?: throw IllegalArgumentException("$label साठी वैध संख्या भरा.")
    require(value.isFinite()) { "$label साठी मर्यादित संख्या भरा." }
    return value
}

/** Blank optional values use the documented default; malformed values are rejected. */
internal fun Map<String, String>.optionalDouble(key: String, default: Double): Double {
    val raw = this[key]?.trim()
    if (raw.isNullOrEmpty()) return default
    val value = raw.toDoubleOrNull()
        ?: throw IllegalArgumentException("${key} साठी वैध संख्या भरा.")
    require(value.isFinite()) { "${key} साठी मर्यादित संख्या भरा." }
    return value
}
