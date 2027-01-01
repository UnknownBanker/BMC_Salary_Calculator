package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import kotlin.math.pow

/** StepUpSipCalculator — गुंतवणुकीचा केवळ अंदाज; हमी नाही. */
object StepUpSipCalculator {
    const val calculatorId = 21

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val monthly = values.requiredPositive("monthly")
        val stepUp = values.requiredRate("stepUp")
        val annual = values.requiredRate("returnRate")
        val years = values.requiredPositive("years")
        require(years <= 100.0) { "कालावधी १०० वर्षांपेक्षा जास्त असू शकत नाही." }
        val months = (years * 12.0).toInt()
        require(months > 0) { "कालावधी किमान एक महिना असावा." }
        val rate = (1.0 + annual / 100.0).pow(1.0 / 12.0) - 1.0
        var invested = 0.0
        var future = 0.0
        val rows = mutableListOf<Pair<String, String>>()
        for (year in 0 until ((months + 11) / 12)) {
            val annualMonthly = monthly * (1.0 + stepUp / 100.0).pow(year)
            val yearMonths = minOf(12, months - year * 12)
            if (yearMonths <= 0) break
            invested += annualMonthly * yearMonths
            var yearFuture = 0.0
            for (month in 0 until yearMonths) {
                val remaining = months - (year * 12 + month)
                yearFuture += annualMonthly * (1.0 + rate).pow(remaining)
            }
            future += yearFuture
            rows += "वर्ष ${year + 1} गुंतवणूक" to IndianCurrency.format(annualMonthly * yearMonths)
        }
        rows += "एकूण गुंतवणूक" to IndianCurrency.format(invested)
        rows += "अंदाजित परतावा" to IndianCurrency.format(future - invested)
        rows += "अंतिम अंदाजित रक्कम" to IndianCurrency.format(future)
        rows += "हप्ता भरण्याचे गृहीतक" to "प्रत्येक महिन्याच्या पहिल्या आठवड्यात (५ तारीख)"
        return CalcResult(spec.name, rows)
    }

}
