package de.sprenger.motorcyclegarage.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import de.sprenger.motorcyclegarage.data.model.Manufacturer
import de.sprenger.motorcyclegarage.data.model.Motorcycle
import de.sprenger.motorcyclegarage.data.model.MotorcycleModel
import de.sprenger.motorcyclegarage.data.model.MotorcycleType
import de.sprenger.motorcyclegarage.data.viewmodel.MotorcycleViewModel
import java.time.LocalDate


@Composable
fun MotorcycleListView(viewModel: MotorcycleViewModel) {
    val motorcycleList by viewModel.motorcycleList.collectAsState(initial = emptyList())
    val openInfoBox = remember { mutableStateOf(false) }
    val selectedMotorcycle = remember { mutableIntStateOf(0) }

    LazyColumn {
        motorcycleList.forEach{ motorcycle ->
            item {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            openInfoBox.value = true
                            selectedMotorcycle.intValue = motorcycle.id
                        }
                ) {
                    if (openInfoBox.value){
                        if (selectedMotorcycle.intValue == motorcycle.id){
                            ShowInfoDialog(motorcycle, openInfoBox)
                        }
                    }else{
                        Text(
                            modifier = Modifier.align(Alignment.CenterStart),
                            text = motorcycle.manufacturer.name + " " +
                                    motorcycle.model.name + " "
                        )
                        IconButton(
                            modifier = Modifier.align(Alignment.CenterEnd),
                            onClick = { viewModel.deleteMotorcycle(motorcycle) })
                        {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = Color.Black,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun AddMotorcycleDialog(viewModel: MotorcycleViewModel, openDialog: MutableState<Boolean>){
    val expandedManufacturer = remember { mutableStateOf(false) }
    val expandedModel = remember { mutableStateOf(false) }
    val expandedType = remember { mutableStateOf(false) }

    val manufacturer = remember { mutableStateOf(Manufacturer.YAMAHA.name) }
    val motorcycleModel = remember { mutableStateOf(MotorcycleModel.MT_09.name) }
    val motorcycleType = remember { mutableStateOf(MotorcycleType.SPORT.name) }
    val power = remember { mutableStateOf("") }
    val constructionyear = remember { mutableStateOf("") }

    val manufacturerItems = Manufacturer.entries.toTypedArray()
    val modelItems = MotorcycleModel.entries.toTypedArray()
    val typeItems = MotorcycleType.entries.toTypedArray()

    val motorcycle = Motorcycle()

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(Color.LightGray)
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Text(text = "Add Motorcycle")
            Spacer(modifier = Modifier.height(8.dp))
            Text("Please enter the details of the motorcycle")

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    expandedManufacturer.value = true
                }
            ) {
                Text(text = manufacturer.value)
                DropdownMenu(
                    expanded = expandedManufacturer.value,
                    onDismissRequest = { expandedManufacturer.value = false }
                ) {
                    manufacturerItems.forEach {
                        DropdownMenuItem( text = {Text(" ${it.name}")}, onClick = {
                            manufacturer.value = it.name
                            expandedManufacturer.value = false
                        })
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    expandedModel.value = true
                }
            ) {
                Text(text = motorcycleModel.value)
                DropdownMenu(
                    expanded = expandedModel.value,
                    onDismissRequest = { expandedModel.value = false }
                ) {
                    modelItems.forEach {
                        DropdownMenuItem( text = {Text(" ${it.name}")}, onClick = {
                            motorcycleModel.value = it.name
                            expandedModel.value = false
                        })
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    expandedType.value = true
                }
            ) {
                Text(text = motorcycleType.value)
                DropdownMenu(
                    expanded = expandedType.value,
                    onDismissRequest = { expandedType.value = false }
                ) {
                    typeItems.forEach {
                        DropdownMenuItem( text = {Text(" ${it.name}")}, onClick = {
                            motorcycleType.value = it.name
                            expandedType.value = false
                        })
                    }
                }
            }

            OutlinedTextField(
                value = power.value,
                onValueChange = {
                    power.value = it
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                label = { Text("Power")}
            )
            OutlinedTextField(
                value = constructionyear.value,
                onValueChange = {
                    constructionyear.value = it
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                label = { Text("Construction Year")}
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = {
                motorcycle.manufacturer = Manufacturer.valueOf(manufacturer.value)
                motorcycle.model = MotorcycleModel.valueOf(motorcycleModel.value)
                motorcycle.type = MotorcycleType.valueOf(motorcycleType.value)
                motorcycle.power =
                    if (power.value.isDigitsOnly() && power.value.isNotEmpty())
                        power.value.toInt()
                    else
                        0
                motorcycle.constructionyear =
                    if (constructionyear.value.isDigitsOnly() && constructionyear.value.isNotEmpty())
                        constructionyear.value.toInt()
                    else
                        0
                viewModel.addMotorcycle(motorcycle)
                openDialog.value = false
            }) { Text("Add Motorcycle") }
        }
    }
}

@Composable
fun ShowInfoDialog(motorcycle: Motorcycle, openInfoBox: MutableState<Boolean>){
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(Color.LightGray)
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Text(text = "Motorcycle Info")
            Spacer(modifier = Modifier.height(8.dp))
            Text("Manufacturer:\t ${motorcycle.manufacturer.name} " +
                    "\nModel:\t ${motorcycle.model.name} " +
                    "\nPower:\t ${motorcycle.power} ps" +
                    "\nType:\t ${motorcycle.type.name} " +
                    "\nConstruction-Year:\t ${motorcycle.constructionyear}" +
                    "\nage:\t " + (LocalDate.now().year - motorcycle.constructionyear)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = { openInfoBox.value = false }
            ) {
                Text("Close")
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: MotorcycleViewModel) {
    MaterialTheme {
        Column (
            Modifier.padding(start = 16.dp, end = 16.dp)
        ) {
            val openDialog = remember { mutableStateOf(false) }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp)
                    .padding(bottom = 8.dp),
                onClick = { openDialog.value = true })
            {
                Text("Add Motorcycle")
            }

            if (openDialog.value) {
                AddMotorcycleDialog(viewModel, openDialog)
            }else{
                MotorcycleListView(viewModel)
            }
        }
    }
}
