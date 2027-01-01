package `in`.bmcsalary.calculator.cals

/** Tax Year 2026-27 साठी सामान्य वैयक्तिक करदात्याचे प्राथमिक slab calculation. */
internal object TaxCalculatorSupport {
    fun taxable(income: Double, deductions: Double): Double =
        (income.coerceAtLeast(0.0) - deductions.coerceAtLeast(0.0)).coerceAtLeast(0.0)

    fun tax(income: Double, newRegime: Boolean, resident: Boolean = true): Double {
        val slabs = if (newRegime) {
            listOf(400000.0 to 0.00, 800000.0 to 0.05, 1200000.0 to 0.10,
                1600000.0 to 0.15, 2000000.0 to 0.20, 2400000.0 to 0.25,
                Double.POSITIVE_INFINITY to 0.30)
        } else {
            listOf(250000.0 to 0.00, 500000.0 to 0.05, 1000000.0 to 0.20,
                Double.POSITIVE_INFINITY to 0.30)
        }
        var lower = 0.0
        var baseTax = 0.0
        for ((upper, rate) in slabs) {
            baseTax += (income.coerceAtMost(upper) - lower).coerceAtLeast(0.0) * rate
            lower = upper
            if (income <= upper) break
        }
        val afterRebate = if (newRegime) {
            when {
                income <= 1200000.0 && resident -> 0.0
                // Marginal relief caps tax (before cess) at income above ₹12 lakh.
                // The cap is applied continuously, not stopped at a hard-coded ₹12.70 lakh.
                else -> if (resident) (income - 1200000.0).coerceAtMost(baseTax) else baseTax
            }
        } else if (resident && income <= 500000.0) {
            (baseTax - 12500.0).coerceAtLeast(0.0)
        } else baseTax
        return afterRebate * 1.04
    }

    fun money(value: Double) = IndianCurrency.format(value)
}
