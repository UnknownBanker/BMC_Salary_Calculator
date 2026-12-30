package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** BMC वेतन: ६०% आणि ६३% DA तुलना. */
object BmcSalary63DaCalculator {
    const val calculatorId = 2
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values.requiredDouble("basic")
        val ta = values.requiredDouble("ta")
        val wa = values.requiredDouble("wa")
        require(basic >= 0 && ta >= 0 && wa >= 0) { "वेतन आणि भत्ते ऋण असू शकत नाहीत." }
        val hra = basic * 0.30
        val gross60 = basic + basic * 0.60 + hra + ta + wa
        val gross63 = basic + basic * 0.63 + hra + ta + wa
        val increase = gross63 - gross60
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "६०% DA एकूण वेतन" to money(gross60),
            "६३% DA एकूण वेतन" to money(gross63),
            "TA" to money(ta),
            "धुलाई भत्ता (WA)" to money(wa),
            "मासिक वाढ (६०% ते ६३% DA)" to money(increase),
            "६३% DA सह एकूण वेतन" to money(gross63),
            "४ महिन्यांची थकबाकी" to money(increase * 4)
        ))
    }
}
