package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** निवृत्तीवेतनावर सध्याचा निश्चित ६३% DA लागू करून अंदाज. */
object BmcPensionersDaCalculator {
    const val calculatorId = 13
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val pension = values.requiredDouble("pension")
        require(pension >= 0) { "मूळ निवृत्तीवेतन ऋण असू शकत नाही." }
        val da = pension * 0.63
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "DA (६३%)" to money(da),
            "६३% DA सह मासिक निवृत्तीवेतन" to money(pension + da)
        ))
    }
}
