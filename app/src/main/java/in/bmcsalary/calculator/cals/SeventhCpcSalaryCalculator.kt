package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** ७वा CPC वेतन अंदाज. */
object SeventhCpcSalaryCalculator {
    const val calculatorId = 7
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values["basic"]?.toDoubleOrNull() ?: 0.0
        val daRate = values["da"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && daRate in 0.0..200.0) { "मूळ वेतन किंवा DA दर तपासा." }
        val da = basic * daRate / 100.0
        val hra = basic * 0.30
        val ta = if (basic < 24200.0) 1000.0 else 2700.0
        val gross = basic + da + hra + ta
        val deduction = (basic + da) * 0.10
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "मूळ वेतन" to money(basic), "DA" to money(da),
            "HRA (३०%)" to money(hra), "TA" to money(ta),
            "एकूण वेतन" to money(gross), "कपात (१०%)" to money(deduction),
            "हातात मिळणारे वेतन" to money(gross - deduction)
        ))
    }
}
