package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.round

/** ८वा वेतन आयोग: ३६ महिन्यांचा नमुना थकबाकी अंदाज; अधिकृत आदेश नाही. */
object EightPaySalaryArrearCalculator {
    const val calculatorId = 1
    private val periods = listOf(60.0 to 0.0, 63.0 to 3.0, 66.0 to 6.0, 69.0 to 9.0, 71.0 to 11.0, 73.0 to 13.0)
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values["basic"]?.toDoubleOrNull() ?: 0.0
        val factor = values["fitment"]?.toDoubleOrNull()?.takeIf { it > 0 } ?: 2.10
        val unit = values["rounding"]?.toDoubleOrNull()?.takeIf { it > 0 } ?: 100.0
        require(basic >= 0 && factor in 1.0..5.0 && unit in 1.0..1000.0) { "इनपुट तपासा." }
        var oldBasic = basic
        var arrears = 0.0
        periods.forEachIndexed { index, (oldDaRate, newDaRate) ->
            if (index > 0 && index % 2 == 1) oldBasic = round(oldBasic * 1.03 / unit) * unit
            val revisedBasic = oldBasic * factor
            val oldTotal = oldBasic * (1 + oldDaRate / 100)
            val newTotal = revisedBasic * (1 + newDaRate / 100)
            arrears += (newTotal - oldTotal) * 6
        }
        val revised = round(basic * factor / unit) * unit
        fun money(v: Double) = "₹%,.2f".format(v)
        return CalcResult(spec.name, listOf(
            "अंदाजित नवीन मूळ वेतन" to money(revised),
            "मासिक मूळ वेतन फरक" to money(revised - basic),
            "३६ महिन्यांची नमुना थकबाकी" to money(arrears),
            "गृहीत फिटमेंट गुणक" to "%.2f".format(factor),
            "टीप" to "DA आणि लागू दिनांक गृहीतकांवर आधारित नमुना; अधिकृत ८वा वेतन आयोग आदेश नाही."
        ))
    }
}
