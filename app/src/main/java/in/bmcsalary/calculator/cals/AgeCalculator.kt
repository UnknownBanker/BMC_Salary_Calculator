package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeParseException
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import java.util.Locale

/** DD/MM/YYYY स्वरूपातील दोन तारखांमधील पूर्ण वय. */
private val ageDateFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu", Locale.ROOT).withResolverStyle(ResolverStyle.STRICT)
object AgeCalculator {
    const val calculatorId = 14
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        return try {
            val dob = LocalDate.parse(values["date"].orEmpty(), ageDateFormatter)
            val asOf = values["asOf"]?.takeIf { it.isNotBlank() }?.let { LocalDate.parse(it, ageDateFormatter) } ?: LocalDate.now()
            require(!asOf.isBefore(dob)) { "गणना दिनांक जन्मदिनांकापूर्वी असू शकत नाही." }
            val age = Period.between(dob, asOf)
            CalcResult(spec.name, listOf(
                "जन्मदिनांक" to dob.format(ageDateFormatter),
                "गणना दिनांक" to asOf.format(ageDateFormatter),
                "वय" to "${age.years} वर्षे, ${age.months} महिने, ${age.days} दिवस"
            ))
        } catch (e: DateTimeParseException) {
            CalcResult(spec.name, listOf("सूचना" to "दोन्ही दिनांक DD/MM/YYYY स्वरूपात भरा. उदा. 25/12/1990."))
        } catch (e: IllegalArgumentException) {
            CalcResult(spec.name, listOf("सूचना" to (e.message ?: "दिनांक तपासा.")))
        }
    }
}
