package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** कम्युटेशनसह/विना DA: सध्याच्या स्क्रीनवरील ५३% ते ५५% तुलना मॉडेल. */
object DaWithCommutationCalculator {
    const val calculatorId = 15
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val pension = v["pension"]?.toDoubleOrNull() ?: 0.0
        val commutedFlag = v["commuted"]?.toDoubleOrNull() ?: 0.0
        require(pension >= 0 && commutedFlag in 0.0..1.0) { "निवृत्तीवेतन किंवा कम्युटेशन पर्याय तपासा." }
        val da53 = pension * .53
        val da55 = pension * .55
        val increase = da55 - da53
        val arrears = increase * 4
        val commuted = if (commutedFlag >= 1) pension * .40 else 0.0
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "५३% DA" to money(da53), "५५% DA" to money(da55),
            "DA वाढ" to money(increase), "४ महिन्यांची थकबाकी" to money(arrears),
            "कम्युटेशन वजा (४०% मॉडेल)" to money(commuted),
            "एकूण पेन्शन अंदाज" to money(pension + da55 + arrears - commuted),
            "टीप" to "DA दर आणि कम्युटेशनची पात्रता संबंधित आदेशांनुसार तपासा."
        ))
    }
}
