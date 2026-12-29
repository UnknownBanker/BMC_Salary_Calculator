package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** RetirementDateCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object RetirementDateCalculator {
    const val calculatorId: Int = 5
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to RetirementDateCalculator" }
        return calculateLegacy(spec, values)
    }
}
