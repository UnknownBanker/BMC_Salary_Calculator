package `in`.bmcsalary.calculator.cals

internal fun Map<String, String>.requiredPositive(key: String): Double {
    val value = this[key]?.trim()?.toDoubleOrNull()
        ?: throw IllegalArgumentException("आवश्यक रक्कम किंवा कालावधी भरा.")
    require(value.isFinite() && value > 0.0) { "रक्कम आणि कालावधी शून्यापेक्षा जास्त असावा." }
    return value
}

internal fun Map<String, String>.requiredNonNegative(key: String): Double {
    val value = this[key]?.trim()?.toDoubleOrNull()
        ?: throw IllegalArgumentException("आवश्यक रक्कम भरा.")
    require(value.isFinite() && value >= 0.0) { "रक्कम ऋण असू शकत नाही." }
    return value
}

internal fun Map<String, String>.requiredRate(key: String): Double {
    val value = this[key]?.trim()?.toDoubleOrNull()
        ?: throw IllegalArgumentException("अपेक्षित वार्षिक दर भरा.")
    require(value.isFinite() && value in 0.0..100.0) { "दर ० ते १०० टक्क्यांदरम्यान असावा." }
    return value
}

internal fun Map<String, String>.requiredWholePositive(key: String, minimum: Int, maximum: Int): Int {
    val value = this[key]?.trim()?.toDoubleOrNull()
        ?: throw IllegalArgumentException("पूर्ण संख्येतील कालावधी भरा.")
    require(value.isFinite() && value % 1.0 == 0.0 && value >= minimum && value <= maximum) {
        "कालावधी पूर्ण संख्येत आणि अनुमत मर्यादेत असावा."
    }
    return value.toInt()
}
