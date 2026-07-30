package ec.samanes.reservas.domain;

import ec.samanes.reservas.domain.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    void deberiaCalcularMontoCorrectamente() {
        Cancha cancha = new Cancha(1L, "Cancha A", TipoSuperficie.CESPED_SINTETICO,
                10, true, Money.of(15.0));
        Usuario usuario = new Usuario(1L, "Juan", "Pérez",
                "juan@test.com", "0991234567", RolUsuario.CLIENTE);

        LocalDateTime inicio = LocalDateTime.of(2025, 8, 1, 10, 0);
        LocalDateTime fin    = LocalDateTime.of(2025, 8, 1, 12, 0);

        Reserva reserva = new Reserva(null, cancha, usuario, inicio, fin);

        assertEquals(30.0, reserva.getMontoTotal().doubleValue(), 0.001,
                "Monto: 2 horas × $15 = $30");
    }

    @Test
    void canchaDisponibleDebePermitirReserva() {
        Cancha cancha = new Cancha(1L, "Cancha B", TipoSuperficie.CEMENTO,
                14, true, Money.of(10.0));
        assertTrue(cancha.puedeReservarse());
    }

    @Test
    void canchaNoDisponibleDebeDenegarReserva() {
        Cancha cancha = new Cancha(2L, "Cancha C", TipoSuperficie.CESPED_NATURAL,
                11, false, Money.of(12.0));
        assertFalse(cancha.puedeReservarse());
    }

    @Test
    void reservaPendienteDebePoderCancelarse() {
        Cancha cancha = new Cancha(1L, "A", TipoSuperficie.CEMENTO, 10, true, Money.of(8.0));
        Usuario usuario = new Usuario(1L, "Ana", "G", "a@t.com", "09999", RolUsuario.CLIENTE);
        Reserva reserva = new Reserva(1L, cancha, usuario,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(2));

        assertTrue(reserva.puedeCancelarse());
    }

    @Test
    void reservaCanceladaNoPuedeVolverCancelarse() {
        Cancha cancha = new Cancha(1L, "A", TipoSuperficie.CEMENTO, 10, true, Money.of(8.0));
        Usuario usuario = new Usuario(1L, "Ana", "G", "a@t.com", "09999", RolUsuario.CLIENTE);
        Reserva reserva = new Reserva(1L, cancha, usuario,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(1));
        reserva.setEstado(EstadoReserva.CANCELADA);

        assertFalse(reserva.puedeCancelarse());
    }

    @Test
    void horarioInvalidoDebeDetectarse() {
        Cancha cancha = new Cancha(1L, "A", TipoSuperficie.CEMENTO, 10, true, Money.of(8.0));
        Usuario usuario = new Usuario(1L, "x", "y", "x@t.com", "0", RolUsuario.CLIENTE);

        LocalDateTime inicio = LocalDateTime.of(2025, 8, 1, 14, 0);
        LocalDateTime fin    = LocalDateTime.of(2025, 8, 1, 12, 0);

        Reserva reserva = new Reserva();
        reserva.setFechaHoraInicio(inicio);
        reserva.setFechaHoraFin(fin);

        assertFalse(reserva.esHorarioValido());
    }

    @Test
    void reconstruir_devuelveReservaConLosMismosDatos() {
        Cancha cancha = new Cancha(1L, "Cancha A", TipoSuperficie.CESPED_SINTETICO, 10, true, Money.of(15.0));
        Usuario usuario = new Usuario(1L, "Juan", "Pérez", "juan@test.com", "0991234567", RolUsuario.CLIENTE);
        LocalDateTime inicio = LocalDateTime.of(2025, 8, 1, 10, 0);
        LocalDateTime fin    = LocalDateTime.of(2025, 8, 1, 12, 0);
        LocalDateTime creacion = LocalDateTime.of(2025, 7, 30, 9, 0);

        Reserva reserva = Reserva.reconstruir(5L, cancha, usuario, inicio, fin,
                EstadoReserva.CONFIRMADA, Money.of(30.0), creacion);

        assertEquals(5L, reserva.getId());
        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());
        assertEquals(30.0, reserva.getMontoTotal().doubleValue(), 0.001);
        assertEquals("Juan Pérez", reserva.getUsuarioNombreCompleto());
        assertEquals("Cancha A", reserva.getCanchaNombre());
    }
}
