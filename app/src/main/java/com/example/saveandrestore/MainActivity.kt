package com.example.saveandrestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// (4) Importaciones y estado como en el PDF
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import kotlin.random.Random

// Estado a conservar
private var randomNumber by mutableStateOf(0)

class MainActivity : ComponentActivity() {

    // (5) Función para generar número 0..1000 tal cual
    private fun generateRandomNumber(): Int {
        return Random.nextInt(0, 1000)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // (9) Recuperar el valor guardado antes de dibujar
        if (savedInstanceState != null) {
            randomNumber = savedInstanceState.getInt(RANDOM_NUMBER, 0)
        }

        setContent {
            // El template de Material 3 trae Scaffold { innerPadding -> … }
            // Aquí usamos exactamente el bloque del PDF para reemplazar el Greeting:

            androidx.compose.material3.Scaffold { innerPadding ->
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = androidx.compose.ui.Modifier
                        .padding(innerPadding)
                        .fillMaxWidth(),
                ) {
                    Button(
                        onClick = {
                            randomNumber = generateRandomNumber()
                        }
                    ) {
                        Text(
                            stringResource(
                                id = R.string.generate_random_number
                            ),
                            fontSize = 18.sp
                        )
                    }
                    Text(
                        stringResource(
                            id = R.string.random_number_message,
                            randomNumber
                        ),
                        fontSize = 18.sp
                    )
                }
            }
        }
    }

    // (8) Guardar el estado en el Bundle
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(RANDOM_NUMBER, randomNumber)
    }

    companion object {
        private const val RANDOM_NUMBER = "RANDOM_NUMBER"
    }
}
