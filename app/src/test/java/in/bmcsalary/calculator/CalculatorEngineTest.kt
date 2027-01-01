package `in`.bmcsalary.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertThrows
import org.junit.Test
import java.time.LocalDate
import `in`.bmcsalary.calculator.cals.IncrementCalculator
import `in`.bmcsalary.calculator.cals.RetirementDateCalculator
import `in`.bmcsalary.calculator.cals.RetirementBenefit2026Calculator
import `in`.bmcsalary.calculator.cals.hraRateForDa

class CalculatorEngineTest {
    @Test fun catalogContainsThirtyCalculatorsWithSequentialIds() {
        assertEquals(30, calculatorCatalog.size)
        assertEquals((1..30).toList(), calculatorCatalog.map { it.id }.sorted())
    }

    @Test fun everyCalculatorCatalogIdMatchesItsDedicatedModule() {
        assertEquals(
            calculatorCatalog.map { it.id },
            listOf(
                `in`.bmcsalary.calculator.cals.EightPaySalaryArrearCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.IncrementCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.EightPaySalaryCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.RetirementDateCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.SeventhCpcLtaCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.SeventhCpcSalaryCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.RetirementBenefit2026Calculator.calculatorId,
                `in`.bmcsalary.calculator.cals.UpsLumpsumCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.TaAndCeaCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.BmcPensionersDaCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.OldVsNewTaxCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.DaWithCommutationCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.HplElEncashmentCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.AgeCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.UdtDeductionCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.FourPercentSubsidyCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.IncomeTaxCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.NewTaxRegimeCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.SipCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.LumpsumInvestmentCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.StepUpSipCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.RetirementPlanningCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.GoalSipCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.FixedDepositCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.RecurringDepositCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.PpfCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.NpsCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.CompoundInterestCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.EmiCalculator.calculatorId,
                `in`.bmcsalary.calculator.cals.CagrCalculator.calculatorId
            )
        )
    }

    @Test fun eighthPayArrearCalculatorMatchesSuppliedThirtySixMonthModel() {
        val spec = calculatorCatalog.first { it.id == 1 }
        val result = calculate(spec, mapOf("basic" to "18000", "fitment" to "2.57", "rounding" to "100"))
        assertEquals("₹46,300.00", result.lines.first { it.first == "८व्या वेतनानुसार नवीन मूळ वेतन" }.second)
        assertEquals("₹17,500.00", result.lines.first { it.first == "जानेवारी २०२६ मासिक एकूण फरक" }.second)
        assertEquals("₹1,05,000.00", result.lines.first { it.first == "जानेवारी २०२६ सहा महिन्यांचा फरक" }.second)
        assertEquals("₹7,32,522.00", result.lines.first { it.first == "३६ महिन्यांची एकूण अंदाजित थकबाकी" }.second)
        assertTrue(result.lines.any { it.first.startsWith("कालखंड 6") })
        assertTrue(result.lines.any { it.first == "गृहीतके" })
        assertThrows(IllegalArgumentException::class.java) {
            calculate(spec, mapOf("basic" to "18000", "fitment" to "2.30", "rounding" to "100"))
        }
    }

    @Test fun eighthPayCalculatorsAcceptOnlyTheFiveSpecifiedFitmentScenarios() {
        val allowed = listOf("1.83", "2.28", "2.57", "2.86", "3.833")
        val arrearsSpec = calculatorCatalog.first { it.id == 1 }
        val salarySpec = calculatorCatalog.first { it.id == 3 }
        allowed.forEach { factor ->
            calculate(arrearsSpec, mapOf("basic" to "18000", "fitment" to factor, "rounding" to "100"))
            calculate(salarySpec, mapOf("basic" to "18000", "fitment" to factor, "rounding" to "100"))
        }
        val ncjcmResult = calculate(salarySpec, mapOf("basic" to "18000", "fitment" to "3.833", "rounding" to "100"))
        assertEquals("3.833", ncjcmResult.lines.first { it.first == "फिटमेंट गुणक" }.second)
        assertEquals("NC-JCM प्रस्ताव", ncjcmResult.lines.first { it.first == "फिटमेंट संदर्भ" }.second)
        assertThrows(IllegalArgumentException::class.java) {
            calculate(salarySpec, mapOf("basic" to "18000", "fitment" to "2.10", "rounding" to "100"))
        }
        assertTrue(arrearsSpec.fields.first { it.key == "fitment" }.label.contains("३.८३३"))
    }

    @Test fun bmcLtaUsesOfficialBasicPaySlabsWithoutDurationOrClaimInputs() {
        val spec = calculatorCatalog.first { it.id == 5 }
        assertEquals(listOf("basic"), spec.fields.map { it.key })
        val cases = listOf(
            "27200" to "₹7,875.00",
            "27201" to "₹9,000.00",
            "39100" to "₹9,000.00",
            "39101" to "₹10,125.00",
            "42701" to "₹13,500.00",
            "50401" to "₹14,625.00",
            "59601" to "₹15,750.00"
        )
        cases.forEach { (basic, expected) ->
            val result = calculate(spec, mapOf("basic" to basic))
            assertEquals(expected, result.lines.first { it.first == "LTA रक्कम" }.second)
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(spec, mapOf("basic" to ""))
        }
    }

    @Test fun englishLocalizationTranslatesDynamicIncrementAndArrearLabels() {
        val increment = localizedResult(
            calculate(calculatorCatalog.first { it.id == 2 }, mapOf("basic" to "50000", "da" to "63", "ta" to "2700")),
            "en"
        )
        assertTrue(increment.lines.any { it.first == "Basic pay — New" })
        assertTrue(increment.lines.any { it.first == "HRA (30%) — New" })

        val arrears = localizedResult(
            calculate(calculatorCatalog.first { it.id == 1 }, mapOf("basic" to "18000", "fitment" to "2.57")),
            "en"
        )
        assertTrue(arrears.lines.any { it.first.startsWith("Period 1 – Jan 2026 – Jun 2026") })
    }

    @Test fun bmcHraRateFollowsDaThresholds() {
        assertEquals(24.0, hraRateForDa(25.0), 0.0)
        assertEquals(27.0, hraRateForDa(25.01), 0.0)
        assertEquals(27.0, hraRateForDa(50.0), 0.0)
        assertEquals(30.0, hraRateForDa(50.01), 0.0)
    }

    @Test fun employeeProfileAutofillsBasicTaWaAndFixedDa() {
        val profile = EmployeeProfile("Test User", "चाचणी", "01/01/1980", "01/01/2010", "42000", "2700", true)
        val salaryDefaults = profile.calculatorDefaults(calculatorCatalog.first { it.id == 6 })
        assertEquals("42000", salaryDefaults["basic"])
        assertEquals("2700", salaryDefaults["ta"])
        assertEquals("230", salaryDefaults["wa"])
        assertEquals("63", salaryDefaults["da"])
        val incrementDefaults = profile.calculatorDefaults(calculatorCatalog.first { it.id == 2 })
        assertEquals("63", incrementDefaults["da"])
        assertEquals("2700", incrementDefaults["ta"])
        assertEquals("2700", profile.calculatorDefaults(calculatorCatalog.first { it.id == 9 })["ta"])
        val serviceYears = profile.calculatorDefaults(calculatorCatalog.first { it.id == 7 })["years"]!!.toDouble()
        assertEquals(0.0, serviceYears % 0.5, 0.000001)
        assertEquals(listOf("basic", "da"), calculatorCatalog.first { it.id == 2 }.fields.map { it.key })
        assertTrue(calculatorCatalog.first { it.id == 9 }.fields.isEmpty())
        assertEquals(listOf("basic", "da", "wa"), calculatorCatalog.first { it.id == 6 }.fields.map { it.key })
    }

    @Test fun qualifyingServiceCountsHalfYearsUsingCalendarAnniversaries() {
        assertEquals(1L, completedQualifyingHalfYears(LocalDate.of(2024, 8, 31), LocalDate.of(2025, 2, 28)))
        assertEquals(0L, completedQualifyingHalfYears(LocalDate.of(2024, 8, 31), LocalDate.of(2025, 2, 27)))
        assertEquals(2L, completedQualifyingHalfYears(LocalDate.of(2024, 8, 31), LocalDate.of(2025, 8, 31)))
        assertEquals(0L, completedQualifyingHalfYears(LocalDate.of(2025, 1, 1), LocalDate.of(2024, 12, 31)))
    }

    @Test fun employeeProfileRejectsInvalidOrChronologicallyImpossibleDates() {
        val valid = EmployeeProfile("Test User", "चाचणी", "01/01/1980", "01/01/2010", "42000", "2700", false)
        assertTrue(valid.isValid())
        val invalid = valid.copy(dateOfBirth = "31/02/1980")
        assertTrue(!invalid.isValid())
        val beforeBirth = valid.copy(appointmentDate = "01/01/1970")
        assertTrue(!beforeBirth.isValid())
        assertTrue(!valid.copy(basic = "Infinity").isValid())
        assertTrue(!valid.copy(ta = "NaN").isValid())
    }

    @Test fun incrementCalculatorMatchesSuppliedHtmlWithManualDa() {
        val spec = calculatorCatalog.first { it.id == 2 }
        assertEquals(IncrementCalculator.calculatorId, spec.id)
        val result = calculate(spec, mapOf("basic" to "50000", "da" to "60", "ta" to "2700"))
        assertEquals("₹51,500", result.lines.first { it.first == "मूळ वेतन — नवीन" }.second)
        assertEquals("₹30,000", result.lines.first { it.first == "DA" }.second)
        assertEquals("₹30,900", result.lines.first { it.first == "DA — नवीन" }.second)
        assertEquals("₹15,000", result.lines.first { it.first == "HRA (30%)" }.second)
        assertEquals("₹15,450", result.lines.first { it.first == "HRA (30%) — नवीन" }.second)
        assertEquals("₹2,700", result.lines.first { it.first == "TA" }.second)
        assertEquals("₹97,700", result.lines.first { it.first == "सध्याचे एकूण वेतन" }.second)
        assertEquals("₹1,00,550", result.lines.first { it.first == "नवीन एकूण वेतन" }.second)
        assertEquals("₹2,850", result.lines.first { it.first == "एकूण वेतनवाढ" }.second)

        val defaultDa = calculate(spec, mapOf("basic" to "50000", "ta" to "2700"))
        assertEquals("63.0%", defaultDa.lines.first { it.first == "DA दर" }.second)
        assertEquals("₹1,02,095", defaultDa.lines.first { it.first == "नवीन एकूण वेतन" }.second)
        val fractionalDa = calculate(spec, mapOf("basic" to "50000", "da" to "60.5", "ta" to "2700"))
        assertEquals("60.5%", fractionalDa.lines.first { it.first == "DA दर" }.second)
        assertThrows(IllegalArgumentException::class.java) {
            calculate(spec, mapOf("basic" to "50000", "da" to "101", "ta" to "2700"))
        }
    }

    @Test fun ageCalculatorComputesCompletedYearsMonthsAndDays() {
        val spec = calculatorCatalog.first { it.id == 14 }
        val result = calculate(spec, mapOf("date" to "25/12/1990", "asOf" to "01/01/2027"))
        assertEquals("36 वर्षे, 0 महिने, 7 दिवस", result.lines.first { it.first == "वय" }.second)
    }

    @Test fun udtDeductionUsesEnteredRateAndRejectsOutOfRangeRates() {
        val spec = calculatorCatalog.first { it.id == 15 }
        val result = calculate(spec, mapOf("basic" to "50000", "rate" to "3"))
        assertEquals("₹1,500.00", result.lines.first { it.first == "UDT कपात" }.second)
        assertEquals("₹48,500.00", result.lines.first { it.first == "कपातीनंतरची रक्कम" }.second)
        assertThrows(IllegalArgumentException::class.java) {
            calculate(spec, mapOf("basic" to "50000", "rate" to "101"))
        }
    }

    @Test fun invalidDateProducesHelpfulMessage() {
        val spec=calculatorCatalog.first { it.id==14 }
        val result=calculate(spec,mapOf("date" to "not-a-date","asOf" to "2026-12-29"))
        assertTrue(result.lines.first().second.contains("DD/MM/YYYY"))
    }

    @Test fun namedCalculatorModulesDoNotCallLegacyEngineForVerifiedCalculators() {
        val spec = calculatorCatalog.first { it.id == 6 }
        val result = calculate(spec, mapOf("basic" to "30000", "da" to "63", "ta" to "2700", "wa" to "0"))
        assertEquals("₹18,900.00", result.lines.first { it.first == "DA" }.second)
        assertEquals("₹9,000.00", result.lines.first { it.first == "HRA (30%)" }.second)
        assertEquals("₹2,700.00", result.lines.first { it.first == "TA" }.second)
        assertTrue(result.lines.none { it.first == "हातात मिळणारे वेतन" })
    }

    @Test fun upsLumpSumUsesOneTenthTimesServiceYearsTimesTwo() {
        val spec = calculatorCatalog.first { it.id == 8 }
        val result = calculate(spec, mapOf("basic" to "50000", "da" to "50", "years" to "30"))
        assertEquals("₹81,500.00", result.lines.first { it.first == "एकूण परिलब्धी (Basic + DA)" }.second)
        assertEquals("₹4,89,000.00", result.lines.first { it.first == "UPS एकरकमी रक्कम" }.second)
    }

    @Test fun taAndCeaUsesManuallyEnteredTa() {
        val spec = calculatorCatalog.first { it.id == 9 }
        val result = calculate(spec, mapOf("basic" to "24200", "ta" to "1750"))
        assertEquals("₹1,750.00", result.lines.first { it.first == "प्रवास भत्ता (TA)" }.second)
        assertEquals("₹13,500.00", result.lines.first { it.first == "बाल शिक्षण भत्ता (CEA)" }.second)
        assertEquals("₹21,000.00", result.lines.first { it.first == "TA वार्षिक अंदाज (१२ महिने)" }.second)
        assertEquals("₹34,500.00", result.lines.first { it.first == "एकूण वार्षिक अंदाज" }.second)
        val differentBasic = calculate(spec, mapOf("basic" to "18000", "ta" to "3250"))
        assertEquals("₹3,250.00", differentBasic.lines.first { it.first == "प्रवास भत्ता (TA)" }.second)
    }

    @Test fun pensionerDaUsesFixed63Percent() {
        val spec = calculatorCatalog.first { it.id == 10 }
        val result = calculate(spec, mapOf("pension" to "20000"))
        assertEquals("₹12,600.00", result.lines.first { it.first == "DA (६३%)" }.second)
        assertEquals("₹32,600.00", result.lines.first { it.first == "६३% DA सह मासिक निवृत्तीवेतन" }.second)
    }

    @Test fun commutationCalculatorUsesFixed63PercentDa() {
        val spec = calculatorCatalog.first { it.id == 12 }
        val result = calculate(spec, mapOf("pension" to "20000", "commuted" to "1"))
        assertEquals("₹12,600.00", result.lines.first { it.first == "DA (६३%)" }.second)
        assertEquals("₹32,600.00", result.lines.first { it.first == "कम्युटेशनपूर्व मासिक पेन्शन + DA" }.second)
        assertEquals("₹24,600.00", result.lines.first { it.first == "कम्युटेशननंतर मासिक पेन्शन + DA" }.second)
        org.junit.Assert.assertThrows(IllegalArgumentException::class.java) {
            calculate(spec, mapOf("pension" to "20000", "commuted" to "0.5"))
        }
    }

    @Test fun fourPercentSubsidyUsesProportionalEligibleInterest() {
        val spec = calculatorCatalog.first { it.id == 16 }
        val result = calculate(spec, mapOf("interestPaid" to "300000", "rate" to "8"))
        assertEquals("₹1,00,000.00", result.lines.first { it.first == "पात्र कर्जावरील व्याज (अनुपाती आधार)" }.second)
        assertEquals("₹50,000.00", result.lines.first { it.first == "४% अनुदान रक्कम" }.second)
    }


    @Test fun hplAndElUseBmcPensionClaimFormula() {
        val spec = calculatorCatalog.first { it.id == 13 }
        val result = calculate(spec, mapOf("basic" to "30000", "da" to "50", "elDays" to "30", "hplDays" to "15"))
        assertEquals("₹48,900.00", result.lines.first { it.first == "एकूण EL रोखीकरण" }.second)
        assertEquals("₹24,450.00", result.lines.first { it.first == "एकूण HPL रोखीकरण" }.second)
        assertEquals("₹73,350.00", result.lines.first { it.first == "एकूण रोखीकरण" }.second)
    }

    @Test fun retirementDateCalculatorUsesRetirementModuleIdAndFirstDayRule() {
        val spec = calculatorCatalog.first { it.id == 4 }
        assertEquals(RetirementDateCalculator.calculatorId, spec.id)
        val firstDay = calculate(spec, mapOf("date" to "01/01/1968"))
        assertEquals("31/12/2025", firstDay.lines.first { it.first == "निवृत्ती दिनांक (वय ५८)" }.second)
        val otherDay = calculate(spec, mapOf("date" to "15/01/1968"))
        assertEquals("31/01/2026", otherDay.lines.first { it.first == "निवृत्ती दिनांक (वय ५८)" }.second)
        val invalidDate = calculate(spec, mapOf("date" to "31/02/1968"))
        assertTrue(invalidDate.lines.first().second.contains("DD/MM/YYYY"))
        val futureDate = calculate(spec, mapOf("date" to "01/01/2100"))
        assertTrue(futureDate.lines.first().second.contains("भविष्यातील"))
    }

    @Test fun retirementBenefitCalculatesPensionAndGratuityAlternatives() {
        val spec = calculatorCatalog.first { it.id == 7 }
        assertEquals(RetirementBenefit2026Calculator.calculatorId, spec.id)
        val result = calculate(spec, mapOf("basic" to "50000", "da" to "50", "years" to "30", "elDays" to "30", "commutationFactor" to "8.194"))
        assertEquals("₹25,000.00", result.lines.first { it.first.startsWith("पेन्शनपात्र वेतन") }.second)
        assertEquals("₹40,750.00", result.lines.first { it.first == "पूर्ण मासिक पेन्शन + DA" }.second)
        assertEquals("₹7,50,000.00", result.lines.first { it.first == "DCRG ग्रॅच्युइटीचा अंदाज" }.second)
        assertEquals("60", result.lines.first { it.first == "DCRG साठी ग्राह्य पूर्ण सहामाही सेवा" }.second)
        assertEquals("₹14,10,576.92", result.lines.first { it.first == "Payment of Gratuity Act ग्रॅच्युइटी (कमाल ₹२० लाख)" }.second)
        val adjustedWage = calculate(spec, mapOf("basic" to "50000", "gratuityWage" to "90000", "years" to "30", "elDays" to "0", "commutationFactor" to "8.194"))
        assertEquals("₹90,000.00", adjustedWage.lines.first { it.first == "PG Act साठी वापरलेले पात्र वेतन" }.second)
        assertEquals("₹15,57,692.31", adjustedWage.lines.first { it.first == "Payment of Gratuity Act ग्रॅच्युइटी (कमाल ₹२० लाख)" }.second)
        assertEquals("₹14,10,576.92", result.lines.first { it.first == "नियमांनुसार अधिक देय ग्रॅच्युइटी" }.second)

        val averagePayResult = calculate(spec, mapOf("basic" to "50000", "avg10Basic" to "60000", "years" to "30", "elDays" to "0", "commutationFactor" to "8.194"))
        assertEquals("₹30,000.00", averagePayResult.lines.first { it.first.startsWith("पेन्शनपात्र वेतन") }.second)

        val belowMinimumService = calculate(spec, mapOf("basic" to "50000", "years" to "4.5", "elDays" to "0", "commutationFactor" to "8.194"))
        assertEquals("₹0.00", belowMinimumService.lines.first { it.first == "DCRG ग्रॅच्युइटीचा अंदाज" }.second)
        assertEquals("₹0.00", belowMinimumService.lines.first { it.first == "Payment of Gratuity Act ग्रॅच्युइटी (कमाल ₹२० लाख)" }.second)
        assertEquals("₹0.00", belowMinimumService.lines.first { it.first == "नियमांनुसार अधिक देय ग्रॅच्युइटी" }.second)

        val cappedGratuity = calculate(spec, mapOf("basic" to "100000", "years" to "40", "elDays" to "0", "commutationFactor" to "8.194"))
        assertEquals("₹14,00,000.00", cappedGratuity.lines.first { it.first == "DCRG ग्रॅच्युइटीचा अंदाज" }.second)
        assertEquals("66", cappedGratuity.lines.first { it.first == "DCRG साठी ग्राह्य पूर्ण सहामाही सेवा" }.second)
        assertEquals("₹20,00,000.00", cappedGratuity.lines.first { it.first == "नियमांनुसार अधिक देय ग्रॅच्युइटी" }.second)
    }


    @Test fun eighthPaySalaryHidesRoundingInputAndAlwaysRoundsToHundred() {
        val spec = calculatorCatalog.first { it.id == 3 }
        assertEquals(listOf("basic", "fitment"), spec.fields.map { it.key })
        val result = calculate(spec, mapOf("basic" to "50001", "fitment" to "2.57"))
        assertEquals("₹1,28,500.00", result.lines.first { it.first == "गणनेतील नवीन मूळ वेतन" }.second)
        assertEquals("₹१००", result.lines.first { it.first == "मूळ वेतन राउंडिंग" }.second)
        val legacyRoundingValue = calculate(spec, mapOf("basic" to "50001", "fitment" to "2.57", "rounding" to "1"))
        assertEquals("₹1,28,500.00", legacyRoundingValue.lines.first { it.first == "गणनेतील नवीन मूळ वेतन" }.second)
        assertTrue(result.lines.last().second.contains("अधिकृत"))
    }

    @Test fun newRegimeTaxAppliesFullRebateAtTwelveLakh() {
        val spec = calculatorCatalog.first { it.id == 18 }
        val result = calculate(spec, mapOf("income" to "1200000", "deduction" to "0"))
        assertEquals("₹0.00", result.lines.first { it.first == "अंदाजित कर (रिबेट व ४% उपकरासह)" }.second)
    }

    @Test fun newRegimeTaxAppliesMarginalReliefJustAboveTwelveLakh() {
        val spec = calculatorCatalog.first { it.id == 18 }
        val result = calculate(spec, mapOf("income" to "1201000", "deduction" to "0"))
        assertEquals("₹1,040.00", result.lines.first { it.first == "अंदाजित कर (रिबेट व ४% उपकरासह)" }.second)
    }

    @Test fun oldRegimeRebateAppliesOnlyToResidentIndividuals() {
        val spec = calculatorCatalog.first { it.id == 17 }
        val resident = calculate(spec, mapOf("income" to "500000", "deduction" to "0", "resident" to "1"))
        assertEquals("₹0.00", resident.lines.first { it.first == "अंदाजित कर (४% उपकरासह)" }.second)
        val nonResident = calculate(spec, mapOf("income" to "500000", "deduction" to "0", "resident" to "0"))
        assertEquals("₹13,000.00", nonResident.lines.first { it.first == "अंदाजित कर (४% उपकरासह)" }.second)
    }

    @Test fun newRegimeRebateAppliesOnlyToResidentIndividuals() {
        val spec = calculatorCatalog.first { it.id == 18 }
        val resident = calculate(spec, mapOf("income" to "1200000", "deduction" to "0", "resident" to "1"))
        assertEquals("₹0.00", resident.lines.first { it.first == "अंदाजित कर (रिबेट व ४% उपकरासह)" }.second)
        val nonResident = calculate(spec, mapOf("income" to "1200000", "deduction" to "0", "resident" to "0"))
        assertEquals("₹62,400.00", nonResident.lines.first { it.first == "अंदाजित कर (रिबेट व ४% उपकरासह)" }.second)
    }

    @Test fun oldVsNewComparisonReportsLowerTaxRegime() {
        val spec = calculatorCatalog.first { it.id == 11 }
        val result = calculate(spec, mapOf("income" to "1000000", "oldDed" to "150000", "newDed" to "75000"))
        assertTrue(result.lines.any { it.first == "कमी कर असलेली पद्धत" })
    }

    @Test fun calculationHistoryRoundTripsMultipleEntries() {
        val entries = listOf("पहिला निकाल", "दुसरा निकाल", "तिसरा निकाल")
        assertEquals(entries, CalculationHistory.decode(CalculationHistory.encode(entries)))
    }

    @Test fun calculationHistoryReadsLegacySeparator() {
        val legacy = "पहिला निकाल\\n<<<ENTRY>>>\\nदुसरा निकाल"
        assertEquals(listOf("पहिला निकाल", "दुसरा निकाल"), CalculationHistory.decode(legacy))
    }

    @Test fun newRegimeMarginalReliefContinuesImmediatelyAboveTwelvePointSevenLakh() {
        val spec = calculatorCatalog.first { it.id == 18 }
        val result = calculate(spec, mapOf("income" to "1270001", "deduction" to "0"))
        assertEquals("₹72,801.04", result.lines.first { it.first == "अंदाजित कर (रिबेट व ४% उपकरासह)" }.second)
    }

    @Test fun upsLumpSumCountsOnlyCompletedHalfYears() {
        val spec = calculatorCatalog.first { it.id == 8 }
        val result = calculate(spec, mapOf("basic" to "50000", "da" to "50", "years" to "30.25"))
        assertEquals("60", result.lines.first { it.first == "पूर्ण सहामाही सेवा कालखंड" }.second)
        assertEquals("₹4,89,000.00", result.lines.first { it.first == "UPS एकरकमी रक्कम" }.second)
    }


    @Test fun indianCurrencyFormattingUsesIndianGroupingAndPreservesPaise() {
        val currency = `in`.bmcsalary.calculator.cals.IndianCurrency
        assertEquals("₹1,02,095.50", currency.format(102095.5))
        assertEquals("₹1,02,095", currency.formatWhole(102095.0))
        assertEquals("-₹1,02,095.50", currency.format(-102095.5))
    }
    @Test fun investmentCalculatorsAreRegisteredAndUseFirstWeekSipTiming() {
        val sip = calculate(calculatorCatalog.first { it.id == 19 }, mapOf("monthly" to "5000", "returnRate" to "12", "years" to "10"))
        assertEquals("₹6,00,000.00", sip.lines.first { it.first == "एकूण गुंतवणूक" }.second)
        assertEquals("₹11,20,179.45", sip.lines.first { it.first == "अंतिम अंदाजित रक्कम" }.second)

        val lumpsum = calculate(calculatorCatalog.first { it.id == 20 }, mapOf("principal" to "100000", "returnRate" to "8", "years" to "5"))
        assertEquals("₹1,46,932.81", lumpsum.lines.first { it.first == "अंतिम अंदाजित रक्कम" }.second)

        val stepUp = calculate(calculatorCatalog.first { it.id == 21 }, mapOf("monthly" to "5000", "stepUp" to "10", "returnRate" to "12", "years" to "3"))
        assertEquals("₹1,98,600.00", stepUp.lines.first { it.first == "एकूण गुंतवणूक" }.second)
        assertEquals("₹2,35,950.41", stepUp.lines.first { it.first == "अंतिम अंदाजित रक्कम" }.second)
        val flatStepUp = calculate(calculatorCatalog.first { it.id == 21 }, mapOf("monthly" to "5000", "stepUp" to "0", "returnRate" to "12", "years" to "3"))
        val plainSip = calculate(calculatorCatalog.first { it.id == 19 }, mapOf("monthly" to "5000", "returnRate" to "12", "years" to "3"))
        assertEquals(plainSip.lines.first { it.first == "अंतिम अंदाजित रक्कम" }.second, flatStepUp.lines.first { it.first == "अंतिम अंदाजित रक्कम" }.second)

        val goal = calculate(calculatorCatalog.first { it.id == 23 }, mapOf("target" to "1000000", "returnRate" to "10", "years" to "5"))
        assertEquals("₹12,958.11", goal.lines.first { it.first == "आवश्यक मासिक एसआयपी" }.second)
    }

    @Test fun investmentCalculatorsRejectInvalidInputsAndHandleZeroReturn() {
        val zeroSip = calculate(calculatorCatalog.first { it.id == 19 }, mapOf("monthly" to "5000", "returnRate" to "0", "years" to "1"))
        assertEquals("₹60,000.00", zeroSip.lines.first { it.first == "अंतिम अंदाजित रक्कम" }.second)
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 19 }, mapOf("monthly" to "-1", "returnRate" to "12", "years" to "1"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 20 }, mapOf("principal" to "1000", "returnRate" to "101", "years" to "1"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 23 }, mapOf("target" to "1000", "returnRate" to "10", "years" to "0"))
        }
    }

    @Test fun retirementPlanningUsesEmployeeBirthDateAndAge58RetirementRule() {
        val spec = calculatorCatalog.first { it.id == 22 }
        val result = calculate(spec, mapOf(
            "dob" to "01/01/1979",
            "monthlyExpense" to "30000",
            "currentCorpus" to "1000000",
            "preReturn" to "10",
            "postReturn" to "8",
            "inflation" to "6",
            "lifeExpectancy" to "85"
        ))
        assertEquals("31/12/2036", result.lines.first { it.first == "निवृत्ती दिनांक (वय ५८)" }.second)
        assertTrue(result.lines.any { it.first == "आवश्यक निवृत्ती निधी" })
        assertTrue(result.lines.any { it.first == "आवश्यक मासिक एसआयपी" })
    }

    @Test fun investmentCalculatorsHaveMarathiAndEnglishLabels() {
        val spec = calculatorCatalog.first { it.id == 19 }
        assertEquals("गुंतवणूक", localizedCalculatorSpec(spec, "mr").category)
        assertEquals("Investment", localizedCalculatorSpec(spec, "en").category)
        assertEquals("Monthly investment", localizedCalculatorSpec(spec, "en").fields.first().label)
        val result = calculate(spec, mapOf("monthly" to "5000", "returnRate" to "12", "years" to "1"))
        assertEquals("Total investment", localizedResult(result, "en").lines.first().first)
        assertEquals("एसआयपी कॅल्क्युलेटर", localizedResult(result, "mr").title)
    }


    @Test fun newSavingsAndLoanCalculatorsReturnExpectedResults() {
        val fd = calculate(calculatorCatalog.first { it.id == 24 }, mapOf("principal" to "100000", "rate" to "8", "years" to "5", "frequency" to "4"))
        assertEquals("₹1,48,594.74", fd.lines.first { it.first == "मॅच्युरिटी रक्कम" }.second)
        val rd = calculate(calculatorCatalog.first { it.id == 25 }, mapOf("monthly" to "1000", "rate" to "6", "months" to "12"))
        assertEquals("₹12,000.00", rd.lines.first { it.first == "एकूण जमा रक्कम" }.second)
        assertTrue(rd.lines.first { it.first == "मॅच्युरिटी रक्कम" }.second.startsWith("₹12,"))
        val ppf = calculate(calculatorCatalog.first { it.id == 26 }, mapOf("annual" to "50000", "rate" to "7.1", "years" to "15"))
        assertEquals("₹7,50,000.00", ppf.lines.first { it.first == "एकूण गुंतवणूक" }.second)
        assertTrue(ppf.lines.any { it.first == "मॅच्युरिटी रक्कम" })
        val nps = calculate(calculatorCatalog.first { it.id == 27 }, mapOf("age" to "30", "retirementAge" to "60", "monthly" to "5000", "rate" to "10", "annuity" to "40", "annuityRate" to "6"))
        assertEquals("₹41,58,585.43", nps.lines.first { it.first == "अॅन्युइटीसाठी निधी" }.second)
        assertEquals("₹20,792.93", nps.lines.first { it.first == "अंदाजित मासिक पेन्शन" }.second)
        val compound = calculate(calculatorCatalog.first { it.id == 28 }, mapOf("principal" to "100000", "rate" to "8", "years" to "5", "frequency" to "4"))
        assertEquals("₹1,48,594.74", compound.lines.first { it.first == "अंतिम रक्कम" }.second)
        val emi = calculate(calculatorCatalog.first { it.id == 29 }, mapOf("principal" to "1000000", "rate" to "12", "months" to "120"))
        assertEquals("₹14,347.09", emi.lines.first { it.first == "मासिक ईएमआय" }.second)
        val cagr = calculate(calculatorCatalog.first { it.id == 30 }, mapOf("initial" to "100000", "final" to "200000", "years" to "5"))
        assertEquals("14.87%", cagr.lines.first { it.first == "वार्षिक चक्रवाढ वाढदर (CAGR)" }.second)
    }

    @Test fun newCalculatorsValidateBoundariesAndLocalize() {
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 26 }, mapOf("annual" to "150001", "rate" to "7.1", "years" to "15"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 27 }, mapOf("age" to "60", "retirementAge" to "60", "monthly" to "5000", "rate" to "10", "annuity" to "40", "annuityRate" to "6"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 29 }, mapOf("principal" to "100000", "rate" to "12", "months" to "0"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 25 }, mapOf("monthly" to "1000", "rate" to "6", "months" to "12.5"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 26 }, mapOf("annual" to "50000", "rate" to "7.1", "years" to "15.5"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 29 }, mapOf("principal" to "100000", "rate" to "12", "months" to "10.5"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 27 }, mapOf("age" to "30.5", "retirementAge" to "60", "monthly" to "5000", "rate" to "10", "annuity" to "40", "annuityRate" to "6"))
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculate(calculatorCatalog.first { it.id == 24 }, mapOf("principal" to "100000", "rate" to "8", "years" to "5", "frequency" to "3"))
        }
        assertEquals(listOf("initial", "final", "years"), calculatorCatalog.first { it.id == 30 }.fields.map { it.key })
        assertEquals("Investment", localizedCalculatorSpec(calculatorCatalog.first { it.id == 24 }, "en").category)
        assertEquals("एफडी कॅल्क्युलेटर", localizedCalculatorSpec(calculatorCatalog.first { it.id == 24 }, "mr").name)
        val emi = calculate(calculatorCatalog.first { it.id == 29 }, mapOf("principal" to "100000", "rate" to "0", "months" to "10"))
        assertEquals("₹10,000.00", emi.lines.first { it.first == "मासिक ईएमआय" }.second)
    }
}
