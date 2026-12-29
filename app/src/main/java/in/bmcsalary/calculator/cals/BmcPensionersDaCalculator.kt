package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** BmcPensionersDaCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object BmcPensionersDaCalculator {
    const val calculatorId: Int = 13
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to BmcPensionersDaCalculator" }
        return calculateLegacy(spec, values)
    }
}
