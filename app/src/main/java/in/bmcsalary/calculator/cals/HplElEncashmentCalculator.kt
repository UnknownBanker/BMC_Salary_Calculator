package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** EL/HPL रजा रोखीकरणाचा प्राथमिक मॉडेल; लागू सेवा नियम तपासणे आवश्यक. */
object HplElEncashmentCalculator {
    const val calculatorId = 16
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = v["basic"]?.toDoubleOrNull() ?: 0.0
        val daRate = v["da"]?.toDoubleOrNull() ?: 0.0
        val elDays = v["elDays"]?.toDoubleOrNull() ?: 0.0
        val hplDays = v["hplDays"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && daRate in 0.0..200.0 && elDays in 0.0..300.0 && hplDays in 0.0..600.0) { "वेतन, DA किंवा रजेचे दिवस तपासा." }
        val emoluments = basic * (1 + daRate / 100.0)
        val el = emoluments / 30.0 * elDays
        val hpl = emoluments / 60.0 * hplDays
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "EL रोखीकरण (प्रति दिवस १/३०)" to money(el),
            "HPL रोखीकरण (प्रति दिवस १/६०)" to money(hpl),
            "एकूण प्राथमिक अंदाज" to money(el + hpl),
            "टीप" to "अंतिम रक्कमेसाठी BMC सेवा नियम, कमाल मर्यादा व पात्र दिवस पडताळा."
        ))
    }
}
