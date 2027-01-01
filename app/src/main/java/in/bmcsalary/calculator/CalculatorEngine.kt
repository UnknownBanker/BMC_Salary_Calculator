package `in`.bmcsalary.calculator


data class CalcField(val key: String, val label: String, val hint: String = "0")
data class CalculatorSpec(val id: Int, val name: String, val category: String, val description: String, val fields: List<CalcField>)

private fun f(vararg pairs: Pair<String, String>) = pairs.map { CalcField(it.first, it.second) }

val calculatorCatalog = listOf(
    CalculatorSpec(1,"8th Pay Salary & Arrear Calculator","Salary","नवीन वेतन आणि थकबाकीचा अंदाज",f("basic" to "सध्याचे मूळ वेतन","fitment" to "फिटमेंट गुणक (१.८३, २.२८, २.५७, २.८६ किंवा ३.८३३)")),
    CalculatorSpec(2,"Increment Calculator July 2026","Salary","वार्षिक वेतनवाढ",f("basic" to "मूळ वेतन","da" to "DA (%)")),
    CalculatorSpec(3,"8th Pay Salary Calculator","Salary","फिटमेंट गुणकानुसार अंदाजित वेतन",f("basic" to "७वा वेतन आयोग मूळ वेतन","fitment" to "फिटमेंट गुणक (१.८३, २.२८, २.५७, २.८६ किंवा ३.८३३)")),
    CalculatorSpec(4,"Retirement Date Calculator","Retirement","निवृत्ती दिनांक",f("date" to "जन्मदिनांक (DD/MM/YYYY)")),
    CalculatorSpec(5,"7th CPC LTA Calculator","Allowance","मूळ वेतनानुसार बीएमसी एलटीए रक्कम",f("basic" to "मूळ वेतन")),
    CalculatorSpec(6,"7th CPC Salary Calculator","Salary","७व्या वेतन आयोगानुसार वेतन",f("basic" to "मूळ वेतन","da" to "DA (%)","wa" to "धुलाई भत्ता")),
    CalculatorSpec(7,"Retirement Benefit Calculator 2026","Retirement","निवृत्ती लाभांचा अंदाज",f("basic" to "शेवटचे मूळ वेतन","avg10Basic" to "मागील १० महिन्यांचे सरासरी पात्र वेतन (ऐच्छिक)","gratuityWage" to "PG Act साठी पात्र मासिक वेतन (ऐच्छिक)","years" to "पात्र सेवा वर्षे","elDays" to "EL शिल्लक दिवस","commutationFactor" to "कम्युटेशन फॅक्टर")),
    CalculatorSpec(8,"UPS Lumpsum Amount Calculator","Retirement","UPS एकरकमी रक्कम अंदाज",f("basic" to "मूळ वेतन","years" to "एकूण सेवा वर्षे")),
    CalculatorSpec(9,"TA and CEA Calculator","Allowance","TA आणि बाल शिक्षण भत्ता",f()),
    CalculatorSpec(10,"BMC Pensioners DA Calculator","Pension","निवृत्तीवेतनावरील DA",f("pension" to "मूळ निवृत्तीवेतन")),
    CalculatorSpec(11,"Comparison Old vs New Tax Calculator","Tax","जुन्या व नव्या करपद्धतीची तुलना",f("income" to "वार्षिक उत्पन्न","oldDed" to "जुन्या पद्धतीतील वजावट","newDed" to "नव्या पद्धतीतील वजावट","resident" to "निवासी करदाता? (१ = होय, ० = नाही; रिक्त = होय)")),
    CalculatorSpec(12,"DA Calculator with & without Commutation","Pension","कम्युटेशनसह व विना DA",f("pension" to "मूळ निवृत्तीवेतन","commuted" to "कम्युटेशन केले आहे का? (१ = होय, ० = नाही)")),
    CalculatorSpec(13,"HPL & EL Encashment Calculator","Retirement","रजा रोखीकरण अंदाज",f("basic" to "मूळ वेतन","elDays" to "EL दिवस","hplDays" to "HPL दिवस")),
    CalculatorSpec(14,"Age Calculator","Utility","वय वर्षे, महिने व दिवस",f("date" to "जन्मदिनांक (DD/MM/YYYY)","asOf" to "ज्या दिनांकापर्यंत वय काढायचे (DD/MM/YYYY, ऐच्छिक)")),
    CalculatorSpec(15,"UDT Deduction Calculator","Salary","UDT कपात",f("basic" to "मूळ वेतन","rate" to "कपात दर (%)")),
    CalculatorSpec(16,"4% Subsidy Calculator","Loan","४% अनुदान अंदाज",f("interestPaid" to "वर्षभरात भरलेले एकूण व्याज","rate" to "बँकेचा व्याजदर (%)")),
    CalculatorSpec(17,"Income Tax Calculator","Tax","उत्पन्नकराचा प्राथमिक अंदाज",f("income" to "वार्षिक उत्पन्न","deduction" to "वजावट","resident" to "निवासी करदाता? (१ = होय, ० = नाही; रिक्त = होय)")),
    CalculatorSpec(18,"New Tax Regime Calculator","Tax","नवीन करपद्धतीचा प्राथमिक अंदाज",f("income" to "वार्षिक उत्पन्न","deduction" to "वजावट","resident" to "निवासी करदाता? (१ = होय, ० = नाही; रिक्त = होय)")),
    CalculatorSpec(19,"SIP Calculator","Investment","मासिक गुंतवणुकीचा अंदाज; हप्ता पहिल्या आठवड्यात",f("monthly" to "मासिक गुंतवणूक","returnRate" to "अपेक्षित वार्षिक परतावा (%)","years" to "गुंतवणुकीचा कालावधी (वर्षे)")),
    CalculatorSpec(20,"Lump Sum Investment Calculator","Investment","एकरकमी गुंतवणुकीचे भविष्यातील मूल्य",f("principal" to "सुरुवातीची गुंतवणूक","returnRate" to "अपेक्षित वार्षिक परतावा (%)","years" to "गुंतवणुकीचा कालावधी (वर्षे)")),
    CalculatorSpec(21,"Step-up SIP Calculator","Investment","दरवर्षी वाढणाऱ्या एसआयपीचा अंदाज",f("monthly" to "सुरुवातीची मासिक एसआयपी","stepUp" to "वार्षिक वाढ (%)","returnRate" to "अपेक्षित वार्षिक परतावा (%)","years" to "गुंतवणुकीचा कालावधी (वर्षे)")),
    CalculatorSpec(22,"Retirement Planning Calculator","Investment","वय ५८ नुसार निवृत्ती निधीचे नियोजन",f("monthlyExpense" to "सध्याचा मासिक घरखर्च","currentCorpus" to "सध्याची निवृत्ती बचत","preReturn" to "निवृत्तीपूर्व अपेक्षित परतावा (%)","postReturn" to "निवृत्तीनंतर अपेक्षित परतावा (%)","inflation" to "महागाई दर (%)","lifeExpectancy" to "अपेक्षित आयुर्मान (वर्षे)")),
    CalculatorSpec(23,"Goal-based SIP Calculator","Investment","आर्थिक लक्ष्य गाठण्यासाठी आवश्यक मासिक एसआयपी",f("target" to "अपेक्षित लक्ष्य रक्कम","returnRate" to "अपेक्षित वार्षिक परतावा (%)","years" to "कालावधी (वर्षे)")),
    CalculatorSpec(24,"Fixed Deposit Calculator","Investment","मुदत ठेवीची मॅच्युरिटी रक्कम",f("principal" to "ठेव रक्कम","rate" to "वार्षिक व्याजदर (%)","years" to "कालावधी (वर्षे)","frequency" to "चक्रवाढ वारंवारता (१/२/४/१२)")),
    CalculatorSpec(25,"Recurring Deposit Calculator","Investment","मासिक आवर्ती ठेवीची मॅच्युरिटी रक्कम",f("monthly" to "मासिक हप्ता","rate" to "वार्षिक व्याजदर (%)","months" to "कालावधी (महिने)")),
    CalculatorSpec(26,"PPF Calculator","Investment","पीपीएफ गुंतवणुकीचा अंदाज",f("annual" to "वार्षिक गुंतवणूक (कमाल ₹१,५०,०००)","rate" to "वार्षिक व्याजदर (%)","years" to "कालावधी (किमान १५ वर्षे)")),
    CalculatorSpec(27,"NPS Calculator","Investment","एनपीएस निवृत्ती निधी व पेन्शनचा अंदाज",f("age" to "सध्याचे वय","retirementAge" to "निवृत्तीचे वय","monthly" to "मासिक गुंतवणूक","rate" to "अपेक्षित वार्षिक परतावा (%)","annuity" to "अॅन्युइटीसाठी निधी (%)","annuityRate" to "अपेक्षित अॅन्युइटी दर (%)")),
    CalculatorSpec(28,"Compound Interest Calculator","Investment","चक्रवाढ व्याज व अंतिम रक्कम",f("principal" to "मूळ रक्कम","rate" to "वार्षिक व्याजदर (%)","years" to "कालावधी (वर्षे)","frequency" to "चक्रवाढ वारंवारता (१/२/४/१२)")),
    CalculatorSpec(29,"EMI Calculator","Loan","कर्जाचा मासिक हप्ता व एकूण व्याज",f("principal" to "कर्जाची रक्कम","rate" to "वार्षिक व्याजदर (%)","months" to "कर्जाचा कालावधी (महिने)")),
    CalculatorSpec(30,"CAGR Calculator","Investment","गुंतवणुकीचा वार्षिक चक्रवाढ वाढदर",f("initial" to "सुरुवातीची गुंतवणूक","final" to "अंतिम गुंतवणूक मूल्य","years" to "गुंतवणुकीचा कालावधी (वर्षे)"))
)

data class CalcResult(val title: String, val lines: List<Pair<String,String>>) {
    fun asText() = (listOf(title) + lines.map { "${it.first}: ${it.second}" }).joinToString("\n")
}

/** प्रत्येक कॅल्क्युलेटरला त्याच्या स्वतंत्र cals मॉड्यूलकडे पाठवते. */
fun calculate(spec: CalculatorSpec, values: Map<String, String>): CalcResult =
    when (spec.id) {
        1 -> `in`.bmcsalary.calculator.cals.EightPaySalaryArrearCalculator.calculate(spec, values)
        2 -> `in`.bmcsalary.calculator.cals.IncrementCalculator.calculate(spec, values)
        3 -> `in`.bmcsalary.calculator.cals.EightPaySalaryCalculator.calculate(spec, values)
        4 -> `in`.bmcsalary.calculator.cals.RetirementDateCalculator.calculate(spec, values)
        5 -> `in`.bmcsalary.calculator.cals.SeventhCpcLtaCalculator.calculate(spec, values)
        6 -> `in`.bmcsalary.calculator.cals.SeventhCpcSalaryCalculator.calculate(spec, values)
        7 -> `in`.bmcsalary.calculator.cals.RetirementBenefit2026Calculator.calculate(spec, values)
        8 -> `in`.bmcsalary.calculator.cals.UpsLumpsumCalculator.calculate(spec, values)
        9 -> `in`.bmcsalary.calculator.cals.TaAndCeaCalculator.calculate(spec, values)
        10 -> `in`.bmcsalary.calculator.cals.BmcPensionersDaCalculator.calculate(spec, values)
        11 -> `in`.bmcsalary.calculator.cals.OldVsNewTaxCalculator.calculate(spec, values)
        12 -> `in`.bmcsalary.calculator.cals.DaWithCommutationCalculator.calculate(spec, values)
        13 -> `in`.bmcsalary.calculator.cals.HplElEncashmentCalculator.calculate(spec, values)
        14 -> `in`.bmcsalary.calculator.cals.AgeCalculator.calculate(spec, values)
        15 -> `in`.bmcsalary.calculator.cals.UdtDeductionCalculator.calculate(spec, values)
        16 -> `in`.bmcsalary.calculator.cals.FourPercentSubsidyCalculator.calculate(spec, values)
        17 -> `in`.bmcsalary.calculator.cals.IncomeTaxCalculator.calculate(spec, values)
        18 -> `in`.bmcsalary.calculator.cals.NewTaxRegimeCalculator.calculate(spec, values)
        19 -> `in`.bmcsalary.calculator.cals.SipCalculator.calculate(spec, values)
        20 -> `in`.bmcsalary.calculator.cals.LumpsumInvestmentCalculator.calculate(spec, values)
        21 -> `in`.bmcsalary.calculator.cals.StepUpSipCalculator.calculate(spec, values)
        22 -> `in`.bmcsalary.calculator.cals.RetirementPlanningCalculator.calculate(spec, values)
        23 -> `in`.bmcsalary.calculator.cals.GoalSipCalculator.calculate(spec, values)
        24 -> `in`.bmcsalary.calculator.cals.FixedDepositCalculator.calculate(spec, values)
        25 -> `in`.bmcsalary.calculator.cals.RecurringDepositCalculator.calculate(spec, values)
        26 -> `in`.bmcsalary.calculator.cals.PpfCalculator.calculate(spec, values)
        27 -> `in`.bmcsalary.calculator.cals.NpsCalculator.calculate(spec, values)
        28 -> `in`.bmcsalary.calculator.cals.CompoundInterestCalculator.calculate(spec, values)
        29 -> `in`.bmcsalary.calculator.cals.EmiCalculator.calculate(spec, values)
        30 -> `in`.bmcsalary.calculator.cals.CagrCalculator.calculate(spec, values)
        else -> error("Unknown calculator id: ${spec.id}")
    }
