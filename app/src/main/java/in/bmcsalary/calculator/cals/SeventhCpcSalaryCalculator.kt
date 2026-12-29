package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** SeventhCpcSalaryCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object SeventhCpcSalaryCalculator {
    const val calculatorId: Int = 7
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to SeventhCpcSalaryCalculator" }
        return calculateLegacy(spec, values)
    }
}
