package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** UdtDeductionCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object UdtDeductionCalculator {
    const val calculatorId: Int = 18
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to UdtDeductionCalculator" }
        return calculateLegacy(spec, values)
    }
}
