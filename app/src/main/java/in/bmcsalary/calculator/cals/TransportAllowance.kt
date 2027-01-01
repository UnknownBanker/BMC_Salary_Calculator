package `in`.bmcsalary.calculator.cals

/** मूळ वेतनावर आधारित प्रवास भत्ता; पे-लेव्हल इनपुट आवश्यक नाही. */
internal fun transportAllowance(basic: Double): Double {
    require(basic >= 0.0) { "मूळ वेतन ऋण असू शकत नाही." }
    return if (basic >= 24200.0) 2700.0 else 1000.0
}
