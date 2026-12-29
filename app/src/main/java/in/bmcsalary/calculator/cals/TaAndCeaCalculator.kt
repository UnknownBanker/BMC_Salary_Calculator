package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** TaAndCeaCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object TaAndCeaCalculator {
    const val calculatorId: Int = 12
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to TaAndCeaCalculator" }
        return calculateLegacy(spec, values)
    }
}
