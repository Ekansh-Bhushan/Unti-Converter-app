package eu.ekansh.unitconvertor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import eu.ekansh.unitconvertor.ui.theme.UnitConvertorTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UnitConvertorTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    UnitConvert()
                }
            }
        }
    }
}

@Composable
fun UnitConvert(){

    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }
    var inputUnit by remember { mutableStateOf("Centimeter") }
    var outputUnit by remember { mutableStateOf("Meter") }
    var inputExpaneded by remember { mutableStateOf(false) }
    var outputExpaneded by remember { mutableStateOf(false) }
    val iconversionFactor =  remember { mutableStateOf(0.01)}
    val oconversionFactor =  remember { mutableStateOf(1.00)}

    fun Convertor(){
        // ?: elvise operator
        val inputValueDouble = inputValue.toDoubleOrNull() ?: 0.00
        val result = (inputValueDouble * iconversionFactor.value * 100.0 / oconversionFactor.value).roundToInt() / 100.00
        outputValue = result.toString()
    }

    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Unit Convertor",style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = inputValue, onValueChange = {
            inputValue = it
            Convertor()
        }, label = { Text(text = "Enter the value")})
        Spacer(modifier = Modifier.height(16.dp))
        Row (

        ){

            //Input Box
            Box{
                Button(onClick = { inputExpaneded = true }) {
                    Text(inputUnit)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Arrow Down")
                }
                DropdownMenu(expanded = inputExpaneded, onDismissRequest = {inputExpaneded = false }) {
                    DropdownMenuItem(
                        text = { Text(text = "Centimeter") },
                        onClick = {
                            inputUnit = "Centimeter"
                            inputExpaneded = false
                            iconversionFactor.value = 0.01
                            Convertor()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Meter") },
                        onClick = {
                            inputUnit = "Meter"
                            inputExpaneded = false
                            iconversionFactor.value = 1.00
                            Convertor()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Milimeter") },
                        onClick = {
                            inputUnit = "Milimeter"
                            inputExpaneded = false
                            iconversionFactor.value = 0.001
                            Convertor()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Feet") },
                        onClick = {
                            inputUnit = "Feet"
                            inputExpaneded = false
                            iconversionFactor.value = 0.3048
                            Convertor()
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.width(32.dp))

            //Output Box
            Box{
                Button(onClick = { outputExpaneded = true }) {
                    Text(outputUnit)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Arrow Down")
                }
                DropdownMenu(expanded = outputExpaneded, onDismissRequest = { outputExpaneded = false }) {
                    DropdownMenuItem(
                        text = { Text(text = "Centimeter") },
                        onClick = {
                            outputUnit = "Centimeter"
                            outputExpaneded = false
                            oconversionFactor.value = 0.01
                            Convertor()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Meter") },
                        onClick = {
                            outputUnit = "Meter"
                            outputExpaneded = false
                            oconversionFactor.value = 1.00
                            Convertor()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Milimeter") },
                        onClick = {
                            outputUnit = "Milimeter"
                            outputExpaneded = false
                            oconversionFactor.value = 0.001
                            Convertor()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Feet") },
                        onClick = {
                            outputUnit = "Feet"
                            outputExpaneded = false
                            oconversionFactor.value = 0.3048
                            Convertor()
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Result $outputValue $outputUnit",
            style = MaterialTheme.typography.headlineMedium)
    }
}


@Preview(showBackground = true)
@Composable
fun UnitConvertPreview() {
    UnitConvertorTheme {
        UnitConvert()
    }
}