package `in`.bmcsalary.calculator.cals

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/** भारतीय पद्धतीने रुपये आणि हजार/लाख विभाजक दाखवते. */
internal object IndianCurrency {
    private val format = DecimalFormat(`#,##,##0.00`, DecimalFormatSymbols(Locale("en", "IN")))
    fun format(amount: Double): String = "₹" + format.format(amount)
}
