package pl.merito.storchylo.autocare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pl.merito.storchylo.autocare.data.entity.Car
import pl.merito.storchylo.autocare.ui.components.AutoCareCard
import pl.merito.storchylo.autocare.ui.viewmodel.CarViewModel

@Composable
fun MyCarScreen(
    carViewModel: CarViewModel
) {
    val cars by carViewModel.cars.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text(
                    text = "MÓJ GARAŻ",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Mój samochód",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Twoje pojazdy zapisane w AutoCare.",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Button(
                onClick = { showAddDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Dodaj samochód")
            }
        }

        if (cars.isEmpty()) {
            item {
                AutoCareCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp)
                    ) {
                        Text(
                            text = "Brak zapisanych samochodów",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Dodaj swój pierwszy samochód, aby rozpocząć korzystanie z AutoCare.",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(
                items = cars,
                key = { car -> car.id }
            ) { car ->
                CarInformationCard(car)
            }
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    if (showAddDialog) {
        AddCarDialog(
            onDismiss = { showAddDialog = false },
            onSave = { car ->
                carViewModel.addCar(car)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun AddCarDialog(
    onDismiss: () -> Unit,
    onSave: (Car) -> Unit
) {
    var brand by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var engine by remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf("") }
    var bodyType by remember { mutableStateOf("") }
    var transmission by remember { mutableStateOf("") }
    var vin by remember { mutableStateOf("") }
    var registrationNumber by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Dodaj samochód")
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = brand,
                    onValueChange = {
                        brand = it
                        errorMessage = null
                    },
                    label = { Text("Marka *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = model,
                    onValueChange = {
                        model = it
                        errorMessage = null
                    },
                    label = { Text("Model *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = year,
                    onValueChange = { year = it },
                    label = { Text("Rok produkcji") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = engine,
                    onValueChange = { engine = it },
                    label = { Text("Silnik") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = fuelType,
                    onValueChange = { fuelType = it },
                    label = { Text("Rodzaj paliwa") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = bodyType,
                    onValueChange = { bodyType = it },
                    label = { Text("Nadwozie") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = transmission,
                    onValueChange = { transmission = it },
                    label = { Text("Skrzynia biegów") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = vin,
                    onValueChange = { vin = it },
                    label = { Text("Numer VIN") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = registrationNumber,
                    onValueChange = { registrationNumber = it },
                    label = { Text("Numer rejestracyjny") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                errorMessage?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 13.sp
                    )
                }

                Text(
                    text = "* Pola wymagane",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val productionYear = if (year.isBlank()) {
                        null
                    } else {
                        year.toIntOrNull()
                    }

                    when {
                        brand.isBlank() || model.isBlank() -> {
                            errorMessage = "Marka i model są wymagane."
                        }

                        year.isNotBlank() && productionYear == null -> {
                            errorMessage = "Rok produkcji musi być liczbą."
                        }

                        productionYear != null &&
                                productionYear !in 1886..2100 -> {
                            errorMessage = "Podaj prawidłowy rok produkcji."
                        }

                        vin.isNotBlank() && vin.length != 17 -> {
                            errorMessage = "Numer VIN musi mieć 17 znaków."
                        }

                        else -> {
                            onSave(
                                Car(
                                    brand = brand.trim(),
                                    model = model.trim(),
                                    productionYear = productionYear,
                                    engine = engine.trim().ifBlank { null },
                                    fuelType = fuelType.trim().ifBlank { null },
                                    bodyType = bodyType.trim().ifBlank { null },
                                    transmission = transmission.trim().ifBlank { null },
                                    vin = vin.trim().ifBlank { null },
                                    registrationNumber = registrationNumber.trim().ifBlank { null }
                                )
                            )
                        }
                    }
                }
            ) {
                Text("Zapisz")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Anuluj")
            }
        }
    )
}

@Composable
private fun CarInformationCard(car: Car) {
    AutoCareCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Text(
                text = "${car.brand} ${car.model}",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = listOfNotNull(
                    car.productionYear?.toString(),
                    car.engine
                ).joinToString(" • "),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            InformationRow("Paliwo", car.fuelType ?: "Nie podano")
            InformationRow("Nadwozie", car.bodyType ?: "Nie podano")
            InformationRow("Skrzynia biegów", car.transmission ?: "Nie podano")
            InformationRow("VIN", car.vin ?: "Nie podano")
            InformationRow(
                "Numer rejestracyjny",
                car.registrationNumber ?: "Nie podano"
            )
        }
    }
}

@Composable
private fun InformationRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}