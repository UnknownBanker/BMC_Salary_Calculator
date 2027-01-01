package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.roundToLong

/** July 2026 increment calculation based on the supplied BMC HTML. */
object IncrementCalculator {
    const val calculatorId = 2

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val basicPay = values.requiredDouble("basic")
        val daPercent = values.optionalDouble("da", 63.0)
        val payLevelValue = values.requiredDouble("payLevel")
        require(payLevelValue % 1.0 == 0.0) { "पे-लेव्हल पूर्ण संख्या असावा." }
        val payLevel = payLevelValue.toInt()

        require(basicPay > 0.0 && daPercent in 0.0..100.0) {
            "मूळ वेतन किंवा DA टक्केवारी तपासा."
        }

        // HTML: Math.round((basicPay * 1.03) / 100) * 100
        fun roundRupee(value: Double) = value.roundToLong().toDouble()
        val newBasicPay = roundRupee((basicPay * 1.03) / 100.0) * 100.0

        val daOld = roundRupee(basicPay * daPercent / 100.0)
        val daNew = roundRupee(newBasicPay * daPercent / 100.0)
        val hraRate = hraRateForDa(daPercent)
        val hraOld = roundRupee(basicPay * hraRate / 100.0)
        val hraNew = roundRupee(newBasicPay * hraRate / 100.0)
        val taOld = transportAllowance(basicPay, payLevel)
        val taNew = transportAllowance(newBasicPay, payLevel)

        val totalOld = basicPay + daOld + hraOld + taOld
        val totalNew = newBasicPay + daNew + hraNew + taNew

        fun money(value: Double) = IndianCurrency.formatWhole(value)
        fun row(label: String, old: Double, new: Double) =
            listOf(label to money(old), "${label} — नवीन" to money(new), "${label} — वाढ" to money(new - old))

        return CalcResult(spec.name, buildList {
            add("DA दर" to "${daPercent}%")
            addAll(row("मूळ वेतन", basicPay, newBasicPay))
            addAll(row("DA", daOld, daNew))
            addAll(row("HRA (${hraRate.toInt()}%)", hraOld, hraNew))
            addAll(row("TA", taOld, taNew))
            add("सध्याचे एकूण वेतन" to money(totalOld))
            add("नवीन एकूण वेतन" to money(totalNew))
            add("एकूण वेतनवाढ" to money(totalNew - totalOld))
            add("टीप" to "HRA दर DA नुसार आहे; महापालिका निवासस्थानधारकांसाठी स्वतंत्र नियम लागू होऊ शकतात. TA साठी प्रवास सुविधा, अंतर, अनुपस्थिती व विशेष दिव्यांग दरांची पात्रता तपासलेली नाही.")
        })
    }
}
