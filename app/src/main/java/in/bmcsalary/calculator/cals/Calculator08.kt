package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** RetirementBenefit2026 साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator08 {
    const val calculatorId: Int = 8
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator08" }
        return calculateLegacy(spec, values)
    }
}
