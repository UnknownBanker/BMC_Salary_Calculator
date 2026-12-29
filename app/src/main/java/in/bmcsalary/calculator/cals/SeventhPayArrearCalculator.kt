package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** ७वा वेतन थकबाकी: वेबसाइटवरील कालखंड आणि DA गृहीतकांवर आधारित गणना. */
object SeventhPayArrearCalculator {
    const val calculatorId = 9
    fun calculate(spec: CalculatorSpec, v: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        fun n(key: String) = v[key]?.toDoubleOrNull() ?: 0.0
        val seven = listOf(n("bp7j16"), n("bp7j16b"), n("bp7j17"), n("bp7j18"))
        val six = listOf(n("bp6j16") + n("grpJ16"), n("bp6j16b") + n("grpJ16b"), n("bp6j17") + n("grpJ17"), n("bp6j18") + n("grpJ18"))
        require((seven + six).all { it >= 0 }) { "वेतन आणि ग्रेड पे ऋण असू शकत नाही." }
        val months = listOf(6.0, 12.0, 12.0, 6.0)
        val total7 = seven.zip(months).sumOf { it.first * it.second }
        val total6 = six.zip(months).sumOf { it.first * it.second }
        val da7 = seven[1] * .02 * 6 + seven[2] * (.04 + .05 + .07) * 6 + seven[3] * .09 * 6
        val da6 = (six[0] * 1.25 + six[1] * (1.32 + 1.36) + six[2] * (1.39 + 1.42) + six[3] * 1.48) * 6
        val basicDiff = total7 - total6
        val daDiff = da7 - da6
        val total = basicDiff + daDiff
        fun money(x: Double) = "₹%,.2f".format(x)
        return CalcResult(spec.name, listOf(
            "एकूण ७वा वेतन मूळ" to money(total7),
            "एकूण ६वा वेतन + ग्रेड पे" to money(total6),
            "मूळ वेतन फरक" to money(basicDiff),
            "DA फरक (गृहीत दरांनुसार)" to money(daDiff),
            "एकूण अंदाजित थकबाकी" to money(total),
            "प्रत्येक ५ हप्त्यांचा अंदाज" to money(total / 5.0),
            "टीप" to "कालखंड आणि DA दरांच्या गृहीतकांवर आधारित; सेवा नोंदी व अधिकृत आदेशांशी पडताळणी आवश्यक."
        ))
    }
}
