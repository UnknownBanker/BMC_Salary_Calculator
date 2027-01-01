package `in`.bmcsalary.calculator.cals

import `in`.bmcsalary.calculator.CalcResult
import `in`.bmcsalary.calculator.CalculatorSpec

/** TA आणि CEA पात्रतेचा वेबसाइटवरील स्थिर दरांनुसार अंदाज. */
object TaAndCeaCalculator {
    const val calculatorId = 9
    fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult {
        val basic = values.requiredDouble("basic")
        val payLevelValue = values.requiredDouble("payLevel")
        require(basic >= 0 && payLevelValue % 1.0 == 0.0) { "मूळ वेतन किंवा पे-लेव्हल तपासा." }
        val ta = transportAllowance(basic, payLevelValue.toInt())
        val cea = 13500.0
        fun money(v: Double) = IndianCurrency.format(v)
        return CalcResult(spec.name, listOf(
            "प्रवास भत्ता (TA)" to money(ta),
            "बाल शिक्षण भत्ता (CEA)" to money(cea),
            "TA वार्षिक अंदाज (१२ महिने)" to money(ta * 12.0),
            "CEA वार्षिक रक्कम" to money(cea),
            "एकूण वार्षिक अंदाज" to money(ta * 12.0 + cea),
            "टीप" to "TA साठी प्रवास सुविधा, कार्यालयापासूनचे अंतर, पूर्ण महिन्याची अनुपस्थिती आणि विशेष दिव्यांग दरांची पात्रता तपासलेली नाही. CEA पात्रता व मुलांची संख्या स्वतंत्रपणे तपासा."
        ))
    }
}
