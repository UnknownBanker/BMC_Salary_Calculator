package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.pow

object CagrCalculator {
    const val calculatorId = 30
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val initial = values.requiredPositive("initial")
        val final = values.requiredPositive("final")
        val years = values.requiredPositive("years")
        require(years <= 100.0) { "कालावधी १०० वर्षांपेक्षा जास्त असू शकत नाही." }
        val cagr = ((final / initial).pow(1.0 / years) - 1.0) * 100.0
        return CalcResult(spec.name, listOf(
            "सुरुवातीची गुंतवणूक" to IndianCurrency.format(initial),
            "अंतिम गुंतवणूक मूल्य" to IndianCurrency.format(final),
            "एकूण वाढ" to IndianCurrency.format(final - initial),
            "एकूण परतावा" to String.format(java.util.Locale.US, "%.2f%%", (final / initial - 1.0) * 100.0),
            "वार्षिक चक्रवाढ वाढदर (CAGR)" to String.format(java.util.Locale.US, "%.2f%%", cagr)
        ))
    }
}