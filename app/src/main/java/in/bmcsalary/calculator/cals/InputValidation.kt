package `in`.bmcsalary.calculator.cals

/**
 * Reads a required numeric input and rejects blank, malformed and non-finite values.
 * Optional fields should use optionalDouble with an explicit, documented default.
 */
private fun inputLabel(key: String): String = mapOf(
        "basic" to "मूळ वेतन", "da" to "DA दर", "ta" to "प्रवास भत्ता",
        "pension" to "मूळ निवृत्तीवेतन", "income" to "वार्षिक उत्पन्न",
        "deduction" to "वजावट", "oldDed" to "जुन्या पद्धतीतील वजावट",
        "newDed" to "नव्या पद्धतीतील वजावट", "years" to "सेवा वर्षे",
        "elDays" to "EL दिवस", "hplDays" to "HPL दिवस",
        "rate" to "दर", "months" to "महिने", "claim" to "दावा रक्कम",
        "interestPaid" to "भरलेले व्याज", "commuted" to "कम्युटेशन पर्याय",
        "fitment" to "फिटमेंट गुणक",
        "commutationFactor" to "कम्युटेशन फॅक्टर",
        "avg10Basic" to "१० महिन्यांचे सरासरी पात्र वेतन",
        "gratuityWage" to "PG Act पात्र वेतन",
        "payLevel" to "पे-लेव्हल",
        "resident" to "निवासी करदाता स्थिती",
        "bp7j16" to "जानेवारी २०१६ चे ७वे मूळ वेतन",
        "bp6j16" to "जानेवारी २०१६ चे ६वे मूळ वेतन",
        "grpJ16" to "जानेवारी २०१६ ग्रेड पे",
        "bp7j16b" to "जुलै २०१६ चे ७वे मूळ वेतन",
        "bp6j16b" to "जुलै २०१६ चे ६वे मूळ वेतन",
        "grpJ16b" to "जुलै २०१६ ग्रेड पे",
        "bp7j17" to "जुलै २०१७ चे ७वे मूळ वेतन",
        "bp6j17" to "जुलै २०१७ चे ६वे मूळ वेतन",
        "grpJ17" to "जुलै २०१७ ग्रेड पे",
        "bp7j18" to "जुलै २०१८ चे ७वे मूळ वेतन",
        "bp6j18" to "जुलै २०१८ चे ६वे मूळ वेतन",
        "grpJ18" to "जुलै २०१८ ग्रेड पे"
    )[key] ?: key

internal fun Map<String, String>.requiredDouble(key: String): Double {
    val label = inputLabel(key)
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
    val label = inputLabel(key)
    val raw = this[key]?.trim()
    if (raw.isNullOrEmpty()) return default
    val value = raw.toDoubleOrNull()
        ?: throw IllegalArgumentException("$label साठी वैध संख्या भरा.")
    require(value.isFinite()) { "$label साठी मर्यादित संख्या भरा." }
    return value
}
