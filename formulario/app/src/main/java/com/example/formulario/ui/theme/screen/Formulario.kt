package com.example.formulario.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun FormularioScreen() {
    var nombreCliente by remember { mutableStateOf("") }
    var telefonoContacto by remember { mutableStateOf("") }
    var direccionEnvio by remember { mutableStateOf("") }
    var productoPedido by remember { mutableStateOf("") }
    var cantidadPedido by remember { mutableStateOf("") }
    var comentarios by remember { mutableStateOf("") }

    var estaProcesando by remember { mutableStateOf(false) }
    var textoInformativo by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    // Validaciones
    val nombreEsValido = nombreCliente.length >= 3
    val telefonoEsValido = telefonoContacto.all { it.isDigit() } && telefonoContacto.length >= 8
    val direccionEsValida = direccionEnvio.isNotBlank()
    val productoEsValido = productoPedido.isNotBlank()
    val cantidadEsValida = (cantidadPedido.toIntOrNull() ?: 0) > 0

    val todoEsValido = nombreEsValido && telefonoEsValido && direccionEsValida && productoEsValido && cantidadEsValida

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = "FORMULARIO PEDIDO", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = nombreCliente,
            onValueChange = { nombreCliente = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth(),
            isError = nombreCliente.isNotEmpty() && !nombreEsValido,
            supportingText = { if (nombreCliente.isNotEmpty() && !nombreEsValido) Text("Minimo 3 caracteres") }
        )

        OutlinedTextField(
            value = telefonoContacto,
            onValueChange = { if (it.all { char -> char.isDigit() }) telefonoContacto = it },
            label = { Text("Telefono") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = telefonoContacto.isNotEmpty() && !telefonoEsValido,
            supportingText = { if (telefonoContacto.isNotEmpty() && !telefonoEsValido) Text("Solo numeros y minimo 8 digitos") }
        )

        OutlinedTextField(
            value = direccionEnvio,
            onValueChange = { direccionEnvio = it },
            label = { Text("Direccion") },
            modifier = Modifier.fillMaxWidth(),
            isError = direccionEnvio.isNotEmpty() && !direccionEsValida,
            supportingText = { if (direccionEnvio.isNotEmpty() && !direccionEsValida) Text("Campo obligatorio") }
        )

        OutlinedTextField(
            value = productoPedido,
            onValueChange = { productoPedido = it },
            label = { Text("Producto") },
            modifier = Modifier.fillMaxWidth(),
            isError = productoPedido.isNotEmpty() && !productoEsValido,
            supportingText = { if (productoPedido.isNotEmpty() && !productoEsValido) Text("Campo obligatorio") }
        )

        OutlinedTextField(
            value = cantidadPedido,
            onValueChange = { cantidadPedido = it },
            label = { Text("Cantidad") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = cantidadPedido.isNotEmpty() && !cantidadEsValida,
            supportingText = { if (cantidadPedido.isNotEmpty() && !cantidadEsValida) Text("Debe ser mayor a 0") }
        )

        OutlinedTextField(
            value = comentarios,
            onValueChange = { comentarios = it },
            label = { Text("Notas") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                scope.launch {
                    estaProcesando = true
                    textoInformativo = "Enviando pedido."
                    delay(2000)
                    estaProcesando = false
                    textoInformativo = "Pedido enviado exitosamente"
                }
            },
            enabled = todoEsValido && !estaProcesando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ENVIAR")
        }

        Button(
            onClick = {
                nombreCliente = ""
                telefonoContacto = ""
                direccionEnvio = ""
                productoPedido = ""
                cantidadPedido = ""
                comentarios = ""
                textoInformativo = ""
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text("LIMPIAR FORMULARIO")
        }

        if (estaProcesando) {
            CircularProgressIndicator()
        }

        if (textoInformativo.isNotEmpty()) {
            Text(text = textoInformativo, modifier = Modifier.padding(top = 10.dp))
        }
    }
}
