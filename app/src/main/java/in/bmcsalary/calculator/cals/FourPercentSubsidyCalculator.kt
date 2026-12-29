package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** वेबसाइटवरील ४% अनुदान गणना मॉडेल. */
object FourPercentSubsidyCalculator {
    const val calculatorId = 19
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val interestPaid = values["interestPaid"]?.toDoubleOrNull() ?: 0.0
        val rate = values["rate"]?.toDoubleOrNull() ?: 0.0
        require(interestPaid >= 0 && rate > 0.0 && rate <= 100.0) { "व्याजाची रक्कम आणि व्याजदर तपासा." }
        val eligibleInterest = interestPaid / 3_000_000.0 * 1_000_000.0
        val subsidy = eligibleInterest * 4.0 / rate
        fun money(v: Double) = IndianCurrency.format(v)
        return CalcResult(spec.name, listOf(
            "पात्र कर्जावरील व्याज (अनुपाती आधार)" to money(eligibleInterest),
            "४% अनुदान रक्कम" to money(subsidy)
        ))
    }
}
