package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** EightPaySalaryArrearCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object EightPaySalaryArrearCalculator {
    const val calculatorId: Int = 1
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to EightPaySalaryArrearCalculator" }
        return calculateLegacy(spec, values)
    }
}
