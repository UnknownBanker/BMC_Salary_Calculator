package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** AgeCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object AgeCalculator {
    const val calculatorId: Int = 17
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to AgeCalculator" }
        return calculateLegacy(spec, values)
    }
}
