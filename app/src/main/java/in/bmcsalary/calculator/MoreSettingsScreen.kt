package `in`.bmcsalary.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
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
    modifier: Modifier = Modifier
) {
    val mr = language == "mr"
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text(if (mr) "सेटिंग्ज" else "Settings", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(22.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.Language, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(12.dp))
            Text(if (mr) "भाषा" else "Language", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(10.dp))
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            SegmentedButton(selected = language == "mr", onClick = { onLanguageChange("mr") }, shape = SegmentedButtonDefaults.itemShape(0)) { Text("मराठी") }
            SegmentedButton(selected = language == "en", onClick = { onLanguageChange("en") }, shape = SegmentedButtonDefaults.itemShape(1)) { Text("English") }
        }
        Spacer(Modifier.height(28.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.SettingsBrightness, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(12.dp))
            Text(if (mr) "थीम" else "Theme", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(10.dp))
        ThemeOption("light", if (mr) "लाईट" else "Light", Icons.Rounded.LightMode, themeMode, onThemeChange)
        ThemeOption("dark", if (mr) "डार्क" else "Dark", Icons.Rounded.DarkMode, themeMode, onThemeChange)
        ThemeOption("system", if (mr) "सिस्टमप्रमाणे" else "System Default", Icons.Rounded.SettingsBrightness, themeMode, onThemeChange)
    }
}

@Composable
private fun ThemeOption(
    value: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: String,
    onSelect: (String) -> Unit
) {
    Surface(
        onClick = { onSelect(value) },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        shape = MaterialTheme.shapes.large,
        color = if (selected == value) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            Text(label, Modifier.weight(1f))
            RadioButton(selected = selected == value, onClick = { onSelect(value) })
        }
    }
}
