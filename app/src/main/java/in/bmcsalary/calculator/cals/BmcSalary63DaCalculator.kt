package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** BMC वेतन: ६०% आणि ६३% DA तुलना. */
object BmcSalary63DaCalculator {
    const val calculatorId = 2
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values["basic"]?.toDoubleOrNull() ?: 0.0
        val ta = values["ta"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && ta >= 0) { "वेतन आणि TA ऋण असू शकत नाही." }
        val hra = basic * 0.30
        val gross60 = basic + basic * 0.60 + hra + ta
        val gross63 = basic + basic * 0.63 + hra + ta
        val increase = gross63 - gross60
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "६०% DA एकूण वेतन" to money(gross60),
            "६३% DA एकूण वेतन" to money(gross63),
            "मासिक वाढ" to money(increase),
            "४ महिन्यांची थकबाकी" to money(increase * 4)
        ))
    }
}
