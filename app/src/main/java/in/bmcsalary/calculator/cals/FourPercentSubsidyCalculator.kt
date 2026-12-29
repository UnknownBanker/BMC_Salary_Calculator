package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** FourPercentSubsidyCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object FourPercentSubsidyCalculator {
    const val calculatorId: Int = 19
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to FourPercentSubsidyCalculator" }
        return calculateLegacy(spec, values)
    }
}
