package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** ७वा CPC वेतन अंदाज. */
object SeventhCpcSalaryCalculator {
    const val calculatorId = 7
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values.requiredDouble("basic")
        val daRate = values.requiredDouble("da")
        require(basic >= 0 && daRate in 0.0..100.0) { "मूळ वेतन किंवा DA दर तपासा." }
        val da = basic * daRate / 100.0
        val hra = basic * 0.30
        val ta = values.requiredDouble("ta")
        val wa = values.requiredDouble("wa")
        require(ta >= 0 && wa >= 0) { "TA आणि धुलाई भत्ता ऋण असू शकत नाहीत." }
        val gross = basic + da + hra + ta + wa
        val deduction = (basic + da) * 0.10
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "मूळ वेतन" to money(basic), "DA दर" to "$daRate%",
            "DA" to money(da), "HRA (३०%)" to money(hra), "TA" to money(ta),
            "धुलाई भत्ता (WA)" to money(wa),
            "एकूण वेतन" to money(gross), "कपात (१०%)" to money(deduction),
            "हातात मिळणारे वेतन" to money(gross - deduction)
        ))
    }
}
