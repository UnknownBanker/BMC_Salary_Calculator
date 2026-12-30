package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** BMC 7th CPC LTA amount based on the official calculator's Basic Pay slabs. */
object SeventhCpcLtaCalculator {
    const val calculatorId = 5

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values.requiredDouble("basic")
        require(basic >= 0.0) { "मूळ वेतन ऋण असू शकत नाही." }

        val ltaAmount = when {
            basic <= 27200.0 -> 7875.0
            basic <= 39100.0 -> 9000.0
            basic <= 42700.0 -> 10125.0
            basic <= 50400.0 -> 13500.0
            basic <= 59600.0 -> 14625.0
            else -> 15750.0
        }
        fun money(value: Double) = "₹%,.2f".format(value)

        return CalcResult(spec.name, listOf(
            "मूळ वेतन" to money(basic),
            "LTA रक्कम" to money(ltaAmount)
        ))
    }
}
