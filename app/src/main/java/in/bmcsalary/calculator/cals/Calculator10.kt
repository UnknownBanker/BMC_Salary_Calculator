package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** UpsLumpsum साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator10 {
    const val calculatorId: Int = 10
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator10" }
        return calculateLegacy(spec, values)
    }
}
