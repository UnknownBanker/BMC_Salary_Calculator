package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** IncomeTaxCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object IncomeTaxCalculator {
    const val calculatorId: Int = 21
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to IncomeTaxCalculator" }
        return calculateLegacy(spec, values)
    }
}
