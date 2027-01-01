package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import kotlin.math.pow

/** LumpsumInvestmentCalculator — गुंतवणुकीचा केवळ अंदाज; हमी नाही. */
object LumpsumInvestmentCalculator {
    const val calculatorId = 20

    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val principal = values.requiredPositive("principal")
        val annual = values.requiredRate("returnRate")
        val years = values.requiredPositive("years")
        require(years <= 100.0) { "कालावधी १०० वर्षांपेक्षा जास्त असू शकत नाही." }
        val future = principal * (1.0 + annual / 100.0).pow(years)
        return CalcResult(spec.name, listOf(
            "सुरुवातीची गुंतवणूक" to IndianCurrency.format(principal),
            "अंदाजित परतावा" to IndianCurrency.format(future - principal),
            "अंतिम अंदाजित रक्कम" to IndianCurrency.format(future)
        ))
    }

}
