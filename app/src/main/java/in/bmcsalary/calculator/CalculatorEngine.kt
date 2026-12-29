package `in`.bmcsalary.calculator

import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeParseException
import java.time.format.DateTimeFormatter
import kotlin.math.roundToLong

data class CalcField(val key: String, val label: String, val hint: String = "0")
data class CalculatorSpec(val id: Int, val name: String, val category: String, val description: String, val fields: List<CalcField>)

private fun f(vararg pairs: Pair<String, String>) = pairs.map { CalcField(it.first, it.second) }

val calculatorCatalog = listOf(
    CalculatorSpec(1,"8th Pay Salary & Arrear Calculator","Salary","नवीन वेतन आणि थकबाकीचा अंदाज",f("basic" to "सध्याचे मूळ वेतन","fitment" to "फिटमेंट गुणक (२.१० किंवा २.६४)","rounding" to "मूळ वेतन राउंडिंग (१०० किंवा १)")),
    CalculatorSpec(2,"BMC Salary Calculator with 63% DA","Salary","६३% महागाई भत्त्यासह वेतन",f("basic" to "मूळ वेतन","ta" to "प्रवास भत्ता")),
    CalculatorSpec(3,"Increment Calculator July 2026","Salary","वार्षिक वेतनवाढ",f("basic" to "मूळ वेतन","rate" to "वाढ (%)")),
    CalculatorSpec(4,"8th Pay Salary Calculator","Salary","फिटमेंट गुणकानुसार अंदाजित वेतन",f("basic" to "७वा वेतन आयोग मूळ वेतन","fitment" to "फिटमेंट गुणक (२.१० किंवा २.६४)","rounding" to "मूळ वेतन राउंडिंग (१०० किंवा १)")),
    CalculatorSpec(5,"Retirement Date Calculator","Retirement","निवृत्ती दिनांक",f("date" to "जन्मदिनांक (DD/MM/YYYY)")),
    CalculatorSpec(6,"7th CPC LTA Calculator","Allowance","प्रवास भत्ता पात्रता",f("basic" to "मूळ वेतन","da" to "DA (%)","months" to "पात्र महिन्यांची संख्या","claim" to "दावा रक्कम")),
    CalculatorSpec(7,"7th CPC Salary Calculator","Salary","७व्या वेतन आयोगानुसार वेतन",f("basic" to "मूळ वेतन","da" to "DA (%)")),
    CalculatorSpec(8,"Retirement Benefit Calculator 2026","Retirement","निवृत्ती लाभांचा अंदाज",f("basic" to "मूळ वेतन","da" to "DA (%)","years" to "पात्र सेवा वर्षे","elDays" to "EL शिल्लक दिवस","commutationFactor" to "कम्युटेशन फॅक्टर")),
    CalculatorSpec(9,"7th Pay Arrear Calculator","Salary","वेतन फरक व थकबाकी",f("bp7j16" to "जानेवारी २०१६ ७वा मूळ वेतन","bp6j16" to "जानेवारी २०१६ ६वा मूळ वेतन","grpJ16" to "जानेवारी २०१६ ग्रेड पे","bp7j16b" to "जुलै २०१६ ७वा मूळ वेतन","bp6j16b" to "जुलै २०१६ ६वा मूळ वेतन","grpJ16b" to "जुलै २०१६ ग्रेड पे","bp7j17" to "जुलै २०१७ ७वा मूळ वेतन","bp6j17" to "जुलै २०१७ ६वा मूळ वेतन","grpJ17" to "जुलै २०१७ ग्रेड पे","bp7j18" to "जुलै २०१८ ७वा मूळ वेतन","bp6j18" to "जुलै २०१८ ६वा मूळ वेतन","grpJ18" to "जुलै २०१८ ग्रेड पे")),
    CalculatorSpec(10,"UPS Lumpsum Amount Calculator","Retirement","UPS एकरकमी रक्कम अंदाज",f("basic" to "मूळ वेतन","da" to "DA (%)","years" to "एकूण सेवा वर्षे")),
    CalculatorSpec(11,"BMC Teacher Salary Calculator","Salary","शिक्षक वेतन गणना",f("basic" to "मूळ वेतन","da" to "DA (%)")),
    CalculatorSpec(12,"TA and CEA Calculator","Allowance","TA आणि बाल शिक्षण भत्ता",f("basic" to "मूळ वेतन")),
    CalculatorSpec(13,"BMC Pensioners DA Calculator","Pension","निवृत्तीवेतनावरील DA",f("pension" to "मूळ निवृत्तीवेतन")),
    CalculatorSpec(14,"Comparison Old vs New Tax Calculator","Tax","जुन्या व नव्या करपद्धतीची तुलना",f("income" to "वार्षिक उत्पन्न","oldDed" to "जुन्या पद्धतीतील वजावट","newDed" to "नव्या पद्धतीतील वजावट")),
    CalculatorSpec(15,"DA Calculator with & without Commutation","Pension","कम्युटेशनसह व विना DA",f("pension" to "मूळ निवृत्तीवेतन","commuted" to "कम्युटेशन केले आहे का? (१ = होय, ० = नाही)")),
    CalculatorSpec(16,"HPL & EL Encashment Calculator","Retirement","रजा रोखीकरण अंदाज",f("basic" to "मूळ वेतन","da" to "DA (%)","elDays" to "EL दिवस","hplDays" to "HPL दिवस")),
    CalculatorSpec(17,"Age Calculator","Utility","वय वर्षे, महिने व दिवस",f("date" to "जन्मदिनांक (YYYY-MM-DD)","asOf" to "दिनांक (YYYY-MM-DD)")),
    CalculatorSpec(18,"UDT Deduction Calculator","Salary","UDT कपात",f("basic" to "मूळ वेतन","rate" to "कपात दर (%)")),
    CalculatorSpec(19,"4% Subsidy Calculator","Loan","४% अनुदान अंदाज",f("interestPaid" to "वर्षभरात भरलेले एकूण व्याज","rate" to "बँकेचा व्याजदर (%)")),
    CalculatorSpec(20,"BMC ANM Staff Nurse Salary","Salary","ANM / Staff Nurse वेतन",f("da" to "DA (%)")),
    CalculatorSpec(21,"Income Tax Calculator","Tax","उत्पन्नकराचा प्राथमिक अंदाज",f("income" to "वार्षिक उत्पन्न","deduction" to "वजावट")),
    CalculatorSpec(22,"New Tax Regime Calculator","Tax","नवीन करपद्धतीचा प्राथमिक अंदाज",f("income" to "वार्षिक उत्पन्न","deduction" to "वजावट"))
)

data class CalcResult(val title: String, val lines: List<Pair<String,String>>) {
    fun asText() = (listOf(title) + lines.map { "${it.first}: ${it.second}" }).joinToString("\n")
}

private fun Map<String,String>.n(key:String) = this[key]?.toDoubleOrNull() ?: 0.0
private fun money(v:Double) = "₹" + "%,.2f".format(v)
private fun pct(v:Double) = "%.2f%%".format(v)
private fun slabTax(income: Double, isNew: Boolean): Double {
    val limits = if (isNew) doubleArrayOf(400000.0,800000.0,1200000.0,1600000.0,2000000.0,2400000.0,Double.POSITIVE_INFINITY) else doubleArrayOf(250000.0,500000.0,1000000.0,Double.POSITIVE_INFINITY)
    val rates = if (isNew) doubleArrayOf(0.0,.05,.10,.15,.20,.25,.30) else doubleArrayOf(0.0,.05,.20,.30)
    var lower=0.0; var tax=0.0
    for (i in limits.indices) { tax += ((income.coerceAtMost(limits[i])-lower).coerceAtLeast(0.0))*rates[i]; lower=limits[i]; if (income<=limits[i]) break }
    val threshold=if(isNew) 1200000.0 else 500000.0
    val cap=if(isNew) 60000.0 else 12500.0
    val rebate=if(income<=threshold) tax.coerceAtMost(cap) else if(isNew && income<=1270000.0) (tax-(income-threshold)).coerceAtLeast(0.0) else 0.0
    return (tax-rebate).coerceAtLeast(0.0)*1.04
}


fun calculateLegacy(spec: CalculatorSpec, values: Map<String,String>): CalcResult {
    val b=values.n("basic"); val da=b*values.n("da")/100.0
    val result = when(spec.id) {
        1,4 -> {
            val fit=if(values.n("fitment")==0.0) 2.10 else values.n("fitment")
            val mode=if(values.n("rounding")==0.0) 100.0 else values.n("rounding")
            val periods=listOf(60.0 to 0.0,63.0 to 3.0,66.0 to 6.0,69.0 to 9.0,71.0 to 11.0,73.0 to 13.0)
            var current=b; var arrear=0.0
            periods.forEachIndexed { i,p ->
                if(i>0 && i%2==1) current=if(mode==100.0) kotlin.math.round(current*1.03/100.0)*100.0 else current*1.03
                val revised=current*fit
                val oldDa=current*p.first/100.0
                val newDa=revised*p.second/100.0
                arrear += (revised-current+newDa-oldDa)*6.0
            }
            val newBasic=b*fit
            listOf("अंदाजित नवीन मूळ वेतन" to money(newBasic),"मासिक मूळ वेतन वाढ" to money(newBasic-b),"३६ महिन्यांची अंदाजित थकबाकी" to money(arrear),"गृहीत फिटमेंट गुणक" to fit.toString())
        }
        2 -> { val ta=values.n("ta"); val da60=b*.60; val da63=b*.63; val hra=b*.30; val total60=b+da60+hra+ta; val total63=b+da63+hra+ta; val increase=total63-total60; listOf("६०% DA एकूण वेतन" to money(total60),"६३% DA एकूण वेतन" to money(total63),"मासिक वाढ" to money(increase),"४ महिन्यांची थकबाकी" to money(increase*4)) }
        7 -> { val daAmount=da; val hra=b*.30; val ta=if(b<24200) 1000.0 else 2700.0; val gross=b+daAmount+hra+ta; val deduction=(b+daAmount)*.10; listOf("मूळ वेतन" to money(b),"DA" to money(daAmount),"HRA (३०%)" to money(hra),"TA" to money(ta),"एकूण वेतन" to money(gross),"कपात (१०%)" to money(deduction),"हातात मिळणारे वेतन" to money(gross-deduction)) }
        11 -> { val teacherBasic=b; val daAmount=teacherBasic*values.n("da")/100; val hra=teacherBasic*.30; val ta=2700.0; val gross=teacherBasic+daAmount+hra+ta; val deduction=(teacherBasic+daAmount)*.10; listOf("मूळ वेतन" to money(teacherBasic),"DA" to money(daAmount),"HRA" to money(hra),"TA" to money(ta),"एकूण वेतन" to money(gross),"DC1/NPS कपात" to money(deduction),"हातात मिळणारे वेतन" to money(gross-deduction)) }
        20 -> { val basic=25500.0; val daAmount=kotlin.math.floor(basic*values.n("da")/100.0); val hra=kotlin.math.floor(basic*.30); val ta=2700.0; val gross=basic+daAmount+hra+ta; val deduction=kotlin.math.floor((basic+daAmount)*.10); listOf("मूळ वेतन" to money(basic),"DA" to money(daAmount),"HRA" to money(hra),"TA" to money(ta),"एकूण वेतन" to money(gross),"DC1/NPS कपात" to money(deduction),"हातात मिळणारे वेतन" to money(gross-deduction)) }
        3 -> { val inc=(b*values.n("rate")/100.0).roundToLong().toDouble(); listOf("वाढीची रक्कम" to money(inc),"वाढीनंतरचे मूळ वेतन" to money(b+inc)) }
        4 -> { val revised=b*values.n("fitment"); listOf("अंदाजित नवीन मूळ वेतन" to money(revised),"DA" to money(revised*values.n("da")/100),"मूळ + DA" to money(revised*(1+values.n("da")/100))) }
        5 -> {
            try {
                val raw=values["date"] ?: ""
                val dob=try { LocalDate.parse(raw) } catch(_:DateTimeParseException) { LocalDate.parse(raw,DateTimeFormatter.ofPattern("dd/MM/uuuu")) }
                val base=dob.plusYears(58)
                val retirement=if(dob.dayOfMonth==1) base.withDayOfMonth(1) else base.withDayOfMonth(1).plusMonths(1)
                listOf("निवृत्ती दिनांक (वय ५८)" to retirement.format(DateTimeFormatter.ofPattern("dd MMMM uuuu")))
            } catch(_:Exception) { listOf("सूचना" to "जन्मदिनांक DD/MM/YYYY स्वरूपात भरा") }
        }
        17 -> {
            try {
                val dob=LocalDate.parse(values["date"] ?: "")
                val end=LocalDate.parse(values["asOf"]?.takeIf { it.isNotBlank() } ?: LocalDate.now().toString())
                val p=Period.between(dob,end)
                listOf("वय" to "${p.years} वर्षे, ${p.months} महिने, ${p.days} दिवस")
            } catch(_:DateTimeParseException) { listOf("सूचना" to "दिनांक YYYY-MM-DD स्वरूपात भरा") }
        }
        6 -> { val eligible=(b+da)*values.n("months"); listOf("दावा रक्कम" to money(values.n("claim")),"सूचक पात्रता आधार" to money(eligible)) }
        8 -> { val gratuity=(b+da)*values.n("years")/2.0; val leave=(b+da)/30.0*values.n("elDays"); listOf("ग्रॅच्युइटीचा प्राथमिक अंदाज" to money(gratuity),"EL रोखीकरणाचा अंदाज" to money(leave),"एकूण अंदाज" to money(gratuity+leave)) }
        9 -> {
            val p7=listOf(values.n("bp7j16"),values.n("bp7j16b"),values.n("bp7j17"),values.n("bp7j18"))
            val p6=listOf(values.n("bp6j16")+values.n("grpJ16"),values.n("bp6j16b")+values.n("grpJ16b"),values.n("bp6j17")+values.n("grpJ17"),values.n("bp6j18")+values.n("grpJ18"))
            val total7=p7[0]*6+p7[1]*12+p7[2]*12+p7[3]*6
            val total6=p6[0]*6+p6[1]*12+p6[2]*12+p6[3]*6
            val da7=(p7[0]*0.0+p7[1]*.02*6+p7[2]*(.04+.05+.07)*6+p7[3]*.09*6)
            val da6=(p6[0]*1.25+p6[1]*(1.32+1.36)+p6[2]*(1.39+1.42)+p6[3]*1.48)*6
            val basicDiff=total7-total6; val daDiff=da7-da6; val total=basicDiff+daDiff
            listOf("एकूण ७वा वेतन मूळ" to money(total7),"एकूण ६वा वेतन + ग्रेड पे" to money(total6),"मूळ वेतन फरक" to money(basicDiff),"DA फरक" to money(daDiff),"एकूण थकबाकी" to money(total),"प्रत्येक ५ हप्त्यांचा अंदाज" to money(total/5.0))
        }
        10 -> { val emolument=b*(1+values.n("da")/100.0); val lump=emolument*.1*values.n("years")*2.0; listOf("एकूण परिलब्धी (Basic + DA)" to money(emolument),"UPS एकरकमी रक्कम" to money(lump)) }
        12 -> { val ta=if(b<24200) 1000.0 else 2700.0; val cea=13500.0; listOf("प्रवास भत्ता (TA)" to money(ta),"बाल शिक्षण भत्ता (CEA)" to money(cea),"एकूण" to money(ta+cea)) }
        13 -> { val pension=values.n("pension"); val da58=pension*.58; val da60=pension*.60; val increase=da60-da58; listOf("५८% DA सह निवृत्तीवेतन" to money(pension+da58),"६०% DA सह निवृत्तीवेतन" to money(pension+da60),"मासिक वाढ" to money(increase),"४ महिन्यांची थकबाकी" to money(increase*4)) }
        14 -> { val income=values.n("income"); val oldTax=slabTax((income-values.n("oldDed")).coerceAtLeast(0.0),false); val newTax=slabTax((income-values.n("newDed")).coerceAtLeast(0.0),true); listOf("जुनी करपद्धती (४% उपकरासह)" to money(oldTax),"नवी करपद्धती (४% उपकरासह)" to money(newTax),"कमी कर" to if(oldTax<=newTax) "जुनी पद्धत: "+money(oldTax) else "नवी पद्धत: "+money(newTax)) }
        21 -> { val taxable=(values.n("income")-values.n("deduction")).coerceAtLeast(0.0); listOf("करपात्र उत्पन्न" to money(taxable),"अंदाजित कर (जुनी पद्धत)" to money(slabTax(taxable,false))) }
        22 -> { val taxable=(values.n("income")-values.n("deduction")).coerceAtLeast(0.0); listOf("करपात्र उत्पन्न" to money(taxable),"अंदाजित कर (नवी पद्धत)" to money(slabTax(taxable,true))) }
        15 -> { val pension=values.n("pension"); val da53=pension*.53; val da55=pension*.55; val increase=da55-da53; val arrear=increase*4; val commuted=if(values.n("commuted")>=1) pension*.40 else 0.0; listOf("५३% DA" to money(da53),"५५% DA" to money(da55),"DA वाढ" to money(increase),"४ महिन्यांची थकबाकी" to money(arrear),"कम्युटेशन वजा (४०%)" to money(commuted),"एकूण पेन्शन अंदाज" to money(pension+da55+arrear-commuted)) }
        16 -> { val perDay=(b+da)/30; val el=perDay*values.n("elDays"); val hpl=perDay*values.n("hplDays")/2; listOf("EL रोखीकरण (अंदाज)" to money(el),"HPL रोखीकरण (अर्धा दर गृहीत)" to money(hpl),"एकूण" to money(el+hpl)) }
        18 -> listOf("UDT कपात" to money(b*values.n("rate")/100),"कपातीनंतर रक्कम" to money(b*(1-values.n("rate")/100)))
        19 -> { val eligibleInterest=(values.n("interestPaid")/3000000.0)*1000000.0; val rate=values.n("rate"); val subsidy=if(rate>0) eligibleInterest*4.0/rate else 0.0; listOf("पात्र कर्जावरील व्याज" to money(eligibleInterest),"४% अनुदान रक्कम" to money(subsidy)) }
        else -> listOf("स्थिती" to "गणना उपलब्ध नाही")
    }
    return CalcResult(spec.name,result)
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
