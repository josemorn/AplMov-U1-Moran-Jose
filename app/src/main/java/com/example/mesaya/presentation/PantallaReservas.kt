package com.example.mesaya.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.time.format.DateTimeFormatter

@Composable
fun PantallaReservas(vm: ReservasViewModel) {
    val reservas by vm.reservas.collectAsStateWithLifecycle()
    val mensaje by vm.mensaje.collectAsStateWithLifecycle()
    var cliente by rememberSaveable { mutableStateOf("") }
    var personas by rememberSaveable { mutableStateOf("") }
    var horas by rememberSaveable { mutableStateOf("") }
    val formato = DateTimeFormatter.ofPattern("dd/MM HH:mm")

    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            LazyColumn(Modifier.safeDrawingPadding().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    Text("MesaYa", style = MaterialTheme.typography.headlineMedium)
                    OutlinedTextField(cliente, { cliente = it }, label = { Text("Cliente") })
                    OutlinedTextField(personas, { personas = it }, label = { Text("Personas") })
                    OutlinedTextField(horas, { horas = it }, label = { Text("Dentro de cuántas horas") })
                    Button(onClick = { vm.crear(cliente, personas, horas) }) { Text("Crear reserva") }
                    Text(mensaje)
                }
                items(reservas, key = { it.id }) { r ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text("${r.cliente} · ${r.personas} personas · ${r.fecha.format(formato)}")
                            TextButton(onClick = { vm.cancelar(r.id) }) { Text("Cancelar") }
                        }
                    }
                }
            }
        }
    }
}
