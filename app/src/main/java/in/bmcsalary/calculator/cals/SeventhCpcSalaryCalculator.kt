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
        fun money(v: Double) = "₹%,.2f".format(v)

        val resultLines = buildList {
            add("मूळ वेतन" to money(basic))
            add("DA दर" to "$daRate%")
            add("DA" to money(da))
            add("HRA (३०%)" to money(hra))
            add("TA" to money(ta))
            if (wa > 0.0) add("धुलाई भत्ता (WA)" to money(wa))
            add("एकूण वेतन" to money(gross))
            add("हातात मिळणारे वेतन" to money(gross))
        }

        return CalcResult(spec.name, resultLines)
    }
}
