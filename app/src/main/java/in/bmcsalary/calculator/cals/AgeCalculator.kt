package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeParseException

/** दोन तारखांमधील पूर्ण वय. */
object AgeCalculator {
    const val calculatorId = 17
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        require(spec.id == calculatorId)
        return try {
            val dob = LocalDate.parse(values["date"].orEmpty())
            val asOf = LocalDate.parse(values["asOf"]?.takeIf { it.isNotBlank() } ?: LocalDate.now().toString())
            require(!asOf.isBefore(dob)) { "गणना दिनांक जन्मदिनांकापूर्वी असू शकत नाही." }
            val age = Period.between(dob, asOf)
            CalcResult(spec.name, listOf(
                "जन्मदिनांक" to dob.toString(),
                "गणना दिनांक" to asOf.toString(),
                "वय" to "${age.years} वर्षे, ${age.months} महिने, ${age.days} दिवस"
            ))
        } catch (e: DateTimeParseException) {
            CalcResult(spec.name, listOf("सूचना" to "दोन्ही दिनांक YYYY-MM-DD स्वरूपात भरा."))
        } catch (e: IllegalArgumentException) {
            CalcResult(spec.name, listOf("सूचना" to (e.message ?: "दिनांक तपासा.")))
        }
    }
}
