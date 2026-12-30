package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.roundToLong

/** जुलै २०२६ वेतनवाढ — दिलेल्या BMC HTML मधील गणिताप्रमाणे. */
object IncrementCalculator {
    const val calculatorId = 2

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        val basicPay = values.requiredDouble("basic")
        val daPercent = values.optionalDouble("da", 63.0)

        require(basicPay > 0.0 && daPercent in 0.0..100.0) {
            "मूळ वेतन किंवा DA टक्केवारी तपासा."
        }

        // HTML: Math.round((basicPay * 1.03) / 100) * 100
        fun roundRupee(value: Double) = value.roundToLong().toDouble()
        val newBasicPay = roundRupee((basicPay * 1.03) / 100.0) * 100.0

        val daOld = roundRupee(basicPay * daPercent / 100.0)
        val daNew = roundRupee(newBasicPay * daPercent / 100.0)
        val hraOld = roundRupee(basicPay * 0.30)
        val hraNew = roundRupee(newBasicPay * 0.30)
        val taOld = if (basicPay < 24200.0) 1000.0 else 2700.0
        val taNew = if (newBasicPay < 24200.0) 1000.0 else 2700.0

        val totalOld = basicPay + daOld + hraOld + taOld
        val totalNew = newBasicPay + daNew + hraNew + taNew

        fun money(value: Double) = IndianCurrency.format(value)
        fun row(label: String, old: Double, new: Double) =
            listOf(label to money(old), "${label} — नवीन" to money(new), "${label} — वाढ" to money(new - old))

        return CalcResult(spec.name, buildList {
            add("DA दर" to "${daPercent.toInt()}%")
            add("नवीन मूळ वेतन" to money(newBasicPay))
            addAll(row("मूळ वेतन", basicPay, newBasicPay))
            addAll(row("DA", daOld, daNew))
            addAll(row("HRA (३०%)", hraOld, hraNew))
            addAll(row("TA", taOld, taNew))
            add("सध्याचे एकूण वेतन" to money(totalOld))
            add("नवीन एकूण वेतन" to money(totalNew))
            add("एकूण वेतनवाढ" to money(totalNew - totalOld))
        })
    }
}
