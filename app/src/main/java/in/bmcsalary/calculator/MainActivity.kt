package `in`.bmcsalary.calculator

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import `in`.bmcsalary.calculator.ui.theme.AppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { val prefs = getSharedPreferences("app_preferences", MODE_PRIVATE); var language by remember { mutableStateOf(prefs.getString("language", "mr") ?: "mr") }; var themeMode by remember { mutableStateOf(prefs.getString("theme", "system") ?: "system") }; val dark = when(themeMode) { "light" -> false; "dark" -> true; else -> androidx.compose.foundation.isSystemInDarkTheme() }; AppTheme(darkTheme = dark) { SalaryCalculatorApp(language, themeMode, { language = it; prefs.edit().putString("language", it).apply() }, { themeMode = it; prefs.edit().putString("theme", it).apply() }) } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SalaryCalculatorApp(language: String, themeMode: String, onLanguageChange: (String) -> Unit, onThemeChange: (String) -> Unit) {
    val context= LocalContext.current
    val clipboard= LocalClipboardManager.current
    var selected by remember { mutableStateOf<CalculatorSpec?>(null) }
    var tab by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("सर्व") }
    var result by remember { mutableStateOf<CalcResult?>(null) }
    val historyPreferences = remember(context) { context.getSharedPreferences("calc_history", 0) }
    var history by remember {
        mutableStateOf(CalculationHistory.decode(historyPreferences.getString("items", "").orEmpty()))
    }
    val categories=listOf("सर्व","Salary","Retirement","Allowance","Pension","Tax","Utility","Loan")
    BackHandler(selected!=null) { selected=null; result=null }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(selected?.let { localizedCalculatorSpec(it, language).name } ?: if(tab==0) (if(language=="mr") "वेतन कॅल्क्युलेटर" else "Salary Calculator") else if(tab==1) (if(language=="mr") "गणना इतिहास" else "Calculation History") else (if(language=="mr") "अधिक" else "More"), maxLines=1) },
                navigationIcon = { if(selected!=null) IconButton(onClick={selected=null;result=null}) { Icon(Icons.Rounded.ArrowBack,if(language=="mr") "मागे" else "Back") } }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected=tab==0,onClick={tab=0;selected=null},icon={Icon(Icons.Rounded.Calculate,null)},label={Text(if(language=="mr") "कॅल्क्युलेटर" else "Calculators")})
                NavigationBarItem(selected=tab==1,onClick={tab=1;selected=null},icon={Icon(Icons.Rounded.History,null)},label={Text(if(language=="mr") "इतिहास" else "History")})
                NavigationBarItem(selected=tab==2,onClick={tab=2;selected=null},icon={Icon(Icons.Rounded.MoreHoriz,null)},label={Text(if(language=="mr") "अधिक" else "More")})
            }
        }
    ) { padding ->
        if(selected!=null) {
            CalculatorScreen(
                spec=localizedCalculatorSpec(selected!!, language), language=language, result=result,
                onCalculate={ values ->
                    val attempt=runCatching { calculate(selected!!,values) }
                    val rawResult=attempt.getOrElse { error ->
                        CalcResult(selected!!.name, listOf("सूचना" to (error.message ?: "इनपुट तपासा.")))
                    }
                    val computed=localizedResult(rawResult, language)
                    result=computed
                    if (attempt.isSuccess) {
                        val entry=rawResult.asText()
                        history=(listOf(entry)+history).take(30)
                        historyPreferences.edit().putString("items", CalculationHistory.encode(history)).apply()
                    }
                },
                onCopy={ result?.let { clipboard.setText(AnnotatedString(it.asText())) } },
                onShare={ result?.let {
                    val send=Intent(Intent.ACTION_SEND).apply { type="text/plain"; putExtra(Intent.EXTRA_TEXT,it.asText()) }
                    context.startActivity(Intent.createChooser(send,if(language=="mr") "निकाल शेअर करा" else "Share result"))
                } },
                modifier=Modifier.padding(padding)
            )
        } else if(tab==0) {
            Column(Modifier.fillMaxSize().padding(padding)) {
                OutlinedTextField(
                    value=query,onValueChange={query=it},modifier=Modifier.fillMaxWidth().padding(horizontal=16.dp, vertical=10.dp),
                    placeholder={Text(if(language=="mr") "कॅल्क्युलेटर शोधा" else "Search calculators")},leadingIcon={Icon(Icons.Rounded.Search,null)},singleLine=true
                )
                androidx.compose.foundation.lazy.LazyRow(
                    contentPadding=PaddingValues(horizontal=16.dp),horizontalArrangement=Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { item ->
                        FilterChip(selected=category==item,onClick={category=item},label={Text(if(language=="mr") (mapOf("Salary" to "वेतन", "Retirement" to "निवृत्ती", "Allowance" to "भत्ते", "Pension" to "निवृत्तीवेतन", "Tax" to "कर", "Utility" to "इतर", "Loan" to "कर्ज")[item] ?: item) else if(item=="सर्व") "All" else item)})
                    }
                }
                Text("${calculatorCatalog.size} ${if(language=="mr") "कॅल्क्युलेटर" else "calculators"}",style=MaterialTheme.typography.titleMedium,modifier=Modifier.padding(horizontal=20.dp,vertical=12.dp))
                LazyColumn(contentPadding=PaddingValues(start=16.dp,end=16.dp,bottom=20.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
                    val filtered=calculatorCatalog.filter { original ->
                        val shown = localizedCalculatorSpec(original, language)
                        (category=="सर्व" || original.category==category) &&
                        (shown.name.contains(query,true) || shown.description.contains(query,true))
                    }
                    items(filtered,key={it.id}) { spec ->
                        ElevatedCard(onClick={selected=spec;result=null},modifier=Modifier.fillMaxWidth()) {
                            Row(Modifier.padding(horizontal=16.dp,vertical=15.dp),verticalAlignment=Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(localizedCalculatorSpec(spec, language).name,style=MaterialTheme.typography.titleSmall)
                                    Spacer(Modifier.height(4.dp))
                                    Text(localizedCalculatorSpec(spec, language).description,style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text("›",style=MaterialTheme.typography.headlineMedium,color=MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        } else if(tab==2) {
            MoreSettingsScreen(language, themeMode, onLanguageChange, onThemeChange, Modifier.padding(padding))
        } else {
            if(history.isEmpty()) {
                Box(Modifier.fillMaxSize().padding(padding),contentAlignment=Alignment.Center) {
                    Text(if(language=="mr") "अजून कोणतीही गणना केलेली नाही." else "No calculations yet.",color=MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                LazyColumn(Modifier.fillMaxSize().padding(padding),contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
                    items(history) { entry ->
                        ElevatedCard(Modifier.fillMaxWidth()) {
                            Text(localizedHistoryText(entry, language),Modifier.padding(16.dp),style=MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalculatorScreen(
    spec: CalculatorSpec,
    language: String,
    result: CalcResult?,
    onCalculate:(Map<String,String>)->Unit,
    onCopy:()->Unit,
    onShare:()->Unit,
    modifier:Modifier=Modifier
) {
    val values= remember(spec.id) { mutableStateMapOf<String,String>().apply { spec.fields.forEach { put(it.key, if(it.key=="fitment") "2.10" else if(it.key=="basic" && spec.id==11) "29200" else if(it.key=="da" && spec.id==10) "60" else if(it.key=="da" && spec.id==20) "53" else if(it.key=="da" && spec.id==2) "63" else if(it.key=="da" && spec.id==13) "53" else if(it.key=="rate" && spec.id==3) "3" else if(it.key=="retAge") "58" else if(it.key=="date" || it.key=="asOf") "" else "0") } } }
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal=18.dp, vertical=12.dp)) {
        Text(spec.category.uppercase(),style=MaterialTheme.typography.labelMedium,color=MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(5.dp))
        Text(spec.description,style=MaterialTheme.typography.bodyMedium,color=MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(18.dp))
        spec.fields.forEach { field ->
            OutlinedTextField(
                value=values[field.key] ?: "",
                onValueChange={values[field.key]=it;},
                label={Text(field.label)},
                placeholder={Text(if(language=="en") { if(spec.id==5 && field.key=="date") "e.g. 15/06/1985" else if(field.key=="date" || field.key=="asOf") "e.g. 1985-06-15" else field.hint } else { if(spec.id==5 && field.key=="date") "उदा. 15/06/1985" else if(field.key=="date" || field.key=="asOf") "उदा. 1985-06-15" else field.hint })},
                modifier=Modifier.fillMaxWidth().padding(bottom=12.dp),
                keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType=if(field.key=="date" || field.key=="asOf") KeyboardType.Text else KeyboardType.Decimal
                ),
                singleLine=true
            )
        }
        Button(onClick={onCalculate(values.toMap())},modifier=Modifier.fillMaxWidth().height(52.dp)) { Text(if(language=="mr") "गणना करा" else "Calculate") }
        if(result!=null) {
            Spacer(Modifier.height(20.dp))
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp)) {
                    Text(if(language=="mr") "गणनेचा निकाल" else "Calculation Result",style=MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(12.dp))
                    result.lines.forEach { (label,value) ->
                        Row(Modifier.fillMaxWidth().padding(vertical=7.dp),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically) {
                            Text(label,Modifier.weight(1f),style=MaterialTheme.typography.bodyMedium)
                            Text(value,style=MaterialTheme.typography.titleSmall,color=MaterialTheme.colorScheme.primary)
                        }
                        HorizontalDivider()
                    }
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick=onCopy,modifier=Modifier.weight(1f)) { Icon(Icons.Rounded.ContentCopy,null); Spacer(Modifier.width(6.dp)); Text(if(language=="mr") "कॉपी" else "Copy") }
                        OutlinedButton(onClick=onShare,modifier=Modifier.weight(1f)) { Icon(Icons.Rounded.Share,null); Spacer(Modifier.width(6.dp)); Text(if(language=="mr") "शेअर" else "Share") }
                    }
                }
            }
        }
        Spacer(Modifier.height(30.dp))
        Text(if(language=="mr") "टीप: हा प्राथमिक अंदाज आहे. अधिकृत वेतननियम, पात्रता, शासन निर्णय आणि लागू कालावधी तपासूनच अंतिम दावा/वेतन निश्चित करा." else "Note: This is an indicative estimate. Verify official pay rules, eligibility, government resolutions and applicable periods before relying on the result.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
