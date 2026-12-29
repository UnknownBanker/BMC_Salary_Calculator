package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** BMC pension claim मार्गदर्शिकेतील EL आणि commuted HPL रोखीकरण सूत्र. */
object HplElEncashmentCalculator {
    const val calculatorId = 16
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = v["basic"]?.toDoubleOrNull() ?: 0.0
        val daRate = v["da"]?.toDoubleOrNull() ?: 0.0
        val elDays = v["elDays"]?.toDoubleOrNull() ?: 0.0
        val hplDays = v["hplDays"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && daRate in 0.0..200.0 && elDays in 0.0..300.0 && hplDays in 0.0..600.0) { "वेतन, DA किंवा रजेचे दिवस तपासा." }
        val da = basic * daRate / 100.0
        val elPay = basic / 30.0 * elDays
        val elDa = da / 30.0 * elDays
        val hplPay = basic / 30.0 * hplDays
        val hplDa = da / 30.0 * hplDays
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "EL वेतन घटक" to money(elPay),
            "EL DA घटक" to money(elDa),
            "एकूण EL रोखीकरण" to money(elPay + elDa),
            "HPL वेतन घटक" to money(hplPay),
            "HPL DA घटक" to money(hplDa),
            "एकूण HPL रोखीकरण" to money(hplPay + hplDa),
            "एकूण रोखीकरण" to money(elPay + elDa + hplPay + hplDa),
            "टीप" to "HPL साठी मार्गदर्शिकेतील balance commuted HPL दिवस वापरा; पात्र दिवस व लागू मर्यादा पडताळा."
        ))
    }
}
