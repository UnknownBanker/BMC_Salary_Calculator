package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** Tax Year 2026-27 नवीन करपद्धतीचा प्राथमिक अंदाज. */
object NewTaxRegimeCalculator {
    const val calculatorId = 22
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val income = values["income"]?.toDoubleOrNull() ?: 0.0
        val deductions = values["deduction"]?.toDoubleOrNull() ?: 0.0
        require(income >= 0 && deductions >= 0) { "उत्पन्न आणि वजावट ऋण असू शकत नाही." }
        val taxable = TaxCalculatorSupport.taxable(income, deductions)
        val tax = TaxCalculatorSupport.tax(taxable, newRegime = true)
        return CalcResult(spec.name, listOf(
            "करपात्र उत्पन्न" to TaxCalculatorSupport.money(taxable),
            "अंदाजित कर (रिबेट व ४% उपकरासह)" to TaxCalculatorSupport.money(tax),
            "टीप" to "Tax Year 2026-27 चे सामान्य slab; पात्र मानक वजावट इनपुटमध्ये द्या. अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही."
        ))
    }
}
