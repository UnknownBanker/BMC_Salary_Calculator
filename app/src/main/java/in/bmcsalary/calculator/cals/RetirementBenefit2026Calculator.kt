package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** RetirementBenefit2026Calculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object RetirementBenefit2026Calculator {
    const val calculatorId: Int = 8
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to RetirementBenefit2026Calculator" }
        return calculateLegacy(spec, values)
    }
}
