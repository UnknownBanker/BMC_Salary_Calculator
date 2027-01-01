package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.floor

/** BMC pension claim मार्गदर्शिकेतील सूत्रांवर आधारित प्राथमिक निवृत्ती लाभ. */
object RetirementBenefit2026Calculator {
    const val calculatorId = 7
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        val basic = v.requiredDouble("basic")
        val averageBasic10Months = v.optionalDouble("avg10Basic", 0.0)
        val daRate = 63.0
        val years = v.requiredDouble("years")
        val elDays = v.requiredDouble("elDays")
        val factor = v.requiredDouble("commutationFactor")
        require(basic >= 0 && averageBasic10Months >= 0 && years in 0.0..50.0 && elDays in 0.0..300.0 && factor in 0.0..20.0) { "इनपुट तपासा." }
        val da = basic * daRate / 100.0
        // BMC guidance: choose the more beneficial of last pay and 10-month average pay.
        val pensionablePay = maxOf(basic, averageBasic10Months) * 0.50
        val pensionDa = pensionablePay * daRate / 100.0
        val fullPension = pensionablePay + pensionDa
        val pensionAfterCommutation = pensionablePay * 0.60 + pensionDa
        val commutationValue = pensionablePay * 0.40 * 12.0 * factor
        // DCRG: 1/4 last basic per completed half-year; min 5 years,
        // max 66 half-years and ₹14 lakh under the BMC circular.
        val completedHalfYears = floor(years * 2.0).toInt()
        val dcrgRaw = if (completedHalfYears >= 10) basic * completedHalfYears / 4.0 else 0.0
        val dcrg = minOf(dcrgRaw, basic * 16.5, 1_400_000.0)
        val pgGratuity = (basic + da) / 26.0 * 15.0 * years
        val elEncashment = (basic + da) / 30.0 * elDays
        fun money(x: Double) = IndianCurrency.format(x)
        return CalcResult(spec.name, listOf(
            "पेन्शनपात्र वेतन (अंतिम वेतन / १० महिन्यांची सरासरी यांपैकी लाभदायक ५०%)" to money(pensionablePay),
            "पूर्ण मासिक पेन्शन + DA" to money(fullPension),
            "कम्युटेशननंतरचे मासिक पेन्शन + DA" to money(pensionAfterCommutation),
            "कम्युटेशन रक्कम (४०% × १२ × फॅक्टर)" to money(commutationValue),
            "DCRG साठी पूर्ण सहामाही सेवा" to completedHalfYears.toString(),
            "DCRG ग्रॅच्युइटीचा अंदाज" to money(dcrg),
            "Payment of Gratuity Act पर्याय" to money(pgGratuity),
            "EL रोखीकरण" to money(elEncashment),
            "टीप" to "DCRG साठी किमान ५ वर्षे, पूर्ण सहामाही कालखंड, कमाल ६६ कालखंड आणि ₹१४ लाख मर्यादा लागू केली आहे. १० महिन्यांची सरासरी वेतन नोंद उपलब्ध असल्यास भरा. PG Act ग्रॅच्युइटी हा स्वतंत्र पर्याय आहे."
        ))
    }
}
