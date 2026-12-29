package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** NewTaxRegimeCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object NewTaxRegimeCalculator {
    const val calculatorId: Int = 22
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to NewTaxRegimeCalculator" }
        return calculateLegacy(spec, values)
    }
}
