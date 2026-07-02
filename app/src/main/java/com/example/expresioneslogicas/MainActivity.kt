package com.example.expresioneslogicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.expresioneslogicas.ui.theme.ExpresionesLogicasTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ExpresionesLogicasTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    PantallaPrincipal(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}

@Composable
fun PantallaPrincipal(modifier: Modifier = Modifier) {

    val listaValores = remember {
        mutableStateListOf<Boolean>()
    }

    var valorSeleccionado by remember {
        mutableStateOf(true)
    }

    var expandido by remember {
        mutableStateOf(false)
    }

    var mostrarResultados by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Analizador Funcional de Expresiones Lógicas",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = if (valorSeleccionado) "TRUE" else "FALSE",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            label = {
                Text("Valor")
            }
        )

        Box {

            Button(
                onClick = {
                    expandido = true
                }
            ) {
                Text("Seleccionar")
            }

            DropdownMenu(
                expanded = expandido,
                onDismissRequest = {
                    expandido = false
                }
            ) {

                DropdownMenuItem(
                    text = {
                        Text("TRUE")
                    },
                    onClick = {
                        valorSeleccionado = true
                        expandido = false
                    }
                )

                DropdownMenuItem(
                    text = {
                        Text("FALSE")
                    },
                    onClick = {
                        valorSeleccionado = false
                        expandido = false
                    }
                )
            }
        }

        Button(
            onClick = {
                listaValores.add(valorSeleccionado)
            }
        ) {
            Text("Agregar")
        }

        Text(
            text = "Lista de valores",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {

            items(listaValores) { valor ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {

                    Text(
                        text = valor.toString().uppercase(),
                        modifier = Modifier.padding(16.dp)
                    )

                }

            }

        }

        Button(
            onClick = {
                mostrarResultados = true
            },
            enabled = listaValores.isNotEmpty()
        ) {
            Text("Analizar")
        }

        if (mostrarResultados) {
        }

        val cantidadTrue = listaValores.count { it }

        val cantidadFalse = listaValores.count { !it }

        val total = listaValores.fold(0) { acumulador, _ ->
            acumulador + 1
        }

        val porcentajeTrue =
            if (total > 0) (cantidadTrue * 100.0) / total else 0.0

        val porcentajeFalse =
            if (total > 0) (cantidadFalse * 100.0) / total else 0.0

        val todosTrue = listaValores.all { it }

        val existeTrue = listaValores.any { it }

        val ningunoTrue = listaValores.none { it }

        val invertidos = listaValores.map { !it }

        val soloTrue = listaValores.filter { it }

        val soloFalse = listaValores.filter { !it }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text("Cantidad TRUE: $cantidadTrue")

                Text("Cantidad FALSE: $cantidadFalse")

                Text(
                    text = "Porcentaje TRUE: %.2f%%".format(porcentajeTrue)
                )

                Text(
                    text = "Porcentaje FALSE: %.2f%%".format(porcentajeFalse)
                )

                Text("Todos son TRUE: $todosTrue")

                Text("Existe al menos un TRUE: $existeTrue")

                Text("Ninguno es TRUE: $ningunoTrue")

                Text("Invertidos (NOT):")

                Text(
                    invertidos.joinToString(
                        separator = ", "
                    ) {
                        it.toString().uppercase()
                    }
                )

                Text("Solo TRUE:")

                Text(
                    soloTrue.joinToString(
                        separator = ", "
                    ) {
                        it.toString().uppercase()
                    }
                )

                Text("Solo FALSE:")

                Text(
                    soloFalse.joinToString(
                        separator = ", "
                    ) {
                        it.toString().uppercase()
                    }
                )

            }

        }

    }

}



@Preview(showBackground = true)
@Composable
fun PreviewPantallaPrincipal() {
    ExpresionesLogicasTheme {
        PantallaPrincipal()
    }
}
