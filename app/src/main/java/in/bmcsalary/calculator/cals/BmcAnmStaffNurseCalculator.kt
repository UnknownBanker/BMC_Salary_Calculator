package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.floor

/** BMC ANM / Staff Nurse वेतन गणना. */
object BmcAnmStaffNurseCalculator {
    const val calculatorId = 20
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = 25500.0
        val daRate = values["da"]?.toDoubleOrNull() ?: 0.0
        require(daRate in 0.0..200.0) { "DA दर तपासा." }
        val da = floor(basic * daRate / 100.0)
        val hra = floor(basic * 0.30)
        val ta = 2700.0
        val gross = basic + da + hra + ta
        val deduction = floor((basic + da) * 0.10)
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "मूळ वेतन" to money(basic), "DA" to money(da),
            "HRA (३०%)" to money(hra), "TA" to money(ta),
            "एकूण वेतन" to money(gross), "DC1/NPS कपात" to money(deduction),
            "हातात मिळणारे वेतन" to money(gross - deduction)
        ))
    }
}
