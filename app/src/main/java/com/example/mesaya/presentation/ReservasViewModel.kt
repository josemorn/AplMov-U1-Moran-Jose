package com.example.mesaya.presentation

import androidx.lifecycle.ViewModel
import com.example.mesaya.domain.CancelarReserva
import com.example.mesaya.domain.ReservasRepository
import java.time.LocalDateTime
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ReservasViewModel(
    private val repo: ReservasRepository,
    private val ahora: () -> LocalDateTime = LocalDateTime::now
) : ViewModel() {
    val reservas = repo.reservas
    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()
    private val cancelarReserva = CancelarReserva(repo, ahora)

    fun crear(cliente: String, personas: String, horas: String) {
        val p = personas.toIntOrNull()
        val h = horas.toLongOrNull()
        if (cliente.isBlank() || p == null || p !in 1..20 || h == null || h !in 1L..720L) {
            _mensaje.value = "Datos no válidos (personas 1-20, horas 1-720)"
            return
        }
        repo.crear(cliente.trim(), p, ahora().plusHours(h))
        _mensaje.value = "Reserva creada"
    }

    fun cancelar(id: Int) {
        _mensaje.value = if (cancelarReserva(id)) "Reserva cancelada"
        else "No se puede cancelar: faltan 2 horas o menos"
    }
}
