package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.floor

/** BMC ANM / Staff Nurse वेतन गणना. */
object BmcAnmStaffNurseCalculator {
    const val calculatorId = 20
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values.requiredDouble("basic")
        val daRate = values.requiredDouble("da")
        val ta = values.requiredDouble("ta")
        val wa = values.requiredDouble("wa")
        require(basic >= 0 && daRate in 0.0..200.0 && ta >= 0 && wa >= 0) { "वेतन आणि भत्ते तपासा." }
        val da = floor(basic * daRate / 100.0)
        val hra = floor(basic * 0.30)
        val gross = basic + da + hra + ta + wa
        val deduction = floor((basic + da) * 0.10)
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "मूळ वेतन" to money(basic), "DA" to money(da),
            "HRA (३०%)" to money(hra), "TA" to money(ta),
            "धुलाई भत्ता (WA)" to money(wa),
            "एकूण वेतन" to money(gross), "DC1/NPS कपात" to money(deduction),
            "हातात मिळणारे वेतन" to money(gross - deduction)
        ))
    }
}
