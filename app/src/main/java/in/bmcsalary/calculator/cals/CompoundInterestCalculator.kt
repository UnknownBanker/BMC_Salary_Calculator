package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.pow

object CompoundInterestCalculator {
    const val calculatorId = 28
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val principal = values.requiredPositive("principal")
        val rate = values.requiredRate("rate") / 100.0
        val years = values.requiredPositive("years")
        val frequency = if (values["frequency"].isNullOrBlank()) 4 else values.requiredWholePositive("frequency", 1, 12)
        require(frequency in listOf(1, 2, 4, 12)) { "चक्रवाढ वारंवारता निवडा." }
        require(years <= 100.0) { "कालावधी १०० वर्षांपेक्षा जास्त असू शकत नाही." }
        val amount = principal * (1.0 + rate / frequency).pow(frequency * years)
        return CalcResult(spec.name, listOf(
            "मूळ रक्कम" to IndianCurrency.format(principal),
            "चक्रवाढ व्याज" to IndianCurrency.format(amount - principal),
            "अंतिम रक्कम" to IndianCurrency.format(amount),
            "गुंतवणुकीची एकूण वाढ" to String.format(java.util.Locale.US, "%.2f%%", (amount / principal - 1.0) * 100.0)
        ))
    }
}