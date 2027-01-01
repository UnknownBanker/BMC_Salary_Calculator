package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.pow

object RecurringDepositCalculator {
    const val calculatorId = 25
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val monthly = values.requiredPositive("monthly")
        val annualRate = values.requiredRate("rate") / 100.0
        val months = values.requiredPositive("months").toInt()
        require(months in 1..1200) { "कालावधी १ ते १२०० महिन्यांदरम्यान असावा." }
        // त्रैमासिक चक्रवाढीचा समतुल्य मासिक दर; हप्ता प्रत्येक महिन्याच्या सुरुवातीला.
        val monthlyRate = (1.0 + annualRate / 4.0).pow(1.0 / 3.0) - 1.0
        val maturity = if (monthlyRate == 0.0) monthly * months else
            monthly * ((1.0 + monthlyRate).pow(months) - 1.0) / monthlyRate * (1.0 + monthlyRate)
        val invested = monthly * months
        return CalcResult(spec.name, listOf(
            "एकूण जमा रक्कम" to IndianCurrency.format(invested),
            "अंदाजित व्याज" to IndianCurrency.format(maturity - invested),
            "मॅच्युरिटी रक्कम" to IndianCurrency.format(maturity),
            "गृहीतक" to "मासिक हप्ता महिन्याच्या सुरुवातीला; त्रैमासिक चक्रवाढीचा समतुल्य मासिक दर. प्रत्यक्ष बँक पद्धत वेगळी असू शकते."
        ))
    }
}