package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import kotlin.math.pow

/** SipCalculator — गुंतवणुकीचा केवळ अंदाज; हमी नाही. */
object SipCalculator {
    const val calculatorId = 19

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val monthly = values.requiredPositive("monthly")
        val annual = values.requiredRate("returnRate")
        val years = values.requiredPositive("years")
        require(years <= 100.0) { "कालावधी १०० वर्षांपेक्षा जास्त असू शकत नाही." }
        val months = (years * 12.0).toInt()
        require(months > 0) { "कालावधी किमान एक महिना असावा." }
        val rate = (1.0 + annual / 100.0).pow(1.0 / 12.0) - 1.0
        val factor = if (rate == 0.0) months.toDouble() else ((1.0 + rate).pow(months) - 1.0) / rate
        // पहिल्या आठवड्यात (महिन्याच्या ५ तारखेला) हप्ता: महिन्याच्या सुरुवातीची गुंतवणूक.
        val invested = monthly * months
        val future = monthly * factor * (1.0 + rate)
        return CalcResult(spec.name, listOf(
            "एकूण गुंतवणूक" to IndianCurrency.format(invested),
            "अंदाजित परतावा" to IndianCurrency.format(future - invested),
            "अंतिम अंदाजित रक्कम" to IndianCurrency.format(future),
            "हप्ता भरण्याचे गृहीतक" to "प्रत्येक महिन्याच्या पहिल्या आठवड्यात (५ तारीख)"
        ))
    }

}
