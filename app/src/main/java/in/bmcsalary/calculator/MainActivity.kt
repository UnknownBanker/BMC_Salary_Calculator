package `in`.bmcsalary.calculator

import android.content.Intent
import android.os.Bundle
import android.os.Build
import android.view.View
import android.view.WindowInsets
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import `in`.bmcsalary.calculator.ui.theme.AppTheme
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle

private val AccentBlue = Color(0xFF356AE6)
private val SoftBlue = Color(0xFFEAF0FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AdMobConsentManager.requestConsentAndInitialize(this)
        setContent {
            val prefs = getSharedPreferences("app_preferences", MODE_PRIVATE)
            var language by remember { mutableStateOf(prefs.getString("language", "mr") ?: "mr") }
            var themeMode by remember { mutableStateOf(prefs.getString("theme", "system") ?: "system") }
            val dark = when (themeMode) {
                "light" -> false
                "dark" -> true
                else -> androidx.compose.foundation.isSystemInDarkTheme()
            }
            SideEffect {
                // Keep the Android status bar visible and match its icon contrast to the selected theme.
                window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN)
                window.statusBarColor = if (dark) android.graphics.Color.rgb(15, 23, 42)
                    else android.graphics.Color.rgb(248, 250, 252)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    window.insetsController?.show(WindowInsets.Type.statusBars())
                    window.insetsController?.setSystemBarsAppearance(
                        if (dark) 0 else android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                        android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                    )
                } else {
                    @Suppress("DEPRECATION")
                    run {
                        window.decorView.systemUiVisibility = if (dark) 0 else View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
                    }
                }
            }
            AppTheme(darkTheme = dark) {
                SalaryCalculatorApp(
                    language, themeMode,
                    { language = it; prefs.edit().putString("language", it).apply() },
                    { themeMode = it; prefs.edit().putString("theme", it).apply() },
                    profilePreferences = getSharedPreferences("employee_profile", MODE_PRIVATE)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SalaryCalculatorApp(
    language: String,
    themeMode: String,
    onLanguageChange: (String) -> Unit,
    onThemeChange: (String) -> Unit,
    profilePreferences: android.content.SharedPreferences
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var selected by remember { mutableStateOf<CalculatorSpec?>(null) }
    var tab by remember { mutableIntStateOf(0) }
    var previousTab by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<CalcResult?>(null) }
    val historyPreferences = remember(context) { context.getSharedPreferences("calc_history", 0) }
    var history by remember {
        mutableStateOf(CalculationHistory.decode(historyPreferences.getString("items", "").orEmpty()))
    }
    val mr = language == "mr"
    var employeeProfile by remember { mutableStateOf(loadEmployeeProfile(profilePreferences)) }
    var showProfileDialog by remember { mutableStateOf(!profilePreferences.getBoolean("employee_profile_saved", false)) }
    BackHandler(selected != null || tab == 2) {
        if (selected != null) {
            selected = null
            result = null
        } else {
            tab = previousTab
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(SoftBlue), contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.AccountBalanceWallet, null, tint = AccentBlue)
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            Text(
                                selected?.let { localizedCalculatorSpec(it, language).name }
                                    ?: if (tab == 0) if (mr) "वेतन कॅल्क्युलेटर" else "Salary Calculator"
                                    else if (tab == 1) if (mr) "गणना इतिहास" else "Calculation History"
                                    else if (mr) "सेटिंग्ज" else "Settings",
                                maxLines = 1,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            if (selected == null && tab == 0) {
                                Text(if (mr) "वेतन आणि आर्थिक गणना" else "Salary & finance tools", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                },
                navigationIcon = {
                    if (selected != null) {
                        IconButton(onClick = { selected = null; result = null }) {
                            Icon(Icons.Rounded.ArrowBack, if (mr) "मागे" else "Back")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp) {
                NavigationBarItem(selected = tab == 0 && selected == null, onClick = { tab = 0; selected = null }, icon = { Icon(Icons.Rounded.Calculate, null) }, label = { Text(if (mr) "कॅल्क्युलेटर" else "Calculators") })
                NavigationBarItem(selected = tab == 1 && selected == null, onClick = { tab = 1; selected = null }, icon = { Icon(Icons.Rounded.History, null) }, label = { Text(if (mr) "इतिहास" else "History") })
                NavigationBarItem(selected = tab == 2 && selected == null, onClick = { if (tab != 2) previousTab = tab; tab = 2; selected = null }, icon = { Icon(Icons.Rounded.MoreHoriz, null) }, label = { Text(if (mr) "अधिक" else "More") })
            }
        }
    ) { padding ->
        when {
            selected != null -> {
                CalculatorScreen(
                    spec = localizedCalculatorSpec(selected!!, language), language = language, result = result,
                    profile = employeeProfile,
                    onCalculate = { values ->
                        val calculationValues = employeeProfile.calculatorDefaults(selected!!).toMutableMap().apply { if (selected!!.id == 22) put("dob", employeeProfile.dateOfBirth); putAll(values) }
                        val attempt = runCatching { calculate(selected!!, calculationValues) }
                        val rawResult = attempt.getOrElse { error -> CalcResult(selected!!.name, listOf("सूचना" to (error.message ?: "इनपुट तपासा."))) }
                        result = localizedResult(rawResult, language)
                        if (attempt.isSuccess) {
                            val entry = rawResult.asText()
                            history = (listOf(entry) + history).take(30)
                            historyPreferences.edit().putString("items", CalculationHistory.encode(history)).apply()
                        }
                    },
                    onCopy = { result?.let { clipboard.setText(AnnotatedString(it.asText())) } },
                    onShare = {
                        result?.let {
                            val csv = buildString {
                                append("Field,Value\r\n")
                                it.lines.forEach { (label, value) ->
                                    fun quote(cell: String) = "\"" + cell.replace("\"", "\"\"") + "\""
                                    append(quote(label)).append(',').append(quote(value)).append("\r\n")
                                }
                            }
                            val exportDir = java.io.File(context.cacheDir, "shared_results").apply { mkdirs() }
                            val csvFile = java.io.File(exportDir, "salary_calculation.csv")
                            csvFile.writeText(csv, Charsets.UTF_8)
                            val csvUri = androidx.core.content.FileProvider.getUriForFile(
                                context, "${context.packageName}.fileprovider", csvFile
                            )
                            val send = Intent(Intent.ACTION_SEND).apply {
                                type = "text/csv"
                                putExtra(Intent.EXTRA_SUBJECT, it.title)
                                putExtra(Intent.EXTRA_STREAM, csvUri)
                                clipData = android.content.ClipData.newUri(context.contentResolver, "CSV result", csvUri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(send, if (mr) "CSV निकाल शेअर करा" else "Share CSV result"))
                        }
                    },
                    modifier = Modifier.padding(padding)
                )
            }
            tab == 0 -> HomeScreen(language, query, { query = it }, category, { category = it }, employeeProfile, { showProfileDialog = true }, { selected = it; result = null }, Modifier.padding(padding))
            tab == 2 -> MoreSettingsScreen(
                language = language,
                themeMode = themeMode,
                onLanguageChange = onLanguageChange,
                onThemeChange = onThemeChange,
                profile = employeeProfile,
                onEditProfile = { showProfileDialog = true },
                privacyOptionsRequired = AdMobRuntime.privacyOptionsRequired,
                onShowPrivacyOptions = { AdMobConsentManager.showPrivacyOptions(context) },
                modifier = Modifier.padding(padding)
            )
            else -> HistoryScreen(history, language, Modifier.padding(padding))
        }
    }
    if (showProfileDialog) {
        EmployeeProfileDialog(
            initial = employeeProfile,
            language = language,
            firstRun = !profilePreferences.getBoolean("employee_profile_saved", false),
            onSave = { updated ->
                saveEmployeeProfile(profilePreferences, updated)
                employeeProfile = updated
                showProfileDialog = false
            },
            onDismiss = { showProfileDialog = false }
        )
    }
}

@Composable
private fun HomeScreen(
    language: String, query: String, onQueryChange: (String) -> Unit,
    category: String, onCategoryChange: (String) -> Unit,
    profile: EmployeeProfile, onEditProfile: () -> Unit,
    onSelect: (CalculatorSpec) -> Unit, modifier: Modifier = Modifier
) {
    val mr = language == "mr"
    val categories = listOf(
        Triple("Salary", if (mr) "वेतन" else "Salary", Icons.Rounded.AccountBalanceWallet),
        Triple("Retirement", if (mr) "निवृत्ती" else "Retirement", Icons.Rounded.EventAvailable),
        Triple("Allowance", if (mr) "भत्ते" else "Allowances", Icons.Rounded.Payments),
        Triple("Tax", if (mr) "कर" else "Tax", Icons.Rounded.ReceiptLong),
        Triple("Pension", if (mr) "निवृत्तीवेतन" else "Pension", Icons.Rounded.Savings),
        Triple("Loan", if (mr) "कर्ज" else "Loan", Icons.Rounded.RequestQuote),
        Triple("Investment", if (mr) "गुंतवणूक" else "Investments", Icons.Rounded.TrendingUp),
        Triple("Utility", if (mr) "इतर" else "Other", Icons.Rounded.Calculate)
    )
    val filtered = calculatorCatalog.filter { original ->
        val shown = localizedCalculatorSpec(original, language)
        category.isNotBlank() && original.category == category && (shown.name.contains(query, true) || shown.description.contains(query, true))
    }.let { items ->
        if (category == "Salary" && query.isBlank()) {
            val salaryOrder = listOf(6, 15, 2, 3, 1)
            items.sortedBy { salaryOrder.indexOf(it.id).let { index -> if (index < 0) Int.MAX_VALUE else index } }
        } else items
    }
    
    LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 22.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    Modifier.fillMaxWidth().height(300.dp).padding(20.dp),
                    verticalArrangement = Arrangement.Top
                ) {
                    val dob = homeProfileDate(profile.dateOfBirth)
                    val age = dob?.let { Period.between(it, LocalDate.now()) }
                    val retirement = dob?.let { retirementDateForProfile(it) }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Icon(
                                Icons.Rounded.Badge,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(8.dp).size(22.dp)
                            )
                        }
                        Text(
                            if (mr) profile.marathiName else profile.englishName,
                            modifier = Modifier.weight(1f),
                            color = MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        ProfileInfoCell(
                            if (mr) "सध्याचे वय" else "CURRENT AGE",
                            age?.let { if (mr) "${it.years} वर्षे ${it.months} महिने" else "${it.years}y ${it.months}m" } ?: "—",
                            Modifier.weight(1f)
                        )
                        IconButton(onClick = onEditProfile) {
                            Icon(
                                Icons.Rounded.Edit,
                                contentDescription = if (mr) "माहिती बदला" else "Edit profile",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        ProfileInfoCell(
                            if (mr) "निवृत्ती दिनांक (वय ५८)" else "DATE OF RETIREMENT (AGE 58)",
                            retirement?.format(homeDateFormatter) ?: "—",
                            Modifier.weight(1f)
                        )
                        ProfileInfoCell(
                            if (mr) "जन्मतारीख" else "DATE OF BIRTH",
                            dob?.format(homeDateFormatter) ?: "—",
                            Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(Modifier.height(8.dp))
                    AdMobBanner(modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.weight(1f))
                }
            }
        }
        item {
            OutlinedTextField(
                value = query, onValueChange = onQueryChange, modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(if (mr) "कॅल्क्युलेटर शोधा..." else "Search calculators...") },
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                trailingIcon = { if (query.isNotEmpty()) IconButton(onClick = { onQueryChange("") }) { Icon(Icons.Rounded.Close, if (mr) "पुसून टाका" else "Clear") } },
                shape = RoundedCornerShape(17.dp), singleLine = true
            )
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (mr) "कॅटेगरी निवडा" else "Explore categories", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text(if (mr) "फिल्टर" else "FILTER", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                categories.chunked(2).forEach { rowItems ->
                    Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        rowItems.forEach { (key, label, icon) ->
                            val isSelected = category == key
                            Surface(
                                onClick = { onCategoryChange(if (isSelected) "" else key) },
                                modifier = Modifier.weight(1f), shape = RoundedCornerShape(17.dp),
                                color = if (isSelected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                                border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.35f) else MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(Modifier.padding(horizontal = 11.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(21.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(label, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                                }
                            }
                        }
                        if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
        if (category.isBlank()) {
            item {
                Surface(
                    Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                ) {
                    Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Rounded.Category, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(30.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(
                            if (mr) "कॅल्क्युलेटर पाहण्यासाठी आधी कॅटेगरी निवडा." else "Select a category to view its calculators.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        categories.firstOrNull { it.first == category }?.second ?: category,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.weight(1f))
                    Text("${filtered.size} ${if (mr) "उपलब्ध" else "available"}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            if (filtered.isEmpty()) {
                item {
                    Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surface) {
                        Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Rounded.SearchOff, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(30.dp))
                            Spacer(Modifier.height(8.dp))
                            Text(if (mr) "या कॅटेगरीत कॅल्क्युलेटर सापडला नाही." else "No calculator found in this category.")
                        }
                    }
                }
            } else {
                items(filtered, key = { it.id }) { spec -> CalculatorRow(spec, language, onSelect) }
            }
        }
    }
}


private val homeDateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
private val homeProfileDateParser = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)
private fun homeProfileDate(value: String): LocalDate? =
    runCatching { LocalDate.parse(value.trim(), homeProfileDateParser) }.getOrNull()

private fun retirementDateForProfile(dob: LocalDate): LocalDate {
    val birthdayAt58 = dob.plusYears(58)
    return if (dob.dayOfMonth == 1) birthdayAt58.withDayOfMonth(1).minusDays(1)
    else birthdayAt58.withDayOfMonth(birthdayAt58.lengthOfMonth())
}

@Composable
private fun ProfileInfoCell(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun CalculatorRow(spec: CalculatorSpec, language: String, onSelect: (CalculatorSpec) -> Unit) {
    val shown = localizedCalculatorSpec(spec, language)
    Surface(onClick = { onSelect(spec) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))) {
        Row(Modifier.padding(horizontal = 15.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(43.dp).clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Calculate, null, tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(shown.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(shown.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
            }
            Spacer(Modifier.width(7.dp))
            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun HistoryScreen(history: List<String>, language: String, modifier: Modifier = Modifier) {
    val mr = language == "mr"
    if (history.isEmpty()) {
        Box(modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(Modifier.size(64.dp).clip(CircleShape).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.History, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(30.dp))
                }
                Text(if (mr) "अजून कोणतीही गणना केलेली नाही." else "No calculations yet.", style = MaterialTheme.typography.titleMedium)
                Text(if (mr) "तुमचे गणनेचे निकाल येथे दिसतील." else "Your calculation results will appear here.", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            }
        }
    } else {
        LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(history) { entry ->
                Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(17.dp), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Text(localizedHistoryText(entry, language), Modifier.padding(16.dp), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun CalculatorScreen(
    spec: CalculatorSpec, language: String, result: CalcResult?,
    profile: EmployeeProfile,
    onCalculate: (Map<String, String>) -> Unit, onCopy: () -> Unit, onShare: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mr = language == "mr"
    val values = remember(spec.id, profile) {
        mutableStateMapOf<String, String>().apply {
            spec.fields.forEach {
                put(it.key, if (it.key == "fitment") "2.57"
                else if (it.key == "rate" && spec.id == 15) "3"
                else if (it.key == "resident") "1"
                else if (it.key == "retAge") "58"
                else if (it.key == "date" || it.key == "asOf") ""
                else "")
            }
            putAll(profile.calculatorDefaults(spec))
        }
    }
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(spec.category.uppercase(), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(spec.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                if (mr) "कर्मचारी: ${profile.marathiName}" else "Employee: ${profile.englishName}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f))) {
            Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Tune, null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(9.dp))
                    Text(if (mr) "माहिती भरा" else "Enter details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                spec.fields.forEach { field ->
                    OutlinedTextField(
                        value = values[field.key] ?: "", onValueChange = { values[field.key] = it },
                        label = { Text(field.label) },
                        placeholder = { Text(if (language == "en") {
                            if (spec.id == 4 && field.key == "date") "e.g. 15/06/1985" else if (spec.id == 14 && (field.key == "date" || field.key == "asOf")) "e.g. 25/12/1990" else if (field.key == "date" || field.key == "asOf") "e.g. 1985-06-15" else field.hint
                        } else {
                            if (spec.id == 4 && field.key == "date") "उदा. 15/06/1985" else if (spec.id == 14 && (field.key == "date" || field.key == "asOf")) "उदा. 25/12/1990" else if (field.key == "date" || field.key == "asOf") "उदा. 1985-06-15" else field.hint
                        }) },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = if (field.key == "date" || field.key == "asOf") KeyboardType.Text else KeyboardType.Decimal),
                        shape = RoundedCornerShape(14.dp), singleLine = true
                    )
                }
                Button(onClick = { onCalculate(values.toMap()) }, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(15.dp)) {
                    Icon(Icons.Rounded.Calculate, null); Spacer(Modifier.width(8.dp))
                    Text(if (mr) "गणना करा" else "Calculate", fontWeight = FontWeight.SemiBold)
                }
            }
        }
        if (result != null) {
            Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.24f))) {
                Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(36.dp).clip(RoundedCornerShape(11.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.CheckCircle, null, tint = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(Modifier.width(10.dp))
                        Text(if (mr) "गणनेचा निकाल" else "Calculation result", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    if (spec.id == 2) {
                        val valuesByComponent = linkedMapOf<String, MutableMap<String, String>>()
                        var daRate = ""
                        result.lines.forEach { (label, value) ->
                            if (label == "DA दर" || label.equals("DA rate", ignoreCase = true)) daRate = value
                            else {
                                val parts = label.split(" — ")
                                val rawComponent = parts.first()
                                val component = when (rawComponent) { "Dearness allowance" -> "DA"; "Travel allowance" -> "TA"; else -> rawComponent }
                                val column = when (parts.getOrNull(1)) {
                                    "नवीन", "New" -> "new"
                                    "वाढ", "Increase" -> "increase"
                                    else -> "current"
                                }
                                valuesByComponent.getOrPut(component) { mutableMapOf() }[column] = value
                            }
                        }
                        if (daRate.isNotBlank()) {
                            Text("DA दर: $daRate", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        }
                        Column(Modifier.horizontalScroll(rememberScrollState())) {
                            val tableWidth = 560.dp
                            Row(Modifier.width(tableWidth).background(MaterialTheme.colorScheme.secondaryContainer).padding(vertical = 10.dp)) {
                                listOf(if (mr) "घटक" else "Component", if (mr) "सध्याचे" else "Current", if (mr) "नवीन" else "New", if (mr) "वाढ" else "Increase").forEachIndexed { index, heading ->
                                    Text(heading, Modifier.weight(listOf(1.25f, 1f, 1f, 1f)[index]).padding(horizontal = 6.dp), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                }
                            }
                            valuesByComponent.forEach { (component, amounts) ->
                                Row(Modifier.width(tableWidth).padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(component, Modifier.weight(1.25f).padding(horizontal = 6.dp), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                    listOf("current", "new", "increase").forEach { key ->
                                        Text(amounts[key] ?: "—", Modifier.weight(1f).padding(horizontal = 6.dp), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
                            }
                        }
                        result.lines.filter { it.first.contains("एकूण वेतन") || it.first.contains("एकूण वेतनवाढ") || it.first.contains("gross salary", true) || it.first.contains("Total salary increase", true) }.forEach { (label, value) ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(value, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                        }
                    } else if (spec.id == 1) {
                        val summary = result.lines.take(6)
                        val periodGroups = result.lines.drop(9).filter { it.first.startsWith("कालखंड") }.groupBy { it.first.substringBefore(" – ") }
                        var expandedPeriod by remember(result) { mutableStateOf("कालखंड 1") }

                        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                            Text("मुख्य सारांश", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            summary.forEachIndexed { index, (label, value) ->
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (index == 5) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                ) {
                                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Text(label, style = MaterialTheme.typography.labelMedium, color = if (index == 5) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(value, style = if (index == 5) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = if (index == 5) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                        Text("गणनेची माहिती", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        result.lines.drop(6).take(3).forEach { (label, value) ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(value, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                        HorizontalDivider()
                        Text("कालखंडनिहाय थकबाकी", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        periodGroups.forEach { (periodKey, entries) ->
                            val periodTitle = entries.firstOrNull()?.first?.substringAfter(" – ") ?: periodKey
                            val monthly = entries.firstOrNull { it.first.endsWith("मासिक एकूण फरक") }?.second.orEmpty()
                            val arrear = entries.firstOrNull { it.first.endsWith("सहा महिन्यांची थकबाकी") }?.second.orEmpty()
                            Surface(
                                modifier = Modifier.fillMaxWidth().clickable { expandedPeriod = if (expandedPeriod == periodKey) "" else periodKey },
                                shape = RoundedCornerShape(15.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(periodKey, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                            Text(periodTitle, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                        }
                                        Icon(if (expandedPeriod == periodKey) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
                                    }
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Column {
                                            Text("मासिक फरक", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            Text(monthly, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        }
                                        Column(horizontalAlignment = Alignment.End) {
                                            Text("६ महिन्यांची थकबाकी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            Text(arrear, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                    if (expandedPeriod == periodKey) {
                                        HorizontalDivider()
                                        entries.forEach { (label, value) ->
                                            val detailLabel = label.substringAfter(" – ").substringAfter(" – ")
                                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                                Text(detailLabel, Modifier.weight(1.2f), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                                Text(value, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        result.lines.takeLast(2).forEach { (label, value) ->
                            Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)) {
                                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                    Text(value, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    } else {
                        result.lines.forEachIndexed { index, (label, value) ->
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(value, style = if (index == 0) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                            if (index != result.lines.lastIndex) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = onCopy, modifier = Modifier.weight(1f), shape = RoundedCornerShape(13.dp)) {
                            Icon(Icons.Rounded.ContentCopy, null); Spacer(Modifier.width(6.dp)); Text(if (mr) "कॉपी" else "Copy")
                        }
                        Button(onClick = onShare, modifier = Modifier.weight(1f), shape = RoundedCornerShape(13.dp)) {
                            Icon(Icons.Rounded.Share, null); Spacer(Modifier.width(6.dp)); Text(if (mr) "शेअर" else "Share")
                        }
                    }
                }
            }
        }
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)) {
            Row(Modifier.padding(13.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Rounded.Info, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 1.dp).size(18.dp))
                Spacer(Modifier.width(9.dp))
                Text(
                    if (mr) "हा प्राथमिक अंदाज आहे. अधिकृत वेतननियम, पात्रता, शासन निर्णय आणि लागू कालावधी तपासूनच अंतिम रक्कम निश्चित करा."
                    else "This is an indicative estimate. Verify official pay rules, eligibility, government resolutions and applicable periods before relying on the result.",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(18.dp))
    }
}
