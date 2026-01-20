package com.example.milestokilometers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.milestokilometers.ui.theme.MilesToKilometersTheme
import androidx.compose.ui.text.font.FontWeight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MilesToKilometersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MilesToKilometers(
                       modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MilesToKilometers(modifier: Modifier = Modifier){
    // variable to store user input
    var userInput by remember { mutableStateOf(value="") }
    // convert string to float
    val milesInput: Float? = userInput.toFloatOrNull()
    val kilometers: Double? = milesInput
        ?.takeIf { it > 0 }
        ?.times(1.609)
    // for vertical component alignment
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 24.dp)
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // app title
        Text(
            modifier = Modifier.padding(bottom = 16.dp, top = 20.dp),
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        // outlined text field
        OutlinedTextField(
            modifier = Modifier.padding(bottom = 16.dp),
            value = userInput,
            onValueChange = { newInput: String -> userInput = newInput },
            label = { Text(text = stringResource(R.string.miles))},
            singleLine = true,
            keyboardOptions =
                KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )
        // result string
        // if kilometers are not null display kilometers, otherwise prompt user to enter distance in miles
        if (kilometers != null){
            Text(text = stringResource(R.string.result, kilometers),
                modifier = Modifier.align(Alignment.Start).padding(start = 65.dp),
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF333333)
            )
        }else {
            Text(
                text = stringResource(R.string.enter_distance),
                modifier = Modifier.align(Alignment.Start).padding(start = 65.dp),
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF333333)
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MilesToKilometersTheme {
        MilesToKilometers()
    }
}