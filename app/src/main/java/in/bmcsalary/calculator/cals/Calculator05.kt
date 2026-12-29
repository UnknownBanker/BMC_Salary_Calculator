package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** RetirementDate साठी स्वतंत्र गणना प्रवेशबिंदू. */
object Calculator05 {
    const val calculatorId: Int = 5
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to Calculator05" }
        return calculateLegacy(spec, values)
    }
}
