package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** UPS एकरकमी लाभ: emoluments × 1/10 × सेवा वर्षे × 2. */
object UpsLumpsumCalculator {
    const val calculatorId = 10
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values["basic"]?.toDoubleOrNull() ?: 0.0
        val daRate = values["da"]?.toDoubleOrNull() ?: 0.0
        val years = values["years"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && daRate in 0.0..200.0 && years in 0.0..100.0) { "मूळ वेतन, DA किंवा सेवा वर्षे तपासा." }
        val emoluments = basic * (1 + daRate / 100.0)
        val lumpSum = emoluments * 0.1 * years * 2.0
        fun money(v: Double) = IndianCurrency.format(v)
        return CalcResult(spec.name, listOf(
            "एकूण परिलब्धी (Basic + DA)" to money(emoluments),
            "UPS एकरकमी रक्कम" to money(lumpSum)
        ))
    }
}
