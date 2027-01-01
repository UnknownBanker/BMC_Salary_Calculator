package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle

/** ५८ वर्षे वयाच्या निवृत्तीचा दिनांक. */
object RetirementDateCalculator {
    const val calculatorId = 4
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val raw = values["date"].orEmpty()
        val dob = try {
            try { LocalDate.parse(raw) }
            catch (_: DateTimeParseException) { LocalDate.parse(raw, DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)) }
        } catch (_: DateTimeParseException) {
            return CalcResult(spec.name, listOf("सूचना" to "जन्मदिनांक DD/MM/YYYY स्वरूपात भरा."))
        }
        if (dob.isAfter(LocalDate.now())) {
            return CalcResult(spec.name, listOf("सूचना" to "जन्मदिनांक भविष्यातील असू शकत नाही."))
        }
        val age58 = dob.plusYears(58)
        val retirement = if (dob.dayOfMonth == 1) age58.minusDays(1)
            else age58.withDayOfMonth(age58.lengthOfMonth())
        return CalcResult(spec.name, listOf(
            "जन्मदिनांक" to dob.format(DateTimeFormatter.ofPattern("dd/MM/uuuu")),
            "निवृत्ती दिनांक (वय ५८)" to retirement.format(DateTimeFormatter.ofPattern("dd/MM/uuuu"))
        ))
    }
}
