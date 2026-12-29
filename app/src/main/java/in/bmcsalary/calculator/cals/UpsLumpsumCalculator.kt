package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** UpsLumpsumCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object UpsLumpsumCalculator {
    const val calculatorId: Int = 10
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to UpsLumpsumCalculator" }
        return calculateLegacy(spec, values)
    }
}
