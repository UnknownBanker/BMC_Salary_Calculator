package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.pow

object EmiCalculator {
    const val calculatorId = 29
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val principal = values.requiredPositive("principal")
        val annualRate = values.requiredRate("rate") / 100.0
        val months = values.requiredPositive("months").toInt()
        require(months in 1..600) { "कर्जाचा कालावधी १ ते ६०० महिन्यांदरम्यान असावा." }
        val monthlyRate = annualRate / 12.0
        val emi = if (monthlyRate == 0.0) principal / months else {
            val factor = (1.0 + monthlyRate).pow(months)
            principal * monthlyRate * factor / (factor - 1.0)
        }
        val total = emi * months
        return CalcResult(spec.name, listOf(
            "मासिक ईएमआय" to IndianCurrency.format(emi),
            "एकूण परतफेड" to IndianCurrency.format(total),
            "एकूण व्याज" to IndianCurrency.format(total - principal),
            "मूळ कर्ज रक्कम" to IndianCurrency.format(principal),
            "गृहीतक" to "स्थिर मासिक व्याजदर व समान मासिक हप्ते; शुल्क, विमा व पूर्वपरतफेड वगळली."
        ))
    }
}