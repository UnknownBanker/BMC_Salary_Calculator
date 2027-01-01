package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec
import kotlin.math.pow

object NpsCalculator {
    const val calculatorId = 27
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val age = values.requiredWholePositive("age", 18, 74)
        val retirementAge = values.requiredWholePositive("retirementAge", 19, 75)
        val monthly = values.requiredPositive("monthly")
        val annualRate = values.requiredRate("rate") / 100.0
        val annuityPercent = values.requiredRate("annuity") / 100.0
        val annuityRate = values.requiredRate("annuityRate") / 100.0
        require(age < retirementAge && retirementAge <= 75.0) { "निवृत्तीचे वय सध्याच्या वयापेक्षा जास्त व ७५ पर्यंत असावे." }
        val months = ((retirementAge - age) * 12.0).toInt()
        require(months in 1..900) { "गुंतवणुकीचा कालावधी तपासा." }
        val monthlyRate = (1.0 + annualRate).pow(1.0 / 12.0) - 1.0
        val corpus = if (monthlyRate == 0.0) monthly * months else
            monthly * ((1.0 + monthlyRate).pow(months) - 1.0) / monthlyRate * (1.0 + monthlyRate)
        val invested = monthly * months
        val annuityCorpus = corpus * annuityPercent
        val lumpSum = corpus - annuityCorpus
        val monthlyPension = annuityCorpus * annuityRate / 12.0
        return CalcResult(spec.name, listOf(
            "एकूण गुंतवणूक" to IndianCurrency.format(invested),
            "अंदाजित परतावा" to IndianCurrency.format(corpus - invested),
            "निवृत्तीवेळचा अंदाजित निधी" to IndianCurrency.format(corpus),
            "अॅन्युइटीसाठी निधी" to IndianCurrency.format(annuityCorpus),
            "एकरकमी रक्कम" to IndianCurrency.format(lumpSum),
            "अंदाजित मासिक पेन्शन" to IndianCurrency.format(monthlyPension),
            "गृहीतक" to "मासिक हप्ता महिन्याच्या सुरुवातीला; स्थिर परतावा. अॅन्युइटी व एकरकमी वाटप हे वापरकर्त्याचे गृहीतक; लागू NPS निर्गमन नियम तपासा."
        ))
    }
}