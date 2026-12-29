package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** LTA input-based worksheet. Official BMC entitlement formula still requires circular validation. */
object SeventhCpcLtaCalculator {
    const val calculatorId = 6
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values["basic"]?.toDoubleOrNull() ?: 0.0
        val daRate = values["da"]?.toDoubleOrNull() ?: 0.0
        val months = values["months"]?.toDoubleOrNull() ?: 0.0
        val claim = values["claim"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && daRate in 0.0..200.0 && months in 0.0..12.0 && claim >= 0) { "इनपुट तपासा." }
        val da = basic * daRate / 100.0
        val monthlyPayBasis = basic + da
        val referenceBasis = monthlyPayBasis * months
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "मूळ वेतन" to money(basic),
            "DA रक्कम" to money(da),
            "Basic + DA मासिक आधार" to money(monthlyPayBasis),
            "निवडलेल्या महिन्यांचा संदर्भ आधार" to money(referenceBasis),
            "नोंदवलेली LTA दावा रक्कम" to money(claim),
            "टीप" to "हा केवळ इनपुट-आधारित संदर्भ आहे. अधिकृत BMC LTA entitlement/ceiling सूत्र उपलब्ध परिपत्रकातून पडताळल्याशिवाय देय रक्कम समजू नये."
        ))
    }
}
