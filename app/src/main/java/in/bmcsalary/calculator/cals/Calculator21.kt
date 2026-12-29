package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** IncomeTax साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator21 {
    const val calculatorId: Int = 21
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator21" }
        return calculateLegacy(spec, values)
    }
}
