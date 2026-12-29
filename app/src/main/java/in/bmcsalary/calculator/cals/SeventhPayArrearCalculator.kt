package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** SeventhPayArrearCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object SeventhPayArrearCalculator {
    const val calculatorId: Int = 9
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to SeventhPayArrearCalculator" }
        return calculateLegacy(spec, values)
    }
}
