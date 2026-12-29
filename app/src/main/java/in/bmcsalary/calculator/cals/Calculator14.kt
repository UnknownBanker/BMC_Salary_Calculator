package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** OldVsNewTax साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator14 {
    const val calculatorId: Int = 14
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator14" }
        return calculateLegacy(spec, values)
    }
}
