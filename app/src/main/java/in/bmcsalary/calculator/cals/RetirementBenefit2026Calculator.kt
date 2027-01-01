package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.floor

/** BMC pension claim मार्गदर्शिकेतील सूत्रांवर आधारित प्राथमिक निवृत्ती लाभ. */
object RetirementBenefit2026Calculator {
    const val calculatorId = 7
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        val basic = v.requiredDouble("basic")
        val averagePay10Months = v.optionalDouble("avg10Basic", 0.0)
        val daRate = 63.0
        val years = v.requiredDouble("years")
        val elDays = v.requiredDouble("elDays")
        val factor = v.requiredDouble("commutationFactor")
        require(basic >= 0 && averagePay10Months >= 0 && gratuityWage >= 0 && years in 0.0..50.0 && elDays in 0.0..300.0 && factor in 0.0..20.0) { "इनपुट तपासा." }
        val da = basic * daRate / 100.0
        val gratuityWage = v.optionalDouble("gratuityWage", basic + da)
        // BMC guidance: choose the more beneficial of last pay and 10-month average pay.
        val pensionablePay = maxOf(basic, averagePay10Months) * 0.50
        val pensionDa = pensionablePay * daRate / 100.0
        val fullPension = pensionablePay + pensionDa
        val pensionAfterCommutation = pensionablePay * 0.60 + pensionDa
        val commutationValue = pensionablePay * 0.40 * 12.0 * factor
        // DCRG: 1/4 last basic per completed half-year; min 5 years,
        // max 66 half-years and ₹14 lakh under the BMC circular.
        val completedHalfYears = floor(years * 2.0).toInt()
        val dcrgHalfYears = completedHalfYears.coerceAtMost(66)
        val dcrgRaw = if (completedHalfYears >= 10) basic * dcrgHalfYears / 4.0 else 0.0
        val dcrg = minOf(dcrgRaw, basic * 16.5, 1_400_000.0)
        // Payment of Gratuity Act: service fraction counts as a year only
        // when it exceeds six months; BMC ceiling is ₹20 lakh.
        val wholeServiceYears = floor(years).toInt()
        val serviceRemainder = years - wholeServiceYears
        val pgServiceYears = wholeServiceYears + if (serviceRemainder > 0.5) 1 else 0
        val pgGratuityRaw = if (years >= 5.0) gratuityWage / 26.0 * 15.0 * pgServiceYears else 0.0
        val pgGratuity = minOf(pgGratuityRaw, 2_000_000.0)
        val higherGratuity = maxOf(dcrg, pgGratuity)
        val elEncashment = (basic + da) / 30.0 * elDays
        fun money(x: Double) = IndianCurrency.format(x)
        return CalcResult(spec.name, listOf(
            "पेन्शनपात्र वेतन (अंतिम वेतन / १० महिन्यांची सरासरी यांपैकी लाभदायक ५०%)" to money(pensionablePay),
            "पूर्ण मासिक पेन्शन + DA" to money(fullPension),
            "कम्युटेशननंतरचे मासिक पेन्शन + DA" to money(pensionAfterCommutation),
            "कम्युटेशन रक्कम (४०% × १२ × फॅक्टर)" to money(commutationValue),
            "DCRG साठी ग्राह्य पूर्ण सहामाही सेवा" to dcrgHalfYears.toString(),
            "DCRG ग्रॅच्युइटीचा अंदाज" to money(dcrg),
            "PG Act साठी वापरलेले पात्र वेतन" to money(gratuityWage),
            "Payment of Gratuity Act ग्रॅच्युइटी (कमाल ₹२० लाख)" to money(pgGratuity),
            "नियमांनुसार अधिक देय ग्रॅच्युइटी" to money(higherGratuity),
            "EL रोखीकरण" to money(elEncashment),
            "टीप" to "DCRG व Payment of Gratuity Act यांपैकी अधिक रक्कम दाखवली आहे. PG Act पात्रता सर्व कर्मचारी गटांना लागू असेलच असे नाही; संबंधित सेवा नियम तपासा. DCRG: किमान ५ वर्षे, कमाल ६६ सहामाही व ₹१४ लाख. PG Act: सहा महिन्यांपेक्षा जास्त अपूर्ण सेवा पुढील वर्ष म्हणून आणि कमाल ₹२० लाख."
        ))
    }
}
