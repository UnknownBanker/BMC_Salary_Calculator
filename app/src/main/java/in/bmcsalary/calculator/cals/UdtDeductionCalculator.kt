package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** UDT कपात: वापरकर्त्याने दिलेल्या कपात दरावर आधारित; अधिकृत दर निश्चित नाही. */
object UdtDeductionCalculator {
    const val calculatorId = 18
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = v["basic"]?.toDoubleOrNull() ?: 0.0
        val rate = v["rate"]?.toDoubleOrNull() ?: 0.0
        require(basic >= 0 && rate in 0.0..100.0) { "मूळ वेतन किंवा कपात दर तपासा." }
        val deduction = basic * rate / 100.0
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "वापरलेला कपात दर" to "%.2f%%".format(rate),
            "UDT कपात" to money(deduction),
            "कपातीनंतरची रक्कम" to money(basic - deduction),
            "टीप" to "UDT चा अधिकृत लागू दर खात्रीशीर आदेशातून निश्चित करूनच वापरा."
        ))
    }
}
