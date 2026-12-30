package com.example.mesaya.domain

import java.time.Duration
import java.time.LocalDateTime
import kotlinx.coroutines.flow.StateFlow

data class Reserva(val id: Int, val cliente: String, val personas: Int, val fecha: LocalDateTime)

interface ReservasRepository {
    val reservas: StateFlow<List<Reserva>>
    fun crear(cliente: String, personas: Int, fecha: LocalDateTime)
    fun cancelar(id: Int)
}

class CancelarReserva(
    private val repo: ReservasRepository,
    private val ahora: () -> LocalDateTime = LocalDateTime::now
) {
    /** Solo se cancela si faltan más de dos horas. */
    operator fun invoke(id: Int): Boolean {
        val reserva = repo.reservas.value.find { it.id == id } ?: return false
        if (Duration.between(ahora(), reserva.fecha) <= Duration.ofHours(2)) return false
        repo.cancelar(id)
        return true
    }
}
