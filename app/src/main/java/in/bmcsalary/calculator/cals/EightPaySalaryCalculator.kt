package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** EightPaySalaryCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object EightPaySalaryCalculator {
    const val calculatorId: Int = 4
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to EightPaySalaryCalculator" }
        return calculateLegacy(spec, values)
    }
}
