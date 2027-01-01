package `in`.bmcsalary.calculator.cals

/** BMC 7th CPC circular: HRA rises at DA thresholds of 25% and 50%. */
internal fun hraRateForDa(daRate: Double): Double {
    require(daRate in 0.0..100.0) { "DA दर तपासा." }
    return when {
        daRate > 50.0 -> 30.0
        daRate > 25.0 -> 27.0
        else -> 24.0
    }
}
