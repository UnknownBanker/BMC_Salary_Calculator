package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.round

/** 8th CPC illustrative 36-month salary and arrears model; not an official pay order. */
object EightPaySalaryArrearCalculator {
    const val calculatorId = 1
    private data class Period(val name: String, val oldDa: Double, val newDa: Double)
    private data class PeriodResult(
        val period: Period, val oldBasic: Double, val revisedBasic: Double,
        val basicDifference: Double, val daDifference: Double,
        val monthlyDifference: Double, val sixMonthArrear: Double
    )
    private val periods = listOf(
        Period("जानेवारी २०२६ – जून २०२६", 60.0, 0.0),
        Period("जुलै २०२६ – डिसेंबर २०२६", 63.0, 3.0),
        Period("जानेवारी २०२७ – जून २०२७", 66.0, 6.0),
        Period("जुलै २०२७ – डिसेंबर २०२७", 69.0, 9.0),
        Period("जानेवारी २०२८ – जून २०२८", 71.0, 11.0),
        Period("जुलै २०२८ – डिसेंबर २०२८", 73.0, 13.0)
    )

    private fun fitmentScenario(factor: Double) = when (factor) {
        1.83 -> "कमी अंदाज (Conservative estimate)"
        2.28 -> "मध्यम अंदाज (Mid-range estimate)"
        2.57 -> "७वा वेतन आयोग संदर्भ (7th CPC benchmark)"
        2.86 -> "उच्च अंदाज (Upper estimate)"
        else -> "NC-JCM प्रस्ताव"
    }

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basic = values.requiredDouble("basic")
        val factor = values.optionalDouble("fitment", 2.57)
        val roundingUnit = values.optionalDouble("rounding", 100.0)
        require(basic > 0.0 && factor in listOf(1.83, 2.28, 2.57, 2.86, 3.833) && roundingUnit in listOf(1.0, 100.0)) {
            "इनपुट तपासा."
        }
        fun roundBasic(value: Double) = if (roundingUnit == 100.0) round(value / 100.0) * 100.0 else value
        fun money(value: Double) = "₹%,.2f".format(java.util.Locale.US, value)
        fun percent(value: Double) = "%,.0f%%".format(java.util.Locale.US, value)

        var currentBasic = basic
        val rows = periods.mapIndexed { index, period ->
            if (index > 0 && index % 2 == 1) currentBasic = roundBasic(currentBasic * 1.03)
            val revisedBasic = currentBasic * factor
            val basicDifference = revisedBasic - currentBasic
            val daDifference = revisedBasic * period.newDa / 100.0 - currentBasic * period.oldDa / 100.0
            val monthlyDifference = basicDifference + daDifference
            PeriodResult(period, currentBasic, revisedBasic, basicDifference, daDifference, monthlyDifference, monthlyDifference * 6.0)
        }
        val first = rows.first()
        val totalArrear = rows.sumOf { it.sixMonthArrear }
        val lines = mutableListOf(
            "सध्याचे मूळ वेतन" to money(basic),
            "८व्या वेतनानुसार नवीन मूळ वेतन" to money(first.revisedBasic),
            "मासिक मूळ वेतन वाढ" to money(first.revisedBasic - first.oldBasic),
            "जानेवारी २०२६ मासिक एकूण फरक" to money(first.monthlyDifference),
            "जानेवारी २०२६ सहा महिन्यांचा फरक" to money(first.sixMonthArrear),
            "३६ महिन्यांची एकूण अंदाजित थकबाकी" to money(totalArrear),
            "फिटमेंट गुणक" to if (factor == 3.833) "%.3f".format(java.util.Locale.US, factor) else "%.2f".format(java.util.Locale.US, factor),
            "फिटमेंट संदर्भ" to fitmentScenario(factor),
            "मूळ वेतन वाढ राउंडिंग" to if (roundingUnit == 100.0) "₹१००" else "अचूक"
        )
        rows.forEachIndexed { index, row ->
            val prefix = "कालखंड ${index + 1} – ${row.period.name}"
            lines += "$prefix – जुने मूळ वेतन" to money(row.oldBasic)
            lines += "$prefix – नवीन मूळ वेतन" to money(row.revisedBasic)
            lines += "$prefix – जुना DA दर" to percent(row.period.oldDa)
            lines += "$prefix – नवीन DA दर" to percent(row.period.newDa)
            lines += "$prefix – मूळ वेतन फरक" to money(row.basicDifference)
            lines += "$prefix – DA फरक" to money(row.daDifference)
            lines += "$prefix – मासिक एकूण फरक" to money(row.monthlyDifference)
            lines += "$prefix – सहा महिन्यांची थकबाकी" to money(row.sixMonthArrear)
        }
        lines += "गृहीतके" to "जानेवारी २०२६ पासून ३६ महिने; सुरुवातीचा DA ६०%; सहा महिन्यांनी DA बदल; जुलैमध्ये ३% वार्षिक वाढ."
        lines += "टीप" to "हा केवळ नमुना-आधारित अंदाज आहे. फिटमेंट, DA, प्रभावी दिनांक व थकबाकीचे अधिकृत नियम घोषित झालेले नाहीत."
        return CalcResult(spec.name, lines)
    }
}
