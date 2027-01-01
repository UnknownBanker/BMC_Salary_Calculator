package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** जुन्या आणि नव्या करपद्धतीची तुलना. */
object OldVsNewTaxCalculator {
    const val calculatorId = 11
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val income = values.requiredDouble("income")
        val oldDeduction = values.requiredDouble("oldDed")
        val newDeduction = values.requiredDouble("newDed")
        val resident = values.optionalDouble("resident", 1.0)
        require(income >= 0 && oldDeduction >= 0 && newDeduction >= 0 && (resident == 0.0 || resident == 1.0)) { "उत्पन्न, वजावट किंवा निवासी स्थिती तपासा." }
        val oldTaxable = TaxCalculatorSupport.taxable(income, oldDeduction)
        val newTaxable = TaxCalculatorSupport.taxable(income, newDeduction)
        val oldTax = TaxCalculatorSupport.tax(oldTaxable, newRegime = false, resident = resident == 1.0)
        val newTax = TaxCalculatorSupport.tax(newTaxable, newRegime = true, resident = resident == 1.0)
        val better = if (oldTax <= newTax) "जुनी करपद्धती" else "नवी करपद्धती"
        return CalcResult(spec.name, listOf(
            "जुनी पद्धत - करपात्र उत्पन्न" to TaxCalculatorSupport.money(oldTaxable),
            "जुनी पद्धत - कर (४% उपकरासह)" to TaxCalculatorSupport.money(oldTax),
            "नवी पद्धत - करपात्र उत्पन्न" to TaxCalculatorSupport.money(newTaxable),
            "नवी पद्धत - कर (४% उपकरासह)" to TaxCalculatorSupport.money(newTax),
            "कमी कर असलेली पद्धत" to better,
            "टीप" to "८७अ रिबेट फक्त निवासी व्यक्तीस लागू. वयाधारित सवलती, अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही."
        ))
    }
}
