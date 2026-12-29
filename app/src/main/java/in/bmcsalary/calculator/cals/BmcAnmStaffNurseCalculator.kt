package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import `in`.bmcsalary.calculator.calculateLegacy

/** BmcAnmStaffNurseCalculator साठी स्वतंत्र गणना प्रवेशबिंदू. */
object BmcAnmStaffNurseCalculator {
    const val calculatorId: Int = 20
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId) { "Wrong calculator routed to BmcAnmStaffNurseCalculator" }
        return calculateLegacy(spec, values)
    }
}
