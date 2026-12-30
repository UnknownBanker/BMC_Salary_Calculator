package `in`.bmcsalary.calculator.cals

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/** भारतीय पद्धतीने रुपये आणि हजार/लाख विभाजक दाखवते. */
internal object IndianCurrency {
    private val decimalFormat = DecimalFormat("0.00", DecimalFormatSymbols(Locale.US))

    fun format(amount: Double): String {
        val negative = amount < 0
        val formatted = decimalFormat.format(kotlin.math.abs(amount))
        val parts = formatted.split(".")
        val digits = parts[0]
        val grouped = if (digits.length <= 3) {
            digits
        } else {
            val lastThree = digits.takeLast(3)
            val remaining = digits.dropLast(3)
            val groupsFromRight = remaining.reversed().chunked(2)
            val leadingGroups = groupsFromRight.asReversed().joinToString(",") { it.reversed() }
            "$leadingGroups,$lastThree"
        }
        return (if (negative) "-₹" else "₹") + grouped + "." + parts[1]
    }
}
