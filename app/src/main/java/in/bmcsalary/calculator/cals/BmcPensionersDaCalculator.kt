package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** पेन्शनर DA तुलना: दिलेल्या पानावरील ५८% विरुद्ध ६०% मॉडेल. */
object BmcPensionersDaCalculator {
    const val calculatorId = 13
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val pension = values["pension"]?.toDoubleOrNull() ?: 0.0
        require(pension >= 0) { "मूळ निवृत्तीवेतन ऋण असू शकत नाही." }
        val da58 = pension * 0.58
        val da60 = pension * 0.60
        val increase = da60 - da58
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "५८% DA सह निवृत्तीवेतन" to money(pension + da58),
            "६०% DA सह निवृत्तीवेतन" to money(pension + da60),
            "मासिक वाढ" to money(increase),
            "४ महिन्यांची थकबाकी" to money(increase * 4)
        ))
    }
}
