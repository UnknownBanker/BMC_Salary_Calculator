package `in`.bmcsalary.calculator.cals

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/** भारतीय पद्धतीने रुपये आणि हजार/लाख विभाजक दाखवते. */
internal object IndianCurrency {
    private fun groupDigits(digits: String): String {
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
        val parts = decimalFormat.format(kotlin.math.abs(amount)).split(".")
        val grouped = groupDigits(parts[0])
        return (if (negative) "-₹" else "₹") + grouped + "." + parts[1]
    }

    /** Increment सारख्या पूर्ण रुपयांच्या निकालांसाठी दशांश न दाखवता भारतीय गटांकन. */
    fun formatWhole(amount: Double): String {
        val negative = amount < 0
        val whole = DecimalFormat("0", DecimalFormatSymbols(Locale.US))
            .format(kotlin.math.abs(amount))
        return (if (negative) "-₹" else "₹") + groupDigits(whole)
    }
}
