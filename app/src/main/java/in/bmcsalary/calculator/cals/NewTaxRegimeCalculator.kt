package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** Tax Year 2026-27 नवीन करपद्धतीचा प्राथमिक अंदाज. */
object NewTaxRegimeCalculator {
    const val calculatorId = 18
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val income = values.requiredDouble("income")
        val deductions = values.requiredDouble("deduction")
        val resident = values.optionalDouble("resident", 1.0)
        require(income >= 0 && deductions >= 0 && (resident == 0.0 || resident == 1.0)) { "उत्पन्न, वजावट किंवा निवासी स्थिती तपासा." }
        val taxable = TaxCalculatorSupport.taxable(income, deductions)
        val tax = TaxCalculatorSupport.tax(taxable, newRegime = true, resident = resident == 1.0)
        return CalcResult(spec.name, listOf(
            "करपात्र उत्पन्न" to TaxCalculatorSupport.money(taxable),
            "अंदाजित कर (रिबेट व ४% उपकरासह)" to TaxCalculatorSupport.money(tax),
            "टीप" to "८७अ रिबेट फक्त निवासी व्यक्तीस लागू. पात्र वजावटच इनपुटमध्ये द्या; अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही."
        ))
    }
}
