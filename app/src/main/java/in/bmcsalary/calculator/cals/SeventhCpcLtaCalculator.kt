package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** SeventhCpcLtaCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object SeventhCpcLtaCalculator {
    const val calculatorId: Int = 6
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to SeventhCpcLtaCalculator" }
        return calculateLegacy(spec, values)
    }
}
