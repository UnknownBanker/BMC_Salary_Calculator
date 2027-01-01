package `in`.bmcsalary.calculator.cals

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/** भारतीय पद्धतीने रुपये आणि हजार/लाख विभाजक दाखवते. */
internal object IndianCurrency {
    private fun groupedDigits(value: Double, pattern: String): String {
        val decimalFormat = DecimalFormat(pattern, DecimalFormatSymbols(Locale.US))
        val digits = decimalFormat.format(kotlin.math.abs(value)).substringBefore(".")
        if (digits.length <= 3) return digits
        val lastThree = digits.takeLast(3)
        val remaining = digits.dropLast(3)
        val groupsFromRight = remaining.reversed().chunked(2)
        val leadingGroups = groupsFromRight.asReversed().joinToString(",") { it.reversed() }
        return "$leadingGroups,$lastThree"
    }

    fun format(amount: Double): String {
        val negative = amount < 0
        val decimalFormat = DecimalFormat("0.00", DecimalFormatSymbols(Locale.US))
        val formatted = decimalFormat.format(kotlin.math.abs(amount))
        val parts = formatted.split(".")
        val grouped = groupedDigits(kotlin.math.abs(amount), "0")
        return (if (negative) "-₹" else "₹") + grouped + "." + parts[1]
    }

    /** Increment सारख्या पूर्ण रुपयांच्या निकालांसाठी दशांश न दाखवता भारतीय गटांकन. */
    fun formatWhole(amount: Double): String {
        val negative = amount < 0
        val grouped = groupedDigits(kotlin.math.abs(amount), "0")
        return (if (negative) "-₹" else "₹") + grouped
    }
}
