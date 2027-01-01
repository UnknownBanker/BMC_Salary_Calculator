package `in`.bmcsalary.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ibm.icu.text.Transliterator
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.time.format.ResolverStyle

data class EmployeeProfile(
    val englishName: String = "",
    val marathiName: String = "",
    val dateOfBirth: String = "",
    val appointmentDate: String = "",
    val basic: String = "",
    val ta: String = "",
    val washingAllowanceApplicable: Boolean = false,
    val payLevel: String = ""
) {
    fun isValid(): Boolean {
        val birth = parseProfileDate(dateOfBirth)
        val joined = parseProfileDate(appointmentDate)
        return englishName.isNotBlank() && marathiName.isNotBlank() &&
            birth != null && joined != null &&
            !birth.isAfter(LocalDate.now()) && !joined.isAfter(LocalDate.now()) &&
            !joined.isBefore(birth) &&
            basic.toDoubleOrNull()?.let { it.isFinite() && it >= 0 } == true &&
            ta.toDoubleOrNull()?.let { it.isFinite() && it >= 0 } == true &&
            (payLevel.isBlank() || payLevel.trim().toIntOrNull()?.let { it in 1..33 } == true)
    }

    fun calculatorDefaults(spec: CalculatorSpec): Map<String, String> {
        val result = mutableMapOf<String, String>()
        spec.fields.forEach { field ->
            when (field.key) {
                "basic" -> result[field.key] = basic
                "ta" -> result[field.key] = ta
                "payLevel" -> if (payLevel.isNotBlank()) result[field.key] = payLevel.trim()
                "wa" -> result[field.key] = if (washingAllowanceApplicable) "230" else "0"
                "da" -> if (spec.id == 2 || spec.id == 6) result[field.key] = "63"
                "date" -> if (spec.id == 4 || spec.id == 14) result[field.key] = dateOfBirth
                "years" -> {
                    val start = parseProfileDate(appointmentDate)
                    if (start != null && !start.isAfter(LocalDate.now())) {
                        val completedHalfYears = completedQualifyingHalfYears(start, LocalDate.now())
                        result[field.key] = String.format(java.util.Locale.US, "%.1f", completedHalfYears / 2.0)
                    }
                }
            }
        }
        return result
    }
}

internal fun completedQualifyingHalfYears(start: LocalDate, end: LocalDate): Long {
    if (end.isBefore(start)) return 0L
    var periods = (ChronoUnit.MONTHS.between(start, end).coerceAtLeast(0) / 6L)
    while (!start.plusMonths((periods + 1L) * 6L).isAfter(end)) periods++
    while (start.plusMonths(periods * 6L).isAfter(end)) periods--
    return periods
}

private val profileDateFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)
private val latinToDevanagari = Transliterator.getInstance("Latin-Devanagari")

/** इंग्रजी नावाचे देवनागरी लिप्यंतरण; वापरकर्ता तयार झालेले नाव बदलू शकतो. */
internal fun transliterateEmployeeName(value: String): String =
    if (value.isBlank()) "" else latinToDevanagari.transliterate(value.trim())
private fun parseProfileDate(value: String): LocalDate? = runCatching { LocalDate.parse(value.trim(), profileDateFormatter) }.getOrNull()

internal fun loadEmployeeProfile(prefs: android.content.SharedPreferences) = EmployeeProfile(
    prefs.getString("employee_name_en", "").orEmpty(),
    prefs.getString("employee_name_mr", "").orEmpty(),
    prefs.getString("employee_dob", "").orEmpty(),
    prefs.getString("employee_appointment", "").orEmpty(),
    prefs.getString("employee_basic", "").orEmpty(),
    prefs.getString("employee_ta", "").orEmpty(),
    prefs.getBoolean("employee_wa", false),
    prefs.getString("employee_pay_level", "").orEmpty()
)

internal fun saveEmployeeProfile(prefs: android.content.SharedPreferences, profile: EmployeeProfile) {
    prefs.edit().putString("employee_name_en", profile.englishName)
        .putString("employee_name_mr", profile.marathiName)
        .putString("employee_dob", profile.dateOfBirth)
        .putString("employee_appointment", profile.appointmentDate)
        .putString("employee_basic", profile.basic)
        .putString("employee_ta", profile.ta)
        .putBoolean("employee_wa", profile.washingAllowanceApplicable)
        .putString("employee_pay_level", profile.payLevel.trim())
        .putBoolean("employee_profile_saved", true).apply()
}

@Composable
internal fun EmployeeProfileDialog(initial: EmployeeProfile, language: String, firstRun: Boolean, onSave: (EmployeeProfile) -> Unit, onDismiss: () -> Unit) {
    val mr = language == "mr"
    var en by remember(initial) { mutableStateOf(initial.englishName) }
    var mrName by remember(initial) { mutableStateOf(initial.marathiName) }
    var dob by remember(initial) { mutableStateOf(initial.dateOfBirth) }
    var appointment by remember(initial) { mutableStateOf(initial.appointmentDate) }
    var basic by remember(initial) { mutableStateOf(initial.basic) }
    var ta by remember(initial) { mutableStateOf(initial.ta) }
    var wa by remember(initial) { mutableStateOf(initial.washingAllowanceApplicable) }
    var payLevel by remember(initial) { mutableStateOf(initial.payLevel) }
    val profile = EmployeeProfile(en, mrName, dob, appointment, basic, ta, wa, payLevel)
    AlertDialog(
        onDismissRequest = { if (!firstRun) onDismiss() },
        title = { Text(if (mr) "कर्मचारी माहिती" else "Employee profile") },
        text = {
            Column(Modifier.fillMaxWidth().heightIn(max = 560.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (mr) "ही माहिती एकदाच भरा. संबंधित कॅल्क्युलेटरमध्ये ती आपोआप भरेल." else "Enter these details once. Relevant calculators will be prefilled.", style = MaterialTheme.typography.bodySmall)
                OutlinedTextField(en, { value -> en = value; mrName = transliterateEmployeeName(value) }, Modifier.fillMaxWidth(), label = { Text("Name (English)") }, singleLine = true)
                OutlinedTextField(mrName, { mrName = it }, Modifier.fillMaxWidth(), label = { Text("नाव (मराठी)") }, supportingText = { Text(if (mr) "इंग्रजी नावावरून आपोआप तयार होईल; तुम्ही बदलू शकता." else "Auto-filled from English name; you can edit it.") }, singleLine = true)
                OutlinedTextField(dob, { dob = it }, Modifier.fillMaxWidth(), label = { Text(if (mr) "जन्मतारीख" else "Date of birth") }, placeholder = { Text("DD/MM/YYYY") }, singleLine = true)
                OutlinedTextField(appointment, { appointment = it }, Modifier.fillMaxWidth(), label = { Text(if (mr) "नियुक्ती दिनांक" else "Date of appointment") }, placeholder = { Text("DD/MM/YYYY") }, singleLine = true)
                OutlinedTextField(basic, { basic = it }, Modifier.fillMaxWidth(), label = { Text(if (mr) "चालू महिन्याचे मूळ वेतन" else "Current month basic") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                OutlinedTextField(ta, { ta = it }, Modifier.fillMaxWidth(), label = { Text(if (mr) "चालू प्रवास भत्ता (TA)" else "Current TA") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                OutlinedTextField(payLevel, { payLevel = it }, Modifier.fillMaxWidth(), label = { Text(if (mr) "पे-लेव्हल (M-1 ते M-33, ऐच्छिक)" else "Pay level (M-1 to M-33, optional)") }, placeholder = { Text("12") }, supportingText = { Text(if (mr) "TA आणि वेतनवाढ कॅल्क्युलेटरसाठी आवश्यक." else "Used by TA and increment calculators.") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(Modifier.weight(1f)) {
                        Text(if (mr) "धुलाई भत्ता लागू आहे का?" else "Washing allowance applicable?")
                        Text(if (mr) "लागू असल्यास ₹२३०" else "₹230 when applicable", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
                        Text(if (wa) { if (mr) "होय" else "Yes" } else { if (mr) "नाही" else "No" }, style = MaterialTheme.typography.labelMedium)
                        Switch(checked = wa, onCheckedChange = { wa = it })
                    }
                }
                if (!profile.isValid()) Text(if (mr) "सर्व माहिती भरा. दिनांक DD/MM/YYYY स्वरूपात व रक्कम योग्य असावी." else "Complete all fields using DD/MM/YYYY dates and valid amounts.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = { Button(onClick = { onSave(profile) }, enabled = profile.isValid()) { Text(if (mr) "जतन करा" else "Save profile") } },
        dismissButton = { if (!firstRun) TextButton(onClick = onDismiss) { Text(if (mr) "रद्द करा" else "Cancel") } }
    )
}