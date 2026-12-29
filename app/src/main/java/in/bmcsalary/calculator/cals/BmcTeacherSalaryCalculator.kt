package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** BmcTeacherSalaryCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object BmcTeacherSalaryCalculator {
    const val calculatorId: Int = 11
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to BmcTeacherSalaryCalculator" }
        return calculateLegacy(spec, values)
    }
}
