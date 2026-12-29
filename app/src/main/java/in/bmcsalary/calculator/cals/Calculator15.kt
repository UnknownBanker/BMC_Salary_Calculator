package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** DaWithCommutation साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator15 {
    const val calculatorId: Int = 15
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator15" }
        return calculateLegacy(spec, values)
    }
}
