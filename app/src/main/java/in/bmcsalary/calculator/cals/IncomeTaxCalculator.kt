package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** Tax Year 2026-27 जुनी करपद्धतीचा प्राथमिक अंदाज. */
object IncomeTaxCalculator {
    const val calculatorId = 17
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val income = values.requiredDouble("income")
        val deductions = values.requiredDouble("deduction")
        val resident = values.optionalDouble("resident", 1.0)
        require(income >= 0 && deductions >= 0 && (resident == 0.0 || resident == 1.0)) { "उत्पन्न, वजावट किंवा निवासी स्थिती तपासा." }
        val taxable = TaxCalculatorSupport.taxable(income, deductions)
        val tax = TaxCalculatorSupport.tax(taxable, newRegime = false, resident = resident == 1.0)
        return CalcResult(spec.name, listOf(
            "करपात्र उत्पन्न" to TaxCalculatorSupport.money(taxable),
            "अंदाजित कर (४% उपकरासह)" to TaxCalculatorSupport.money(tax),
            "टीप" to "८७अ रिबेट फक्त निवासी व्यक्तीस लागू. वयाधारित सवलती, विशेष दराचे उत्पन्न व अधिभार समाविष्ट नाहीत."
        ))
    }
}
