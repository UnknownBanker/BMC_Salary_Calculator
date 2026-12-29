package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** BmcSalary63DaCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object BmcSalary63DaCalculator {
    const val calculatorId: Int = 2
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to BmcSalary63DaCalculator" }
        return calculateLegacy(spec, values)
    }
}
