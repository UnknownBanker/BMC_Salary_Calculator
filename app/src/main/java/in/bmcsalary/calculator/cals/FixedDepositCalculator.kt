package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.pow

object FixedDepositCalculator {
    const val calculatorId = 24
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val principal = values.requiredPositive("principal")
        val annualRate = values.requiredRate("rate") / 100.0
        val years = values.requiredPositive("years")
        val frequency = if (values["frequency"].isNullOrBlank()) 4 else values.requiredWholePositive("frequency", 1, 12)
        require(frequency in listOf(1, 2, 4, 12)) { "चक्रवाढ वारंवारता निवडा." }
        require(years <= 100.0) { "कालावधी १०० वर्षांपेक्षा जास्त असू शकत नाही." }
        val maturity = principal * (1.0 + annualRate / frequency).pow(frequency * years)
        val effective = (1.0 + annualRate / frequency).pow(frequency) - 1.0
        return CalcResult(spec.name, listOf(
            "मूळ ठेव" to IndianCurrency.format(principal),
            "अंदाजित व्याज" to IndianCurrency.format(maturity - principal),
            "मॅच्युरिटी रक्कम" to IndianCurrency.format(maturity),
            "प्रभावी वार्षिक परतावा" to String.format(java.util.Locale.US, "%.2f%%", effective * 100.0),
            "गृहीतक" to "निश्चित दर व निवडलेल्या वारंवारतेनुसार चक्रवाढ; कर व TDS वगळले."
        ))
    }
}