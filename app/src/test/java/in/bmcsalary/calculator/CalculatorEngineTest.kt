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
    @Test fun catalogContainsEighteenCalculatorsWithSequentialIds() {
        assertEquals(18, calculatorCatalog.size)
        assertEquals((1..18).toList(), calculatorCatalog.map { it.id }.sorted())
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
                `in`.bmcsalary.calculator.cals.NewTaxRegimeCalculator.calculatorId
            )
        )
    }
}
