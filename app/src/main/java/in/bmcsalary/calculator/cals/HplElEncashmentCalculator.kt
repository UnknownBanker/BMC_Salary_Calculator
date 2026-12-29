package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** HplElEncashmentCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object HplElEncashmentCalculator {
    const val calculatorId: Int = 16
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to HplElEncashmentCalculator" }
        return calculateLegacy(spec, values)
    }
}
