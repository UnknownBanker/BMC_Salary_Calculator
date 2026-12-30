package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.round

/** ८वा वेतन आयोग: वापरकर्त्याने दिलेल्या fitment factor वर आधारित केवळ अंदाज. */
object EightPaySalaryCalculator {
    const val calculatorId = 4
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values.requiredDouble("basic")
        val factor = values.optionalDouble("fitment", 2.57)
        val unit = values.optionalDouble("rounding", 100.0)
        require(basic >= 0 && factor in listOf(1.83, 2.28, 2.57, 2.86, 3.833) && unit in 1.0..1000.0) { "इनपुट तपासा." }
        val raw = basic * factor
        val revised = round(raw / unit) * unit
        fun money(v: Double) = IndianCurrency.format(v)
        return CalcResult(spec.name, listOf(
            "सध्याचे मूळ वेतन" to money(basic),
            "फिटमेंट गुणक" to if (factor == 3.833) "%.3f".format(factor) else "%.2f".format(factor),
            "फिटमेंट संदर्भ" to when (factor) { 1.83 -> "कमी अंदाज (Conservative estimate)"; 2.28 -> "मध्यम अंदाज (Mid-range estimate)"; 2.57 -> "७वा वेतन आयोग संदर्भ (7th CPC benchmark)"; 2.86 -> "उच्च अंदाज (Upper estimate)"; else -> "NC-JCM प्रस्ताव" },
            "गणनेतील नवीन मूळ वेतन" to money(revised),
            "मूळ वेतनातील फरक" to money(revised - basic),
            "टीप" to "८व्या वेतन आयोगाचे अधिकृत वेतन मॅट्रिक्स उपलब्ध नसल्याने हा केवळ परिस्थिती-आधारित अंदाज आहे."
        ))
    }
}
