package `in`.bmcsalary.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import `in`.bmcsalary.calculator.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppTheme { SalaryHomeScreen() } }
    }
}

private val calculatorNames = listOf(
    "8th Pay Salary & Arrear Calculator", "BMC Salary Calculator – 63% DA",
    "Increment Calculator – July 2026", "8th Pay Salary Calculator",
    "Retirement Date Calculator", "7th CPC LTA Calculator",
    "7th CPC Salary Calculator", "Retirement Benefit Calculator 2026",
    "7th Pay Arrear Calculator", "UPS Lumpsum Amount Calculator",
    "BMC Teacher Salary Calculator", "TA and CEA Calculator",
    "BMC Pensioners DA Calculator", "Old vs New Tax Calculator",
    "DA with & without Commutation", "HPL & EL Encashment Calculator",
    "Age Calculator", "UDT Deduction Calculator", "4% Subsidy Calculator",
    "BMC ANM Staff Nurse Salary", "Income Tax Calculator",
    "New Tax Regime Calculator"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SalaryHomeScreen() {
    var query by remember { mutableStateOf("") }
    val filtered = calculatorNames.filter { it.contains(query, ignoreCase = true) }
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Rounded.Calculate, null) }, label = { Text("Calculators") })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Rounded.History, null) }, label = { Text("History") })
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Salary tools", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(6.dp))
                Text("All your pay, pension and tax calculations in one place.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(20.dp))
                OutlinedTextField(
                    value = query, onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search calculators") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true
                )
            }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("22 calculators", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Text("Quick access to salary, retirement and tax tools", color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                }
            }
            items(filtered) { name ->
                ElevatedCard(onClick = { /* Calculator screens are added in the next implementation stage. */ }, modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(name, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                        Text("›", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
