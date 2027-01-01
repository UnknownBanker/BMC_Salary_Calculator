package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import kotlin.math.pow

/** RetirementPlanningCalculator — गुंतवणुकीचा केवळ अंदाज; हमी नाही. */
object RetirementPlanningCalculator {
    const val calculatorId = 22

    private val dateFormat = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val dob = runCatching { LocalDate.parse(values["dob"].orEmpty()) }.getOrElse {
            runCatching { LocalDate.parse(values["dob"].orEmpty(), dateFormat) }.getOrElse {
                throw IllegalArgumentException("कर्मचारी प्रोफाइलमधील जन्मतारीख तपासा.")
            }
        }
        val now = LocalDate.now()
        require(!dob.isAfter(now)) { "जन्मतारीख भविष्यातील असू शकत नाही." }
        val retirement = dob.plusYears(58).let { age58 ->
            if (dob.dayOfMonth == 1) age58.minusDays(1) else age58.withDayOfMonth(age58.lengthOfMonth())
        }
        val monthsToRetirement = if (retirement.isAfter(now)) java.time.temporal.ChronoUnit.MONTHS.between(now, retirement).toInt().coerceAtLeast(0) else 0
        val expense = values.requiredPositive("monthlyExpense")
        val corpus = values.requiredNonNegative("currentCorpus")
        val preReturn = values.requiredRate("preReturn")
        val postReturn = values.requiredRate("postReturn")
        val inflation = values.requiredRate("inflation")
        val life = values.requiredPositive("lifeExpectancy").toInt()
        val currentAge = java.time.Period.between(dob, now).years
        require(life > 58 && life > currentAge) { "अपेक्षित आयुर्मान सध्याच्या वयापेक्षा आणि ५८ वर्षांपेक्षा जास्त असावे." }
        val retirementAge = 58
        val retirementMonths = (life - retirementAge) * 12
        val inflationMonthly = (1.0 + inflation / 100.0).pow(1.0 / 12.0) - 1.0
        val preMonthly = (1.0 + preReturn / 100.0).pow(1.0 / 12.0) - 1.0
        val postMonthly = (1.0 + postReturn / 100.0).pow(1.0 / 12.0) - 1.0
        val retirementExpense = expense * (1.0 + inflationMonthly).pow(monthsToRetirement)
        val ratio = (1.0 + inflationMonthly) / (1.0 + postMonthly)
        val requiredAtRetirement = if (kotlin.math.abs(postMonthly - inflationMonthly) < 1e-10) {
            retirementExpense * retirementMonths / (1.0 + postMonthly)
        } else {
            retirementExpense * (1.0 - ratio.pow(retirementMonths)) / (postMonthly - inflationMonthly)
        }
        val futureSavings = corpus * (1.0 + preMonthly).pow(monthsToRetirement)
        val gap = requiredAtRetirement - futureSavings
        val sipFactor = if (monthsToRetirement == 0) 0.0 else if (preMonthly == 0.0) monthsToRetirement.toDouble()
            else ((1.0 + preMonthly).pow(monthsToRetirement) - 1.0) / preMonthly * (1.0 + preMonthly)
        val requiredSip = if (gap <= 0.0 || monthsToRetirement == 0) 0.0 else gap / sipFactor
        return CalcResult(spec.name, listOf(
            "जन्मदिनांक" to dob.format(dateFormat),
            "निवृत्ती दिनांक (वय ५८)" to retirement.format(dateFormat),
            "निवृत्तीपर्यंतचे महिने" to monthsToRetirement.toString(),
            "निवृत्तीच्या वेळी अपेक्षित मासिक खर्च" to IndianCurrency.format(retirementExpense),
            "आवश्यक निवृत्ती निधी" to IndianCurrency.format(requiredAtRetirement),
            "सध्याच्या बचतीचे निवृत्तीवेळचे मूल्य" to IndianCurrency.format(futureSavings),
            (if (gap > 0.0) "निधीतील तूट" else "अतिरिक्त निधी") to IndianCurrency.format(kotlin.math.abs(gap)),
            "आवश्यक मासिक एसआयपी" to if (monthsToRetirement == 0 && gap > 0.0) "निवृत्ती दिनांक उलटला; गुंतवणुकीसाठी कालावधी उपलब्ध नाही." else IndianCurrency.format(requiredSip),
            "गृहीतके" to "निवृत्ती वय ५८; मासिक पैसे काढणे; महागाई व परतावा स्थिर; कर व फंड खर्च वगळले."
        ))
    }

}
