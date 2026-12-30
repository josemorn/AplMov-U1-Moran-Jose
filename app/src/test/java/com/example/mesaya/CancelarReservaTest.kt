package com.example.mesaya

import com.example.mesaya.domain.*
import java.time.LocalDateTime
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Assert.*
import org.junit.Test

class RepoFalso(vararg iniciales: Reserva) : ReservasRepository {
    override val reservas = MutableStateFlow(iniciales.toList())
    override fun crear(cliente: String, personas: Int, fecha: LocalDateTime) {}
    override fun cancelar(id: Int) { reservas.value = reservas.value.filterNot { it.id == id } }
}

class CancelarReservaTest {
    private val ahora = LocalDateTime.of(2026, 1, 1, 12, 0)
    private fun repo(minutos: Long) = RepoFalso(Reserva(1, "Ana", 2, ahora.plusMinutes(minutos)))

    @Test fun cancelaSiFaltanMasDeDosHoras() {
        val r = repo(121)
        assertTrue(CancelarReserva(r) { ahora }(1))
        assertTrue(r.reservas.value.isEmpty())
    }

    @Test fun noCancelaSiFaltanDosHorasExactas() {
        val r = repo(120)
        assertFalse(CancelarReserva(r) { ahora }(1))
        assertEquals(1, r.reservas.value.size)
    }

    @Test fun noCancelaUnaReservaInexistente() {
        assertFalse(CancelarReserva(repo(300)) { ahora }(99))
    }
}
