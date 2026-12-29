package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.roundToLong

/** जुलै २०२६ वार्षिक वेतनवाढ. */
object July2026IncrementCalculator {
    const val calculatorId = 3
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values["basic"]?.toDoubleOrNull() ?: 0.0
        val rate = values["rate"]?.toDoubleOrNull() ?: 3.0
        require(basic >= 0 && rate in 0.0..100.0) { "मूळ वेतन किंवा वाढीचा दर तपासा." }
        val increment = (basic * rate / 100.0).roundToLong().toDouble()
        fun money(v: Double) = IndianCurrency.format(v)
        return CalcResult(spec.name, listOf(
            "वाढीचा दर" to "%.2f%%".format(rate),
            "वाढीची रक्कम" to money(increment),
            "वाढीनंतरचे मूळ वेतन" to money(basic + increment)
        ))
    }
}
