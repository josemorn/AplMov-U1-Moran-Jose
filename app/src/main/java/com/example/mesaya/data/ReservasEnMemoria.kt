package com.example.mesaya.data

import com.example.mesaya.domain.Reserva
import com.example.mesaya.domain.ReservasRepository
import java.time.LocalDateTime
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ReservasEnMemoria : ReservasRepository {
    private val datos = MutableStateFlow<List<Reserva>>(emptyList())
    override val reservas = datos.asStateFlow()
    private var siguienteId = 1

    override fun crear(cliente: String, personas: Int, fecha: LocalDateTime) {
        val nueva = Reserva(siguienteId++, cliente, personas, fecha)
        datos.update { it + nueva }
    }

    override fun cancelar(id: Int) = datos.update { lista -> lista.filterNot { it.id == id } }
}
