package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** जुन्या आणि नव्या करपद्धतीची तुलना. */
object OldVsNewTaxCalculator {
    const val calculatorId = 14
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val income = values["income"]?.toDoubleOrNull() ?: 0.0
        val oldDeduction = values["oldDed"]?.toDoubleOrNull() ?: 0.0
        val newDeduction = values["newDed"]?.toDoubleOrNull() ?: 0.0
        require(income >= 0 && oldDeduction >= 0 && newDeduction >= 0) { "उत्पन्न आणि वजावट ऋण असू शकत नाही." }
        val oldTaxable = TaxCalculatorSupport.taxable(income, oldDeduction)
        val newTaxable = TaxCalculatorSupport.taxable(income, newDeduction)
        val oldTax = TaxCalculatorSupport.tax(oldTaxable, newRegime = false)
        val newTax = TaxCalculatorSupport.tax(newTaxable, newRegime = true)
        val better = if (oldTax <= newTax) "जुनी करपद्धती" else "नवी करपद्धती"
        return CalcResult(spec.name, listOf(
            "जुनी पद्धत - करपात्र उत्पन्न" to TaxCalculatorSupport.money(oldTaxable),
            "जुनी पद्धत - कर (४% उपकरासह)" to TaxCalculatorSupport.money(oldTax),
            "नवी पद्धत - करपात्र उत्पन्न" to TaxCalculatorSupport.money(newTaxable),
            "नवी पद्धत - कर (४% उपकरासह)" to TaxCalculatorSupport.money(newTax),
            "कमी कर असलेली पद्धत" to better,
            "टीप" to "सामान्य वैयक्तिक करदाता गृहीत; वयाधारित सवलती, अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही."
        ))
    }
}
