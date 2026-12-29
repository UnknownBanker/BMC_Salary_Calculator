package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** OldVsNewTaxCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object OldVsNewTaxCalculator {
    const val calculatorId: Int = 14
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to OldVsNewTaxCalculator" }
        return calculateLegacy(spec, values)
    }
}
