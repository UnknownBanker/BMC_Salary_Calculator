package `in`.bmcsalary.calculator

/** Stores and restores calculation history using one consistent separator. */
internal object CalculationHistory {
    private const val SEPARATOR = "\n---\n"
    private const val LEGACY_SEPARATOR = "\\n<<<ENTRY>>>\\n"

    fun decode(serialized: String): List<String> =
        serialized.replace(LEGACY_SEPARATOR, SEPARATOR)
            .split(SEPARATOR)
            .filter { it.isNotBlank() }

    fun encode(entries: List<String>): String = entries.joinToString(SEPARATOR)
}
