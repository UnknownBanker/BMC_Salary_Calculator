package `in`.bmcsalary.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.SettingsBrightness
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun MoreSettingsScreen(
    language: String,
    themeMode: String,
    onLanguageChange: (String) -> Unit,
    onThemeChange: (String) -> Unit,
    profile: EmployeeProfile,
    onEditProfile: () -> Unit,
    privacyOptionsRequired: Boolean,
    onShowPrivacyOptions: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mr = language == "mr"
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), color = MaterialTheme.colorScheme.surface) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(if (mr) "अॅपची मांडणी" else "App preferences", style = MaterialTheme.typography.titleLarge)
                Text(if (mr) "भाषा आणि दिसण्याची पद्धत निवडा." else "Choose your language and appearance.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Surface(
            onClick = onEditProfile,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(if (mr) "कर्मचारी माहिती" else "Employee profile", style = MaterialTheme.typography.titleMedium)
                val profileSummary = listOf(profile.englishName, profile.basic.takeIf { it.isNotBlank() }?.let { "₹$it" }.orEmpty()).filter { it.isNotBlank() }.joinToString(" • ")
                Text(profileSummary.ifBlank { if (mr) "माहिती भरा" else "Set up your details" }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(if (mr) "माहिती संपादित करण्यासाठी येथे टॅप करा" else "Tap to view or edit saved details", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
        }
        if (privacyOptionsRequired) {
            Surface(
                onClick = onShowPrivacyOptions,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(if (mr) "गोपनीयता पर्याय" else "Privacy options", style = MaterialTheme.typography.titleMedium)
                        Text(if (mr) "जाहिरात संमती व्यवस्थापित करा" else "Manage ad privacy choices", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
            Column(Modifier.padding(17.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Language, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(if (mr) "भाषा" else "Language", style = MaterialTheme.typography.titleMedium)
                        Text(if (mr) "अॅपची भाषा बदला" else "Set the app language", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Spacer(Modifier.height(14.dp))
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    SegmentedButton(selected = language == "mr", onClick = { onLanguageChange("mr") }, shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)) { Text("मराठी") }
                    SegmentedButton(selected = language == "en", onClick = { onLanguageChange("en") }, shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)) { Text("English") }
                }
            }
        }
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
            Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.SettingsBrightness, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(if (mr) "थीम" else "Appearance", style = MaterialTheme.typography.titleMedium)
                        Text(if (mr) "अॅपचा रंगरूप निवडा" else "Choose how the app looks", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                ThemeOption("light", if (mr) "लाईट" else "Light", if (mr) "उजळ पार्श्वभूमी" else "Bright appearance", Icons.Rounded.LightMode, themeMode, onThemeChange)
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                ThemeOption("dark", if (mr) "डार्क" else "Dark", if (mr) "गडद पार्श्वभूमी" else "Dark appearance", Icons.Rounded.DarkMode, themeMode, onThemeChange)
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                ThemeOption("system", if (mr) "सिस्टमप्रमाणे" else "System default", if (mr) "फोनच्या थीमनुसार" else "Follow device setting", Icons.Rounded.SettingsBrightness, themeMode, onThemeChange)
            }
        }
    }
}

@Composable
private fun ThemeOption(
    value: String,
    label: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: String,
    onSelect: (String) -> Unit
) {
    Surface(
        onClick = { onSelect(value) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = if (selected == value) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface
    ) {
        Row(Modifier.padding(horizontal = 11.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(label, style = MaterialTheme.typography.bodyLarge)
                Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            RadioButton(selected = selected == value, onClick = { onSelect(value) })
        }
    }
}
