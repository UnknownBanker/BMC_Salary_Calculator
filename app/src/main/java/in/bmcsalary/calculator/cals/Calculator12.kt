package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** TaAndCea साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator12 {
    const val calculatorId: Int = 12
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator12" }
        return calculateLegacy(spec, values)
    }
}
