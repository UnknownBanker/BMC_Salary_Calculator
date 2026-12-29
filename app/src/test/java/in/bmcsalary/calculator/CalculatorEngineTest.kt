package `in`.bmcsalary.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculatorEngineTest {
    @Test fun catalogContainsAllTwentyTwoCalculators() {
        assertEquals(22, calculatorCatalog.size)
        assertEquals(22, calculatorCatalog.map { it.id }.distinct().size)
    }

    @Test fun bmcSixtyThreePercentDaCalculatorComputesDifference() {
        val spec=calculatorCatalog.first { it.id==2 }
        val result=calculate(spec,mapOf("basic" to "10000","ta" to "500"))
        assertEquals("₹19,500.00",result.lines.first { it.first=="६०% DA एकूण वेतन" }.second)
        assertEquals("₹19,800.00",result.lines.first { it.first=="६३% DA एकूण वेतन" }.second)
        assertEquals("₹300.00",result.lines.first { it.first=="मासिक वाढ" }.second)
        assertEquals("₹1,200.00",result.lines.first { it.first=="४ महिन्यांची थकबाकी" }.second)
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
