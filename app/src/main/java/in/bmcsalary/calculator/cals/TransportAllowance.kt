package `in`.bmcsalary.calculator.cals

/** BMC Transport Allowance circular dated 27-01-2023. */
internal fun transportAllowance(basic: Double, payLevel: Int): Double {
    require(basic >= 0.0 && payLevel in 1..31) { "मूळ वेतन किंवा पे-लेव्हल तपासा." }
    return when {
        payLevel >= 31 -> 5400.0
        payLevel >= 13 -> 2700.0
        basic >= 24200.0 -> 2700.0
        else -> 1000.0
    }
}
