package `in`.bmcsalary.calculator


data class CalcField(val key: String, val label: String, val hint: String = "0")
data class CalculatorSpec(val id: Int, val name: String, val category: String, val description: String, val fields: List<CalcField>)

private fun f(vararg pairs: Pair<String, String>) = pairs.map { CalcField(it.first, it.second) }

val calculatorCatalog = listOf(
    CalculatorSpec(1,"8th Pay Salary & Arrear Calculator","Salary","नवीन वेतन आणि थकबाकीचा अंदाज",f("basic" to "सध्याचे मूळ वेतन","fitment" to "फिटमेंट गुणक (२.१० किंवा २.६४)","rounding" to "मूळ वेतन राउंडिंग (१०० किंवा १)")),
    CalculatorSpec(2,"BMC Salary Calculator with 63% DA","Salary","६३% महागाई भत्त्यासह वेतन",f("basic" to "मूळ वेतन","ta" to "प्रवास भत्ता","wa" to "धुलाई भत्ता")),
    CalculatorSpec(3,"Increment Calculator July 2026","Salary","वार्षिक वेतनवाढ",f("basic" to "मूळ वेतन","rate" to "वाढ (%)")),
    CalculatorSpec(4,"8th Pay Salary Calculator","Salary","फिटमेंट गुणकानुसार अंदाजित वेतन",f("basic" to "७वा वेतन आयोग मूळ वेतन","fitment" to "फिटमेंट गुणक (२.१० किंवा २.६४)","rounding" to "मूळ वेतन राउंडिंग (१०० किंवा १)")),
    CalculatorSpec(5,"Retirement Date Calculator","Retirement","निवृत्ती दिनांक",f("date" to "जन्मदिनांक (DD/MM/YYYY)")),
    CalculatorSpec(6,"7th CPC LTA Calculator","Allowance","प्रवास भत्ता पात्रता",f("basic" to "मूळ वेतन","da" to "DA (%)","months" to "पात्र महिन्यांची संख्या","claim" to "दावा रक्कम")),
    CalculatorSpec(7,"7th CPC Salary Calculator","Salary","७व्या वेतन आयोगानुसार वेतन",f("basic" to "मूळ वेतन","da" to "DA (%)","ta" to "प्रवास भत्ता","wa" to "धुलाई भत्ता")),
    CalculatorSpec(8,"Retirement Benefit Calculator 2026","Retirement","निवृत्ती लाभांचा अंदाज",f("basic" to "मूळ वेतन","da" to "DA (%)","years" to "पात्र सेवा वर्षे","elDays" to "EL शिल्लक दिवस","commutationFactor" to "कम्युटेशन फॅक्टर")),
    CalculatorSpec(9,"7th Pay Arrear Calculator","Salary","वेतन फरक व थकबाकी",f("bp7j16" to "जानेवारी २०१६ ७वा मूळ वेतन","bp6j16" to "जानेवारी २०१६ ६वा मूळ वेतन","grpJ16" to "जानेवारी २०१६ ग्रेड पे","bp7j16b" to "जुलै २०१६ ७वा मूळ वेतन","bp6j16b" to "जुलै २०१६ ६वा मूळ वेतन","grpJ16b" to "जुलै २०१६ ग्रेड पे","bp7j17" to "जुलै २०१७ ७वा मूळ वेतन","bp6j17" to "जुलै २०१७ ६वा मूळ वेतन","grpJ17" to "जुलै २०१७ ग्रेड पे","bp7j18" to "जुलै २०१८ ७वा मूळ वेतन","bp6j18" to "जुलै २०१८ ६वा मूळ वेतन","grpJ18" to "जुलै २०१८ ग्रेड पे")),
    CalculatorSpec(10,"UPS Lumpsum Amount Calculator","Retirement","UPS एकरकमी रक्कम अंदाज",f("basic" to "मूळ वेतन","da" to "DA (%)","years" to "एकूण सेवा वर्षे")),
    CalculatorSpec(11,"BMC Teacher Salary Calculator","Salary","शिक्षक वेतन गणना",f("basic" to "मूळ वेतन","da" to "DA (%)","ta" to "प्रवास भत्ता","wa" to "धुलाई भत्ता")),
    CalculatorSpec(12,"TA and CEA Calculator","Allowance","TA आणि बाल शिक्षण भत्ता",f("basic" to "मूळ वेतन")),
    CalculatorSpec(13,"BMC Pensioners DA Calculator","Pension","निवृत्तीवेतनावरील DA",f("pension" to "मूळ निवृत्तीवेतन")),
    CalculatorSpec(14,"Comparison Old vs New Tax Calculator","Tax","जुन्या व नव्या करपद्धतीची तुलना",f("income" to "वार्षिक उत्पन्न","oldDed" to "जुन्या पद्धतीतील वजावट","newDed" to "नव्या पद्धतीतील वजावट")),
    CalculatorSpec(15,"DA Calculator with & without Commutation","Pension","कम्युटेशनसह व विना DA",f("pension" to "मूळ निवृत्तीवेतन","commuted" to "कम्युटेशन केले आहे का? (१ = होय, ० = नाही)")),
    CalculatorSpec(16,"HPL & EL Encashment Calculator","Retirement","रजा रोखीकरण अंदाज",f("basic" to "मूळ वेतन","da" to "DA (%)","elDays" to "EL दिवस","hplDays" to "HPL दिवस")),
    CalculatorSpec(17,"Age Calculator","Utility","वय वर्षे, महिने व दिवस",f("date" to "जन्मदिनांक (DD/MM/YYYY)","asOf" to "ज्या दिनांकापर्यंत वय काढायचे (DD/MM/YYYY, ऐच्छिक)")),
    CalculatorSpec(18,"UDT Deduction Calculator","Salary","UDT कपात",f("basic" to "मूळ वेतन","rate" to "कपात दर (%)")),
    CalculatorSpec(19,"4% Subsidy Calculator","Loan","४% अनुदान अंदाज",f("interestPaid" to "वर्षभरात भरलेले एकूण व्याज","rate" to "बँकेचा व्याजदर (%)")),
    CalculatorSpec(20,"BMC ANM Staff Nurse Salary","Salary","ANM / Staff Nurse वेतन",f("basic" to "मूळ वेतन","da" to "DA (%)","ta" to "प्रवास भत्ता","wa" to "धुलाई भत्ता")),
    CalculatorSpec(21,"Income Tax Calculator","Tax","उत्पन्नकराचा प्राथमिक अंदाज",f("income" to "वार्षिक उत्पन्न","deduction" to "वजावट")),
    CalculatorSpec(22,"New Tax Regime Calculator","Tax","नवीन करपद्धतीचा प्राथमिक अंदाज",f("income" to "वार्षिक उत्पन्न","deduction" to "वजावट"))
)

data class CalcResult(val title: String, val lines: List<Pair<String,String>>) {
    fun asText() = (listOf(title) + lines.map { "${it.first}: ${it.second}" }).joinToString("\n")
}

/** प्रत्येक कॅल्क्युलेटरला त्याच्या स्वतंत्र cals मॉड्यूलकडे पाठवते. */
fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult =
    when (spec.id) {
        1 -> `in`.bmcsalary.calculator.cals.EightPaySalaryArrearCalculator.calculate(spec, values)
        2 -> `in`.bmcsalary.calculator.cals.BmcSalary63DaCalculator.calculate(spec, values)
        3 -> `in`.bmcsalary.calculator.cals.July2026IncrementCalculator.calculate(spec, values)
        4 -> `in`.bmcsalary.calculator.cals.EightPaySalaryCalculator.calculate(spec, values)
        5 -> `in`.bmcsalary.calculator.cals.RetirementDateCalculator.calculate(spec, values)
        6 -> `in`.bmcsalary.calculator.cals.SeventhCpcLtaCalculator.calculate(spec, values)
        7 -> `in`.bmcsalary.calculator.cals.SeventhCpcSalaryCalculator.calculate(spec, values)
        8 -> `in`.bmcsalary.calculator.cals.RetirementBenefit2026Calculator.calculate(spec, values)
        9 -> `in`.bmcsalary.calculator.cals.SeventhPayArrearCalculator.calculate(spec, values)
        10 -> `in`.bmcsalary.calculator.cals.UpsLumpsumCalculator.calculate(spec, values)
        11 -> `in`.bmcsalary.calculator.cals.BmcTeacherSalaryCalculator.calculate(spec, values)
        12 -> `in`.bmcsalary.calculator.cals.TaAndCeaCalculator.calculate(spec, values)
        13 -> `in`.bmcsalary.calculator.cals.BmcPensionersDaCalculator.calculate(spec, values)
        14 -> `in`.bmcsalary.calculator.cals.OldVsNewTaxCalculator.calculate(spec, values)
        15 -> `in`.bmcsalary.calculator.cals.DaWithCommutationCalculator.calculate(spec, values)
        16 -> `in`.bmcsalary.calculator.cals.HplElEncashmentCalculator.calculate(spec, values)
        17 -> `in`.bmcsalary.calculator.cals.AgeCalculator.calculate(spec, values)
        18 -> `in`.bmcsalary.calculator.cals.UdtDeductionCalculator.calculate(spec, values)
        19 -> `in`.bmcsalary.calculator.cals.FourPercentSubsidyCalculator.calculate(spec, values)
        20 -> `in`.bmcsalary.calculator.cals.BmcAnmStaffNurseCalculator.calculate(spec, values)
        21 -> `in`.bmcsalary.calculator.cals.IncomeTaxCalculator.calculate(spec, values)
        22 -> `in`.bmcsalary.calculator.cals.NewTaxRegimeCalculator.calculate(spec, values)
        else -> error("Unknown calculator id: ${spec.id}")
    }
