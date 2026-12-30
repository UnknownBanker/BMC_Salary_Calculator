package `in`.bmcsalary.calculator.cals

/**
 * Reads a required numeric input and rejects blank, malformed and non-finite values.
 * Optional fields should use optionalDouble with an explicit, documented default.
 */
internal fun Map<String, String>.requiredDouble(key: String): Double {
    val raw = this[key]?.trim()
        ?: throw IllegalArgumentException("${key} हे आवश्यक इनपुट उपलब्ध नाही.")
    if (raw.isEmpty()) throw IllegalArgumentException("${key} हे आवश्यक इनपुट भरा.")
    val value = raw.toDoubleOrNull()
        ?: throw IllegalArgumentException("${key} साठी वैध संख्या भरा.")
    require(value.isFinite()) { "${key} साठी मर्यादित संख्या भरा." }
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
