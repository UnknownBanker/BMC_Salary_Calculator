package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** July2026IncrementCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object July2026IncrementCalculator {
    const val calculatorId: Int = 3
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to July2026IncrementCalculator" }
        return calculateLegacy(spec, values)
    }
}
