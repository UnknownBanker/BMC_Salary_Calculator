package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** BmcPensionersDa साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator13 {
    const val calculatorId: Int = 13
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator13" }
        return calculateLegacy(spec, values)
    }
}
