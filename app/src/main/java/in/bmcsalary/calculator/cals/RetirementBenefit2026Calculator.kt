package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** BMC pension claim मार्गदर्शिकेतील सूत्रांवर आधारित प्राथमिक निवृत्ती लाभ. */
object RetirementBenefit2026Calculator {
    const val calculatorId = 8
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = v["basic"]?.toDoubleOrNull() ?: 0.0
        val daRate = v["da"]?.toDoubleOrNull() ?: 0.0
        val years = v["years"]?.toDoubleOrNull() ?: 0.0
        val elDays = v["elDays"]?.toDoubleOrNull() ?: 0.0
        val factor = v["commutationFactor"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && daRate in 0.0..200.0 && years in 0.0..50.0 && elDays in 0.0..300.0 && factor in 0.0..20.0) { "इनपुट तपासा." }
        val da = basic * daRate / 100.0
        val pensionablePay = basic * 0.50
        val pensionDa = pensionablePay * daRate / 100.0
        val fullPension = pensionablePay + pensionDa
        val pensionAfterCommutation = pensionablePay * 0.60 + pensionDa
        val commutationValue = pensionablePay * 0.40 * 12.0 * factor
        val dcrg = basic * (2.0 * years) / 4.0
        val pgGratuity = (basic + da) / 26.0 * 15.0 * years
        val elEncashment = (basic + da) / 30.0 * elDays
        fun money(x: Double) = IndianCurrency.format(x)
        return CalcResult(spec.name, listOf(
            "पेन्शनपात्र वेतन (मूळ वेतनाचे ५०%)" to money(pensionablePay),
            "पूर्ण मासिक पेन्शन + DA" to money(fullPension),
            "कम्युटेशननंतरचे मासिक पेन्शन + DA" to money(pensionAfterCommutation),
            "कम्युटेशन रक्कम (४०% × १२ × फॅक्टर)" to money(commutationValue),
            "DCRG ग्रॅच्युइटीचा अंदाज" to money(dcrg),
            "Payment of Gratuity Act पर्याय" to money(pgGratuity),
            "EL रोखीकरण" to money(elEncashment),
            "टीप" to "DCRG आणि PG Act ग्रॅच्युइटी हे पर्यायी नियमाधारित पर्याय आहेत; दोन्ही एकत्रित देय समजू नयेत. पात्र सेवा व कम्युटेशन फॅक्टर सेवा नोंदींनुसार तपासा."
        ))
    }
}
