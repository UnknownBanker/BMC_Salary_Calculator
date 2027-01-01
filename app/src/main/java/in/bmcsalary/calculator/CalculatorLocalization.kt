package `in`.bmcsalary.calculator

private val marathiNames = mapOf(
1 to "८वा वेतन व थकबाकी कॅल्क्युलेटर",
2 to "जुलै २०२६ वेतनवाढ कॅल्क्युलेटर",
3 to "८वा वेतन कॅल्क्युलेटर",
4 to "निवृत्ती दिनांक कॅल्क्युलेटर",
5 to "७वा वेतन आयोग एलटीए कॅल्क्युलेटर",
6 to "७वा वेतन आयोग वेतन कॅल्क्युलेटर",
7 to "निवृत्ती लाभ कॅल्क्युलेटर २०२६",
8 to "यूपीएस एकरकमी रक्कम कॅल्क्युलेटर",
9 to "टीए आणि सीईए कॅल्क्युलेटर",
10 to "बीएमसी निवृत्तीवेतन डीए कॅल्क्युलेटर",
11 to "जुनी विरुद्ध नवी करपद्धती तुलना",
12 to "कम्युटेशनसह व विना डीए कॅल्क्युलेटर",
13 to "एचपीएल व ईएल रोखीकरण कॅल्क्युलेटर",
14 to "वय कॅल्क्युलेटर",
15 to "यूडीटी कपात कॅल्क्युलेटर",
16 to "४% अनुदान कॅल्क्युलेटर",
17 to "आयकर कॅल्क्युलेटर",
18 to "नवी करपद्धती कॅल्क्युलेटर",
19 to "एसआयपी कॅल्क्युलेटर",
20 to "एकरकमी गुंतवणूक कॅल्क्युलेटर",
21 to "स्टेप-अप एसआयपी कॅल्क्युलेटर",
22 to "निवृत्ती नियोजन कॅल्क्युलेटर",
23 to "ध्येयासाठी एसआयपी कॅल्क्युलेटर"
)

private val englishText = mapOf(
"मासिक गुंतवणूक" to "Monthly investment",
"अपेक्षित वार्षिक परतावा (%)" to "Expected annual return (%)",
"गुंतवणुकीचा कालावधी (वर्षे)" to "Investment period (years)",
"सुरुवातीची गुंतवणूक" to "Initial investment",
"सुरुवातीची मासिक एसआयपी" to "Initial monthly SIP",
"वार्षिक वाढ (%)" to "Annual increase (%)",
"सध्याचा मासिक घरखर्च" to "Current monthly household expenses",
"सध्याची निवृत्ती बचत" to "Current retirement savings",
"निवृत्तीपूर्व अपेक्षित परतावा (%)" to "Expected pre-retirement return (%)",
"निवृत्तीनंतर अपेक्षित परतावा (%)" to "Expected post-retirement return (%)",
"महागाई दर (%)" to "Inflation rate (%)",
"अपेक्षित आयुर्मान (वर्षे)" to "Life expectancy (years)",
"अपेक्षित लक्ष्य रक्कम" to "Target amount",
"कालावधी (वर्षे)" to "Investment period (years)",
"नवीन वेतन आणि थकबाकीचा अंदाज" to "New pay and arrears estimate",
"६३% महागाई भत्त्यासह वेतन" to "Salary with 63% dearness allowance",
"वार्षिक वेतनवाढ" to "Annual increment",
"फिटमेंट गुणकानुसार अंदाजित वेतन" to "Estimated salary using fitment factor",
"निवृत्ती दिनांक" to "Retirement date",
"मूळ वेतनानुसार बीएमसी एलटीए रक्कम" to "BMC LTA amount based on basic pay",
"७व्या वेतन आयोगानुसार वेतन" to "Salary under 7th Pay Commission",
"निवृत्ती लाभांचा अंदाज" to "Estimated retirement benefits",
"वेतन फरक व थकबाकी" to "Pay difference and arrears",
"UPS एकरकमी रक्कम अंदाज" to "UPS lump-sum estimate",
"शिक्षक वेतन गणना" to "Teacher salary calculation",
"TA आणि बाल शिक्षण भत्ता" to "Travel and Children Education Allowance",
"निवृत्तीवेतनावरील DA" to "Dearness allowance on pension",
"जुन्या व नव्या करपद्धतीची तुलना" to "Compare old and new tax regimes",
"कम्युटेशनसह व विना DA" to "DA with and without commutation",
"रजा रोखीकरण अंदाज" to "Leave encashment estimate",
"वय वर्षे, महिने व दिवस" to "Age in years, months and days",
"UDT कपात" to "UDT deduction",
"४% अनुदान अंदाज" to "4% subsidy estimate",
"ANM / Staff Nurse वेतन" to "ANM / Staff Nurse salary",
"उत्पन्नकराचा प्राथमिक अंदाज" to "Indicative income tax estimate",
"नवीन करपद्धतीचा प्राथमिक अंदाज" to "Indicative new tax regime estimate",
"मासिक गुंतवणुकीचा अंदाज; हप्ता पहिल्या आठवड्यात" to "Monthly investment estimate; instalment in the first week",
"एकरकमी गुंतवणुकीचे भविष्यातील मूल्य" to "Future value of a lump-sum investment",
"दरवर्षी वाढणाऱ्या एसआयपीचा अंदाज" to "Estimate for an SIP that increases every year",
"वय ५८ नुसार निवृत्ती निधीचे नियोजन" to "Retirement corpus planning at age 58",
"आर्थिक लक्ष्य गाठण्यासाठी आवश्यक मासिक एसआयपी" to "Monthly SIP required to reach a financial goal",
"मूळ वेतन" to "Basic pay", "सध्याचे मूळ वेतन" to "Current basic pay", "शेवटचे मूळ वेतन" to "Last drawn basic pay",
"पे-लेव्हल (M-1 ते M-33)" to "Pay level (M-1 to M-33)",
"फिटमेंट गुणक (१.८३, २.२८, २.५७, २.८६ किंवा ३.८३३)" to "Fitment factor (1.83, 2.28, 2.57, 2.86 or 3.833)",
"मूळ वेतन राउंडिंग (१०० किंवा १)" to "Basic pay rounding (100 or 1)",
"प्रवास भत्ता" to "Travel allowance", "धुलाई भत्ता" to "Washing allowance", "DA (%)" to "DA (%)",
"७वा वेतन आयोग मूळ वेतन" to "7th CPC basic pay",
"जन्मदिनांक (DD/MM/YYYY)" to "Date of birth (DD/MM/YYYY)",
"ज्या दिनांकापर्यंत वय काढायचे (DD/MM/YYYY, ऐच्छिक)" to "Calculate age as of (DD/MM/YYYY, optional)",
"DA (%)" to "DA (%)", "पात्र सेवा वर्षे" to "Qualifying service (years)",
"EL शिल्लक दिवस" to "EL balance (days)", "कम्युटेशन फॅक्टर" to "Commutation factor",
"मागील १० महिन्यांचे सरासरी पात्र वेतन (ऐच्छिक)" to "Average pensionable pay over the last 10 months (optional)",
"निवासी करदाता? (१ = होय, ० = नाही; रिक्त = होय)" to "Resident taxpayer? (1 = Yes, 0 = No; blank = Yes)",
"एकूण सेवा वर्षे" to "Total service (years)", "मूळ निवृत्तीवेतन" to "Basic pension",
"वार्षिक उत्पन्न" to "Annual income", "जुन्या पद्धतीतील वजावट" to "Old-regime deductions",
"नव्या पद्धतीतील वजावट" to "New-regime deductions",
"कम्युटेशन केले आहे का? (१ = होय, ० = नाही)" to "Commuted? (1 = Yes, 0 = No)",
"EL दिवस" to "EL days", "HPL दिवस" to "HPL days",
"जन्मदिनांक (YYYY-MM-DD)" to "Date of birth (YYYY-MM-DD)",
"दिनांक (YYYY-MM-DD)" to "As-of date (YYYY-MM-DD)",
"कपात दर (%)" to "Deduction rate (%)",
"वर्षभरात भरलेले एकूण व्याज" to "Total interest paid in the year",
"बँकेचा व्याजदर (%)" to "Bank interest rate (%)",
"वजावट" to "Deduction",
"जानेवारी २०१६ ७वा मूळ वेतन" to "January 2016 7th CPC basic pay",
"जानेवारी २०१६ ६वा मूळ वेतन" to "January 2016 6th CPC basic pay",
"जानेवारी २०१६ ग्रेड पे" to "January 2016 grade pay",
"जुलै २०१६ ७वा मूळ वेतन" to "July 2016 7th CPC basic pay",
"जुलै २०१६ ६वा मूळ वेतन" to "July 2016 6th CPC basic pay",
"जुलै २०१६ ग्रेड पे" to "July 2016 grade pay",
"जुलै २०१७ ७वा मूळ वेतन" to "July 2017 7th CPC basic pay",
"जुलै २०१७ ६वा मूळ वेतन" to "July 2017 6th CPC basic pay",
"जुलै २०१७ ग्रेड पे" to "July 2017 grade pay",
"जुलै २०१८ ७वा मूळ वेतन" to "July 2018 7th CPC basic pay",
"जुलै २०१८ ६वा मूळ वेतन" to "July 2018 6th CPC basic pay",
"जुलै २०१८ ग्रेड पे" to "July 2018 grade pay"
)

private val marathiDescriptions = mapOf(
"Salary" to "वेतन", "Retirement" to "निवृत्ती", "Allowance" to "भत्ते",
"Pension" to "निवृत्तीवेतन", "Tax" to "कर", "Utility" to "उपयुक्तता", "Loan" to "कर्ज", "Investment" to "गुंतवणूक"
)

internal fun localizedCalculatorSpec(spec: CalculatorSpec, language: String): CalculatorSpec {
    if (language == "mr") return spec.copy(name = marathiNames[spec.id] ?: spec.name, category = marathiDescriptions[spec.category] ?: spec.category)
    return spec.copy(
        description = englishText[spec.description] ?: spec.description,
        category = spec.category,
        fields = spec.fields.map { field -> field.copy(label = englishText[field.label] ?: field.label) }
    )
}

private val marathiResultLabels = mapOf(
"SIP Calculator" to "एसआयपी कॅल्क्युलेटर",
"Lump Sum Investment Calculator" to "एकरकमी गुंतवणूक कॅल्क्युलेटर",
"Step-up SIP Calculator" to "स्टेप-अप एसआयपी कॅल्क्युलेटर",
"Retirement Planning Calculator" to "निवृत्ती नियोजन कॅल्क्युलेटर",
"Goal-based SIP Calculator" to "ध्येयासाठी एसआयपी कॅल्क्युलेटर",
    "New basic pay" to "नवीन मूळ वेतन",
    "Increment amount" to "वाढीची रक्कम",
    "Gross salary" to "एकूण वेतन",
    "Dearness allowance" to "महागाई भत्ता",
    "Total salary" to "एकूण वेतन",
    "Retirement date" to "निवृत्ती दिनांक",
    "Pension" to "निवृत्तीवेतन",
    "Commuted pension" to "कम्युटेड निवृत्तीवेतन",
    "Gratuity" to "उपदान",
    "Leave encashment" to "रजा रोखीकरण",
    "Taxable income" to "करपात्र उत्पन्न",
    "Income tax" to "आयकर",
    "Tax amount" to "कराची रक्कम",
    "Tax under old regime" to "जुन्या करपद्धतीनुसार कर",
    "Tax under new regime" to "नव्या करपद्धतीनुसार कर",
    "Total interest" to "एकूण व्याज",
    "Subsidy amount" to "अनुदान रक्कम"
)

private val englishResultLabels = mapOf(
"एकूण गुंतवणूक" to "Total investment",
"अंदाजित परतावा" to "Estimated returns",
"अंतिम अंदाजित रक्कम" to "Estimated future value",
"सुरुवातीची गुंतवणूक" to "Initial investment",
"सुरुवातीची मासिक एसआयपी" to "Initial monthly SIP",
"आवश्यक मासिक एसआयपी" to "Required monthly SIP",
"वार्षिक वाढ" to "Annual step-up",
"लक्ष्य रक्कम" to "Target amount",
"सध्याचा मासिक घरखर्च" to "Current monthly household expenses",
"सध्याची निवृत्ती बचत" to "Current retirement savings",
"निवृत्तीपूर्व अपेक्षित परतावा (%)" to "Expected pre-retirement return (%)",
"निवृत्तीनंतर अपेक्षित परतावा (%)" to "Expected post-retirement return (%)",
"महागाई दर (%)" to "Inflation rate (%)",
"अपेक्षित आयुर्मान (वर्षे)" to "Life expectancy (years)",
"निवृत्तीपर्यंतचे महिने" to "Months until retirement",
"निवृत्तीच्या वेळी अपेक्षित मासिक खर्च" to "Expected monthly expenses at retirement",
"आवश्यक निवृत्ती निधी" to "Required retirement corpus",
"सध्याच्या बचतीचे निवृत्तीवेळचे मूल्य" to "Future value of current savings",
"निधीतील तूट" to "Retirement corpus shortfall",
"अतिरिक्त निधी" to "Retirement corpus surplus",
"हप्ता भरण्याचे गृहीतक" to "Instalment timing assumption",
"वर्ष " to "Year ",
"गुंतवणुकीचा कालावधी (वर्षे)" to "Investment period (years)",
"अपेक्षित वार्षिक परतावा (%)" to "Expected annual return (%)",
"सुरुवातीची मासिक एसआयपी" to "Initial monthly SIP",
"जन्मदिनांक" to "Date of birth",
"गुंतवणुकीचा कालावधी (वर्षे)" to "Investment period (years)",
    "जन्मदिनांक" to "Date of birth", "गणना दिनांक" to "Calculation date", "वय" to "Age",
    "सूचना" to "Notice", "६०% DA एकूण वेतन" to "Gross salary at 60% DA",
    "६३% DA एकूण वेतन" to "Gross salary at 63% DA", "मासिक वाढ" to "Monthly increase",
    "४ महिन्यांची थकबाकी" to "Four-month arrears", "TA" to "Travel allowance", "प्रवास भत्ता (TA)" to "Travel allowance (TA)", "बाल शिक्षण भत्ता (CEA)" to "Children Education Allowance (CEA)", "TA वार्षिक अंदाज (१२ महिने)" to "Estimated annual TA (12 months)", "CEA वार्षिक रक्कम" to "Annual CEA amount", "एकूण वार्षिक अंदाज" to "Estimated annual total", "धुलाई भत्ता (WA)" to "Washing allowance (WA)", "मासिक वाढ (६०% ते ६३% DA)" to "Monthly increase (60% to 63% DA)", "६३% DA सह एकूण वेतन" to "Gross salary with 63% DA", "मूळ वेतन" to "Basic pay",
    "HRA (३०%)" to "HRA (30%)",
    "HRA (24%)" to "HRA (24%)", "HRA (27%)" to "HRA (27%)", "HRA (30%)" to "HRA (30%)", "एकूण वेतन" to "Gross salary",
    "कपात (१०%)" to "Deduction (10%)", "DC1/NPS कपात (१०%)" to "DC1/NPS deduction (10%)", "DC1/NPS कपात" to "DC1/NPS deduction",
    "हातात मिळणारे वेतन" to "Net salary", "DA" to "Dearness allowance",
    "TA" to "Travel allowance", "पेन्शनपात्र वेतन (मूळ वेतनाचे ५०%)" to "Pensionable pay (50% of basic)",
    "पूर्ण मासिक पेन्शन + DA" to "Full monthly pension + DA",
    "कम्युटेशननंतरचे मासिक पेन्शन + DA" to "Monthly pension + DA after commutation",
    "कम्युटेशन रक्कम (४०% × १२ × फॅक्टर)" to "Commutation amount (40% × 12 × factor)",
    "DCRG ग्रॅच्युइटीचा अंदाज" to "Estimated DCRG gratuity",
    "Payment of Gratuity Act पर्याय" to "Payment of Gratuity Act alternative",
    "EL रोखीकरण" to "EL encashment", "टीप" to "Note",
    "एकूण ७वा वेतन मूळ" to "Total 7th CPC basic pay",
    "एकूण ६वा वेतन + ग्रेड पे" to "Total 6th CPC pay + grade pay",
    "मूळ वेतन फरक" to "Basic pay difference", "DA फरक (गृहीत दरांनुसार)" to "DA difference (assumed rates)",
    "एकूण अंदाजित थकबाकी" to "Estimated total arrears",
    "प्रत्येक ५ हप्त्यांचा अंदाज" to "Estimated amount per instalment (5 instalments)",
    "करपात्र उत्पन्न" to "Taxable income", "अंदाजित कर (४% उपकरासह)" to "Estimated tax (including 4% cess)",
    "अंदाजित कर (रिबेट व ४% उपकरासह)" to "Estimated tax (including rebate and 4% cess)",
    "नवीन मूळ वेतन" to "New basic pay", "वाढीची रक्कम" to "Increment amount",
    "महागाई भत्ता" to "Dearness allowance", "निवृत्ती दिनांक" to "Retirement date",
    "निवृत्तीवेतन" to "Pension", "कम्युटेड निवृत्तीवेतन" to "Commuted pension",
    "उपदान" to "Gratuity", "रजा रोखीकरण" to "Leave encashment",
    "आयकर" to "Income tax", "कराची रक्कम" to "Tax amount",
    "जुन्या करपद्धतीनुसार कर" to "Tax under old regime",
    "नव्या करपद्धतीनुसार कर" to "Tax under new regime",
    "एकूण व्याज" to "Total interest", "अनुदान रक्कम" to "Subsidy amount",
    "DA (६३%)" to "DA (63%)",
    "पेन्शनपात्र वेतन (अंतिम वेतन / १० महिन्यांची सरासरी यांपैकी लाभदायक ५०%)" to "Pensionable pay (50% of the more beneficial last pay or 10-month average)",
    "DCRG साठी ग्राह्य पूर्ण सहामाही सेवा" to "Eligible completed half-year periods for DCRG",
    "पूर्ण सहामाही सेवा कालखंड" to "Completed half-year service periods",
    "मूळ वेतन राउंडिंग" to "Basic pay rounding",
    "DA दर" to "DA rate",
    "एकूण परिलब्धी (Basic + DA)" to "Total emoluments (Basic + DA)",
    "जुनी पद्धत - करपात्र उत्पन्न" to "Old regime - taxable income",
    "जुनी पद्धत - कर (४% उपकरासह)" to "Old regime - tax (including 4% cess)",
    "नवी पद्धत - करपात्र उत्पन्न" to "New regime - taxable income",
    "नवी पद्धत - कर (४% उपकरासह)" to "New regime - tax (including 4% cess)",
    "कमी कर असलेली पद्धत" to "Lower-tax regime",
    "LTA रक्कम" to "LTA amount",
    "UPS एकरकमी रक्कम" to "UPS lump-sum amount",
    "४% अनुदान रक्कम" to "4% subsidy amount",
    "पात्र कर्जावरील व्याज (अनुपाती आधार)" to "Eligible loan interest (proportional basis)",
    "UDT कपात" to "UDT deduction",
    "कपातीनंतरची रक्कम" to "Amount after deduction",
    "निवृत्ती दिनांक (वय ५८)" to "Retirement date (age 58)",
    "PG Act साठी वापरलेले पात्र वेतन" to "Eligible wages used for PG Act gratuity",
    "PG Act साठी पात्र मासिक वेतन (ऐच्छिक)" to "Eligible monthly wages for PG Act (optional)",
    "Payment of Gratuity Act ग्रॅच्युइटी (कमाल ₹२० लाख)" to "Payment of Gratuity Act gratuity (maximum ₹2 million)",
    "नियमांनुसार अधिक देय ग्रॅच्युइटी" to "Higher gratuity payable under applicable BMC rules", "६३% DA सह मासिक निवृत्तीवेतन" to "Monthly pension with 63% DA",
    "कम्युटेशनपूर्व मासिक पेन्शन + DA" to "Monthly pension + DA before commutation",
    "कम्युटेशन कपात (४०% मॉडेल)" to "Commutation deduction (40% model)",
    "कम्युटेशननंतर मासिक पेन्शन + DA" to "Monthly pension + DA after commutation",
    "५८% DA सह निवृत्तीवेतन" to "Pension with 58% DA",
    "६०% DA सह निवृत्तीवेतन" to "Pension with 60% DA",
    "DA वाढ" to "DA increase", "कम्युटेशन वजा (४०% मॉडेल)" to "Commutation deduction (40% model)",
    "एकूण पेन्शन अंदाज" to "Estimated total pension",
    "अंदाजित नवीन मूळ वेतन" to "Estimated revised basic pay",
    "मासिक मूळ वेतन फरक" to "Monthly basic pay difference",
    "३६ महिन्यांची नमुना थकबाकी" to "Illustrative 36-month arrears",
    "गृहीत फिटमेंट गुणक" to "Assumed fitment factor",
    "८व्या वेतनानुसार नवीन मूळ वेतन" to "New basic under 8th Pay",
    "मासिक मूळ वेतन वाढ" to "Monthly basic pay increase",
    "जानेवारी २०२६ मासिक एकूण फरक" to "January 2026 monthly total difference",
    "जानेवारी २०२६ सहा महिन्यांचा फरक" to "January 2026 six-month difference",
    "३६ महिन्यांची एकूण अंदाजित थकबाकी" to "Estimated total 36-month arrears",
    "फिटमेंट गुणक" to "Fitment factor",
    "फिटमेंट संदर्भ" to "Fitment scenario",
    "मूळ वेतन वाढ राउंडिंग" to "Basic increment rounding",
    "गृहीतके" to "Assumptions",
    "सध्याचे मूळ वेतन" to "Current basic pay", "फिटमेंट गुणक" to "Fitment factor",
    "गणनेतील नवीन मूळ वेतन" to "Revised basic pay used in calculation",
    "मूळ वेतनातील फरक" to "Basic pay difference",
    "पात्र कर्जावरील व्याज (अनुपाती आधार)" to "Interest on eligible loan (pro-rata)",
    "४% अनुदान रक्कम" to "4% subsidy amount",
    "EL वेतन घटक" to "EL pay component", "EL DA घटक" to "EL DA component",
    "एकूण EL रोखीकरण" to "Total EL encashment",
    "HPL वेतन घटक" to "HPL pay component", "HPL DA घटक" to "HPL DA component",
    "एकूण HPL रोखीकरण" to "Total HPL encashment", "एकूण रोखीकरण" to "Total encashment",
    "वाढीचा दर" to "Increment rate", "वाढीनंतरचे मूळ वेतन" to "Basic pay after increment",
    "DA दर" to "DA rate", "मूळ वेतन — नवीन" to "Basic pay — New", "मूळ वेतन — वाढ" to "Basic pay — Increase",
    "DA — नवीन" to "DA — New", "DA — वाढ" to "DA — Increase", "HRA (३०%) — नवीन" to "HRA (30%) — New",
    "HRA (३०%) — वाढ" to "HRA (30%) — Increase", "TA — नवीन" to "TA — New", "TA — वाढ" to "TA — Increase",
    "सध्याचे एकूण वेतन" to "Current gross salary", "नवीन एकूण वेतन" to "New gross salary", "एकूण वेतनवाढ" to "Total salary increase",
    "जुनी पद्धत - करपात्र उत्पन्न" to "Old regime - taxable income",
    "जुनी पद्धत - कर (४% उपकरासह)" to "Old regime - tax (including 4% cess)",
    "नवी पद्धत - करपात्र उत्पन्न" to "New regime - taxable income",
    "नवी पद्धत - कर (४% उपकरासह)" to "New regime - tax (including 4% cess)",
    "कमी कर असलेली पद्धत" to "Regime with lower tax",
    "निवृत्ती दिनांक (वय ५८)" to "Retirement date (age 58)",
    "LTA रक्कम" to "LTA amount",
    "प्रवास भत्ता (TA)" to "Travel allowance (TA)",
    "बाल शिक्षण भत्ता (CEA)" to "Children Education Allowance (CEA)",
    "एकूण" to "Total", "वापरलेला कपात दर" to "Applied deduction rate",
    "UDT कपात" to "UDT deduction", "कपातीनंतरची रक्कम" to "Amount after deduction",
    "एकूण परिलब्धी (Basic + DA)" to "Total emoluments (Basic + DA)",
    "UPS एकरकमी रक्कम" to "UPS lump-sum amount",
    "अंदाजित नवीन मूळ वेतन" to "Estimated revised basic pay",
    "मूळ वेतन फरक" to "Basic pay difference",
    "गृहीत फिटमेंट गुणक" to "Assumed fitment factor",
    "वाढीनंतरचे मूळ वेतन" to "Basic pay after increment",
    "कम्युटेशन वजा (४०% मॉडेल)" to "Commutation deduction (40% model)",
    "एकूण पेन्शन अंदाज" to "Estimated pension",
    "५३% DA" to "53% DA", "५५% DA" to "55% DA",
    "४ महिन्यांची थकबाकी" to "Four-month arrears",
    "एकूण ७वा वेतन मूळ" to "Total 7th CPC basic pay",
    "एकूण ६वा वेतन + ग्रेड पे" to "Total 6th CPC pay + grade pay",
    "मूळ वेतन फरक" to "Basic pay difference",
    "DA फरक (गृहीत दरांनुसार)" to "DA difference (assumed rates)",
    "वाढीची रक्कम" to "Increment amount",
    "वाढीचा दर" to "Increment rate",
    "वाढीनंतरचे मूळ वेतन" to "Basic pay after increment",
    "पेन्शनपात्र वेतन (मूळ वेतनाचे ५०%)" to "Pensionable pay (50% of basic)",
    "पूर्ण मासिक पेन्शन + DA" to "Full monthly pension + DA",
    "कम्युटेशननंतरचे मासिक पेन्शन + DA" to "Monthly pension + DA after commutation",
    "कम्युटेशन रक्कम (४०% × १२ × फॅक्टर)" to "Commutation amount (40% × 12 × factor)",
    "DCRG ग्रॅच्युइटीचा अंदाज" to "Estimated DCRG gratuity",
    "Payment of Gratuity Act पर्याय" to "Payment of Gratuity Act alternative",
    "EL रोखीकरण" to "EL encashment",
    "पात्र कर्जावरील व्याज (अनुपाती आधार)" to "Interest on eligible loan (pro-rata)",
    "४% अनुदान रक्कम" to "4% subsidy amount",
    "एकूण EL रोखीकरण" to "Total EL encashment",
    "एकूण HPL रोखीकरण" to "Total HPL encashment",
    "एकूण रोखीकरण" to "Total encashment",
    "जुनी पद्धत - करपात्र उत्पन्न" to "Old regime - taxable income",
    "जुनी पद्धत - कर (४% उपकरासह)" to "Old regime - tax (including 4% cess)",
    "नवी पद्धत - करपात्र उत्पन्न" to "New regime - taxable income",
    "नवी पद्धत - कर (४% उपकरासह)" to "New regime - tax (including 4% cess)",
    "कमी कर असलेली पद्धत" to "Regime with lower tax",
    "निवृत्ती दिनांक (वय ५८)" to "Retirement date (age 58)",
    "मूळ निवृत्तीवेतन" to "Basic pension",
    "कम्युटेशन केले आहे का? (१ = होय, ० = नाही)" to "Commuted? (1 = Yes, 0 = No)",
    "वापरलेला कपात दर" to "Applied deduction rate",
    "कपातीनंतरची रक्कम" to "Amount after deduction",
    "एकूण परिलब्धी (Basic + DA)" to "Total emoluments (Basic + DA)",
    "UPS एकरकमी रक्कम" to "UPS lump-sum amount"
)

private val englishResultValues = mapOf(
"प्रत्येक महिन्याच्या पहिल्या आठवड्यात (५ तारीख)" to "First week of each month (5th)",
"निवृत्ती दिनांक उलटला; गुंतवणुकीसाठी कालावधी उपलब्ध नाही." to "Retirement date has passed; no investment period remains.",
    "वेतन आणि TA ऋण असू शकत नाही." to "Salary and travel allowance cannot be negative.",
    "मूळ वेतन किंवा DA दर तपासा." to "Check the basic pay or DA rate.",
    "इनपुट तपासा." to "Check the input values.",
    "वेतन आणि ग्रेड पे ऋण असू शकत नाही." to "Pay and grade pay cannot be negative.",
    "उत्पन्न आणि वजावट ऋण असू शकत नाही." to "Income and deductions cannot be negative.",
    "दोन्ही दिनांक YYYY-MM-DD स्वरूपात भरा." to "Enter both dates in YYYY-MM-DD format.",
    "गणना दिनांक जन्मदिनांकापूर्वी असू शकत नाही." to "The calculation date cannot be before the date of birth.",
    "जन्मदिनांक DD/MM/YYYY स्वरूपात भरा." to "Enter the date of birth in DD/MM/YYYY format.",
    "जन्मदिनांक भविष्यातील असू शकत नाही." to "Date of birth cannot be in the future.",
    "पे-लेव्हल पूर्ण संख्या असावा." to "Pay level must be a whole number.",
    "मूळ वेतन किंवा पे-लेव्हल तपासा." to "Check the basic pay or pay level.",
    "उत्पन्न, वजावट किंवा निवासी स्थिती तपासा." to "Check income, deductions or residential status.",
    "८७अ रिबेट फक्त निवासी व्यक्तीस लागू. वयाधारित सवलती, विशेष दराचे उत्पन्न व अधिभार समाविष्ट नाहीत." to "Section 87A rebate applies only to resident individuals. Age-based concessions, special-rate income and surcharge are excluded.",
    "८७अ रिबेट फक्त निवासी व्यक्तीस लागू. पात्र वजावटच इनपुटमध्ये द्या; अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही." to "Section 87A rebate applies only to resident individuals. Enter only eligible deductions; surcharge and special-rate income are excluded.",
    "HRA दर DA नुसार आहे; महापालिका निवासस्थानधारकांसाठी स्वतंत्र नियम लागू होऊ शकतात. TA साठी प्रवास सुविधा, अंतर, अनुपस्थिती व विशेष दिव्यांग दरांची पात्रता तपासलेली नाही." to "HRA follows the DA threshold; separate rules may apply to employees in municipal quarters. TA exclusions for transport facilities, distance, absence and special disability rates are not evaluated.",
    "TA साठी प्रवास सुविधा, कार्यालयापासूनचे अंतर, पूर्ण महिन्याची अनुपस्थिती आणि विशेष दिव्यांग दरांची पात्रता तपासलेली नाही. CEA पात्रता व मुलांची संख्या स्वतंत्रपणे तपासा." to "TA eligibility exclusions for transport facilities, workplace distance, full-month absence and special disability rates are not evaluated. Verify CEA eligibility and number of children separately.",
    "DCRG व Payment of Gratuity Act यांपैकी अधिक रक्कम दाखवली आहे. PG Act पात्रता सर्व कर्मचारी गटांना लागू असेलच असे नाही; संबंधित सेवा नियम तपासा. DCRG: किमान ५ वर्षे, कमाल ६६ सहामाही व ₹१४ लाख. PG Act: सहा महिन्यांपेक्षा जास्त अपूर्ण सेवा पुढील वर्ष म्हणून आणि कमाल ₹२० लाख." to "The higher of DCRG and Payment of Gratuity Act gratuity is shown. PG Act eligibility may not apply to every employee group; verify the applicable service rules. DCRG: minimum 5 years, maximum 66 half-years and ₹1.4 million. PG Act: a service fraction exceeding six months counts as a full year, with a ₹2 million ceiling.",
    "कालखंड आणि DA दरांच्या गृहीतकांवर आधारित; सेवा नोंदी व अधिकृत आदेशांशी पडताळणी आवश्यक." to "Based on assumed periods and DA rates; verify against service records and official orders.",
    "DCRG आणि PG Act ग्रॅच्युइटी हे पर्यायी नियमाधारित पर्याय आहेत; दोन्ही एकत्रित देय समजू नयेत. पात्र सेवा व कम्युटेशन फॅक्टर सेवा नोंदींनुसार तपासा." to "DCRG and Payment of Gratuity Act gratuity are alternative rule-based methods; do not treat both as payable together. Verify qualifying service and commutation factor against service records.",
    "८व्या वेतन आयोगाचे अधिकृत वेतन मॅट्रिक्स उपलब्ध नसल्याने हा केवळ परिस्थिती-आधारित अंदाज आहे." to "The official 8th Pay Commission pay matrix is not available; this is an illustrative estimate only.",
    "DA आणि लागू दिनांक गृहीतकांवर आधारित नमुना; अधिकृत ८वा वेतन आयोग आदेश नाही." to "Illustrative estimate based on assumed DA and effective dates; not an official 8th Pay Commission order.",
    "DA दर आणि कम्युटेशनची पात्रता संबंधित आदेशांनुसार तपासा." to "Verify DA rates and commutation eligibility against the applicable orders.",
    "HPL साठी मार्गदर्शिकेतील balance commuted HPL दिवस वापरा; पात्र दिवस व लागू मर्यादा पडताळा." to "For HPL, use the balance commuted HPL days specified in the applicable guidance; verify eligible days and limits.",
    "UDT चा अधिकृत लागू दर खात्रीशीर आदेशातून निश्चित करूनच वापरा." to "Use the UDT rate only after confirming it from an authoritative applicable order.",
    "सामान्य वैयक्तिक करदाता गृहीत; वयाधारित सवलती, विशेष दराचे उत्पन्न व अधिभार समाविष्ट नाहीत." to "Assumes a standard individual taxpayer; age-based concessions, special-rate income and surcharge are not included.",
    "सामान्य वैयक्तिक करदाता गृहीत; वयाधारित सवलती, अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही." to "Assumes a standard individual taxpayer; age-based concessions, surcharge and special-rate income are not included.",
    "Tax Year 2026-27 चे सामान्य slab; पात्र मानक वजावट इनपुटमध्ये द्या. अधिभार व विशेष दराचे उत्पन्न समाविष्ट नाही." to "General slabs for Tax Year 2026-27; enter any eligible standard deduction as an input. Surcharge and special-rate income are not included.",
    "४% उपकरासह" to "including 4% cess",
    "जुनी करपद्धती" to "Old tax regime", "नवी करपद्धती" to "New tax regime",
    "DA दर तपासा." to "Check the DA rate.",
    "मूळ वेतन किंवा वाढीचा दर तपासा." to "Check the basic pay or increment rate.",
    "मूळ वेतन ऋण असू शकत नाही." to "Basic pay cannot be negative.",
    "मूळ वेतन किंवा कपात दर तपासा." to "Check the basic pay or deduction rate.",
    "मूळ वेतन, DA किंवा सेवा वर्षे तपासा." to "Check the basic pay, DA or years of service.",
    "निवृत्तीवेतन किंवा कम्युटेशन पर्याय तपासा." to "Check the pension amount or commutation option.",
    "मूळ निवृत्तीवेतन ऋण असू शकत नाही." to "Basic pension cannot be negative.",
    "निवृत्तीवेतन किंवा कम्युटेशन पर्याय तपासा." to "Check the pension amount or commutation option.",
    "व्याजाची रक्कम आणि व्याजदर तपासा." to "Check the interest amount and interest rate.",
    "वेतन, DA किंवा रजेचे दिवस तपासा." to "Check the pay, DA or leave days.",
    "वेतन किंवा DA दर तपासा." to "Check the pay or DA rate.",
    "वय किंवा दिनांक तपासा." to "Check the age or date.",
    "वेतन आणि DA ऋण असू शकत नाही." to "Pay and DA cannot be negative.",
    "जन्मदिनांक DD/MM/YYYY स्वरूपात भरा." to "Enter the date of birth in DD/MM/YYYY format.",
    "HPL साठी मार्गदर्शिकेतील balance commuted HPL दिवस वापरा; पात्र दिवस व लागू मर्यादा पडताळा." to "For HPL, use the balance commuted HPL days specified in the applicable guidance; verify eligible days and limits.",
    "DCRG आणि PG Act ग्रॅच्युइटी हे पर्यायी नियमाधारित पर्याय आहेत; दोन्ही एकत्रित देय समजू नयेत. पात्र सेवा व कम्युटेशन फॅक्टर सेवा नोंदींनुसार तपासा." to "DCRG and Payment of Gratuity Act gratuity are alternative rule-based methods; do not treat both as payable together. Verify qualifying service and commutation factor against service records."
)


internal fun localizedHistoryText(entry: String, language: String): String {
    val rows = entry.lines()
    if (rows.isEmpty()) return entry
    val englishNameToMarathi = calculatorCatalog.associate { it.name to (marathiNames[it.id] ?: it.name) }
    val marathiNameToEnglish = calculatorCatalog.associate { (marathiNames[it.id] ?: it.name) to it.name }
    val labelsToEnglish = englishResultLabels
    val labelsToMarathi = englishResultLabels.entries.associate { it.value to it.key }
    return rows.mapIndexed { index, row ->
        if (index == 0) {
            if (language == "mr") englishNameToMarathi[row] ?: row else marathiNameToEnglish[row] ?: row
        } else {
            val separator = row.indexOf(": ")
            if (separator < 0) {
                if (language == "en") englishResultValues[row] ?: row else row
            } else {
                val label = row.substring(0, separator)
                val value = row.substring(separator + 2)
                val localizedLabel = if (language == "en") englishResultLabel(label) else labelsToMarathi[label] ?: label
                val localizedValue = if (language == "en") englishResultValues[value] ?: value else value
                "$localizedLabel: $localizedValue"
            }
        }
    }.joinToString("\n")
}

private fun englishResultLabel(label: String): String {
    val suffixes = listOf(" — नवीन" to " — New", " — वाढ" to " — Increase")
    suffixes.forEach { (marathiSuffix, englishSuffix) ->
        if (label.endsWith(marathiSuffix)) {
            val base = label.removeSuffix(marathiSuffix)
            return (englishResultLabels[base] ?: base) + englishSuffix
        }
    }
    if (label.startsWith("कालखंड ")) {
        val parts = label.split(" – ")
        if (parts.size == 4) {
            val monthNames = mapOf(
                "जानेवारी २०२६" to "Jan 2026", "जून २०२६" to "Jun 2026",
                "जुलै २०२६" to "Jul 2026", "डिसेंबर २०२६" to "Dec 2026",
                "जानेवारी २०२७" to "Jan 2027", "जून २०२७" to "Jun 2027",
                "जुलै २०२७" to "Jul 2027", "डिसेंबर २०२७" to "Dec 2027",
                "जानेवारी २०२८" to "Jan 2028", "जून २०२८" to "Jun 2028",
                "जुलै २०२८" to "Jul 2028", "डिसेंबर २०२८" to "Dec 2028"
            )
            val tailNames = mapOf(
                "जुने मूळ वेतन" to "Old basic pay",
                "नवीन मूळ वेतन" to "Revised basic pay",
                "जुना DA दर" to "Old DA rate",
                "नवीन DA दर" to "New DA rate",
                "मूळ वेतन फरक" to "Basic pay difference",
                "DA फरक" to "DA difference",
                "मासिक एकूण फरक" to "Total monthly difference",
                "सहा महिन्यांची थकबाकी" to "Six-month arrears"
            )
            val period = "Period " + parts[0].removePrefix("कालखंड ")
            return "$period – ${monthNames[parts[1]] ?: parts[1]} – ${monthNames[parts[2]] ?: parts[2]} – ${tailNames[parts[3]] ?: parts[3]}"
        }
    }
    if (label.startsWith("वर्ष ") && label.endsWith(" गुंतवणूक")) return "Year " + label.removePrefix("वर्ष ").removeSuffix(" गुंतवणूक") + " investment"
    return englishResultLabels[label] ?: label
}

internal fun localizedResult(result: CalcResult, language: String): CalcResult {
    return if (language == "mr") {
        result.copy(
            title = marathiResultLabels[result.title] ?: result.title,
            lines = result.lines.map { (label, value) -> (marathiResultLabels[label] ?: label) to value }
        )
    } else {
        result.copy(
            title = result.title,
            lines = result.lines.map { (label, value) -> englishResultLabel(label) to (englishResultValues[value] ?: value) }
        )
    }
}
