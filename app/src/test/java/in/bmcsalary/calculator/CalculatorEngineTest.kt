package `in`.bmcsalary.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculatorEngineTest {
    @Test fun catalogContainsAllTwentyTwoCalculators() {
        assertEquals(22, calculatorCatalog.size)
        assertEquals(22, calculatorCatalog.map { it.id }.distinct().size)
    }

    @Test fun salaryCalculatorComputesGrossAndNet() {
        val spec=calculatorCatalog.first { it.id==2 }
        val result=calculate(spec,mapOf("basic" to "10000","da" to "63","hra" to "2000","ta" to "500","other" to "300","deductions" to "1000"))
        assertEquals("₹6,300.00",result.lines.first { it.first=="DA" }.second)
        assertEquals("₹18,100.00",result.lines.first { it.first=="एकूण वेतन" }.second)
        assertEquals("₹17,100.00",result.lines.first { it.first=="निव्वळ वेतन" }.second)
    }

    @Test fun incrementCalculatorComputesThreePercent() {
        val spec=calculatorCatalog.first { it.id==3 }
        val result=calculate(spec,mapOf("basic" to "50000","rate" to "3"))
        assertEquals("₹1,500.00",result.lines[0].second)
        assertEquals("₹51,500.00",result.lines[1].second)
    }

    @Test fun invalidDateProducesHelpfulMessage() {
        val spec=calculatorCatalog.first { it.id==17 }
        val result=calculate(spec,mapOf("date" to "not-a-date","asOf" to "2026-12-29"))
        assertTrue(result.lines.first().second.contains("YYYY-MM-DD"))
    }
}
