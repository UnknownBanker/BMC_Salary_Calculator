package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** ६३% DA सह कम्युटेशनपूर्व व कम्युटेशननंतरचे पेन्शन मॉडेल. */
object DaWithCommutationCalculator {
    const val calculatorId = 15
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val pension = v.requiredDouble("pension")
        val commutedFlag = v.requiredDouble("commuted")
        require(pension >= 0 && commutedFlag in 0.0..1.0) { "निवृत्तीवेतन किंवा कम्युटेशन पर्याय तपासा." }
        val da = pension * 0.63
        val commuted = if (commutedFlag >= 1) pension * 0.40 else 0.0
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "DA (६३%)" to money(da),
            "कम्युटेशनपूर्व मासिक पेन्शन + DA" to money(pension + da),
            "कम्युटेशन कपात (४०% मॉडेल)" to money(commuted),
            "कम्युटेशननंतर मासिक पेन्शन + DA" to money(pension - commuted + da),
            "टीप" to "या अंदाजात DA पूर्ण मूळ निवृत्तीवेतनावर मोजला आहे. प्रत्यक्ष कम्युटेशन व DA देयक संबंधित सेवा नियमांनुसार तपासा."
        ))
    }
}
