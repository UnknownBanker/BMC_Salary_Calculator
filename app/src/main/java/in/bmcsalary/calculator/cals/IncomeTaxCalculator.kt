package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** Tax Year 2026-27 जुनी करपद्धतीचा प्राथमिक अंदाज. */
object IncomeTaxCalculator {
    const val calculatorId = 21
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val income = values["income"]?.toDoubleOrNull() ?: 0.0
        val deductions = values["deduction"]?.toDoubleOrNull() ?: 0.0
        require(income >= 0 && deductions >= 0) { "उत्पन्न आणि वजावट ऋण असू शकत नाही." }
        val taxable = TaxCalculatorSupport.taxable(income, deductions)
        val tax = TaxCalculatorSupport.tax(taxable, newRegime = false)
        return CalcResult(spec.name, listOf(
            "करपात्र उत्पन्न" to TaxCalculatorSupport.money(taxable),
            "अंदाजित कर (४% उपकरासह)" to TaxCalculatorSupport.money(tax),
            "टीप" to "सामान्य वैयक्तिक करदाता गृहीत; वयाधारित सवलती, विशेष दराचे उत्पन्न व अधिभार समाविष्ट नाहीत."
        ))
    }
}
