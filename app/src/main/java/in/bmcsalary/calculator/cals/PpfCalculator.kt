package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

object PpfCalculator {
    const val calculatorId = 26
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val annual = values.requiredPositive("annual")
        require(annual <= 150000.0) { "वार्षिक गुंतवणूक ₹१,५०,००० पेक्षा जास्त असू शकत नाही." }
        val rate = values.requiredRate("rate") / 100.0
        val years = values.requiredPositive("years").toInt()
        require(years in 15..50) { "या अंदाजासाठी कालावधी १५ ते ५० वर्षांदरम्यान असावा." }
        var balance = 0.0
        var invested = 0.0
        repeat(years) {
            // वार्षिक योगदान आर्थिक वर्षाच्या सुरुवातीला (एप्रिलमध्ये) जमा झाल्याचे गृहीतक.
            balance = (balance + annual) * (1.0 + rate)
            invested += annual
        }
        return CalcResult(spec.name, listOf(
            "एकूण गुंतवणूक" to IndianCurrency.format(invested),
            "एकूण व्याज" to IndianCurrency.format(balance - invested),
            "मॅच्युरिटी रक्कम" to IndianCurrency.format(balance),
            "गृहीतक" to "प्रत्येक आर्थिक वर्षाच्या सुरुवातीला वार्षिक योगदान; स्थिर व्याजदर. प्रत्यक्ष PPF व्याज मासिक किमान शिल्लक व सरकारी दरानुसार."
        ))
    }
}