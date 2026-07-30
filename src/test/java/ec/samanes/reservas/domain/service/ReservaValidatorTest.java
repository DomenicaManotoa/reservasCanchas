package ec.samanes.reservas.domain.service;

import ec.samanes.reservas.domain.exception.CanchaNoDisponibleException;
import ec.samanes.reservas.domain.exception.CanchaNotFoundException;
import ec.samanes.reservas.domain.exception.ReservaCancelacionException;
import ec.samanes.reservas.domain.exception.UsuarioNotFoundException;
import ec.samanes.reservas.domain.model.*;
import ec.samanes.reservas.domain.ports.out.CanchaRepositoryPort;
import ec.samanes.reservas.domain.ports.out.ReservaRepositoryPort;
import ec.samanes.reservas.domain.ports.out.UsuarioRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservaValidatorTest {

    @Mock private ReservaRepositoryPort reservaRepo;
    @Mock private CanchaRepositoryPort  canchaRepo;
    @Mock private UsuarioRepositoryPort usuarioRepo;

    private ReservaValidator validator;
    private Cancha  canchaDisponible;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        validator = new ReservaValidator(reservaRepo, canchaRepo, usuarioRepo);

        canchaDisponible = new Cancha(1L, "Cancha A", TipoSuperficie.CESPED_SINTETICO,
        10, true, Money.of(15.0));
        usuario = new Usuario(1L, "Juan", "Pérez",
                "juan@test.com", "0991234567", RolUsuario.CLIENTE);
    }

    @Test
    void validarYObtenerCancha_disponible_retornaCancha() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(1);
        LocalDateTime fin = inicio.plusHours(2);

        when(canchaRepo.buscarPorId(1L)).thenReturn(Optional.of(canchaDisponible));
        when(reservaRepo.existeConflictoHorario(anyLong(), any(), any())).thenReturn(false);

        Cancha resultado = validator.validarYObtenerCancha(1L, inicio, fin);

        assertEquals(canchaDisponible, resultado);
    }

    @Test
    void validarYObtenerCancha_inexistente_lanzaExcepcion() {
        when(canchaRepo.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(CanchaNotFoundException.class,
                () -> validator.validarYObtenerCancha(99L, LocalDateTime.now(), LocalDateTime.now().plusHours(1)));
    }

    @Test
    void validarYObtenerCancha_conConflicto_lanzaExcepcion() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(1);
        LocalDateTime fin = inicio.plusHours(1);

        when(canchaRepo.buscarPorId(1L)).thenReturn(Optional.of(canchaDisponible));
        when(reservaRepo.existeConflictoHorario(anyLong(), any(), any())).thenReturn(true);

        assertThrows(CanchaNoDisponibleException.class,
                () -> validator.validarYObtenerCancha(1L, inicio, fin));
    }

    @Test
    void validarYObtenerUsuario_inexistente_lanzaExcepcion() {
        when(usuarioRepo.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(UsuarioNotFoundException.class,
                () -> validator.validarYObtenerUsuario(99L));
    }

    @Test
    void validarCancelacion_reservaPendiente_noLanzaExcepcion() {
        Reserva reserva = new Reserva(1L, canchaDisponible, usuario,
                LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1));

        assertDoesNotThrow(() -> validator.validarCancelacion(reserva));
    }

    @Test
    void validarCancelacion_reservaCancelada_lanzaExcepcion() {
        Reserva reserva = new Reserva(1L, canchaDisponible, usuario,
                LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1));
        reserva.setEstado(EstadoReserva.CANCELADA);

        assertThrows(ReservaCancelacionException.class, () -> validator.validarCancelacion(reserva));
    }
}
