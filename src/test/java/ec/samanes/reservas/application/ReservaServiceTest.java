package ec.samanes.reservas.application;

import ec.samanes.reservas.application.service.ReservaService;
import ec.samanes.reservas.domain.exception.CanchaNoDisponibleException;
import ec.samanes.reservas.domain.model.*;
import ec.samanes.reservas.domain.ports.out.NotificacionPort;
import ec.samanes.reservas.domain.ports.out.ReservaRepositoryPort;
import ec.samanes.reservas.domain.service.ReservaValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock private ReservaRepositoryPort reservaRepo;
    @Mock private ReservaValidator      reservaValidator;
    @Mock private NotificacionPort      notificacion;

    private ReservaService service;

    private Cancha  canchaDisponible;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        service = new ReservaService(reservaRepo, reservaValidator, notificacion);

        canchaDisponible = new Cancha(1L, "Cancha A", TipoSuperficie.CESPED_SINTETICO,
                10, true, Money.of(15.0));
        usuario = new Usuario(1L, "Juan", "Pérez",
                "juan@test.com", "0991234567", RolUsuario.CLIENTE);
    }

    @Test
    void crearReserva_exitoso() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(1);
        LocalDateTime fin    = inicio.plusHours(2);

        when(reservaValidator.validarYObtenerCancha(1L, inicio, fin)).thenReturn(canchaDisponible);
        when(reservaValidator.validarYObtenerUsuario(1L)).thenReturn(usuario);
        when(reservaRepo.guardar(any())).thenAnswer(inv -> {
            Reserva r = inv.getArgument(0);
            r.setId(100L);
            return r;
        });

        Reserva resultado = service.crearReserva(1L, 1L, inicio, fin);

        assertNotNull(resultado);
        assertEquals(EstadoReserva.PENDIENTE, resultado.getEstado());
        assertEquals(30.0, resultado.getMontoTotal().doubleValue(), 0.001);
        verify(notificacion).notificarReservaCreada(any());
    }

    @Test
    void crearReserva_conConflicto_lanzaExcepcion() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(1);
        LocalDateTime fin    = inicio.plusHours(1);

        when(reservaValidator.validarYObtenerCancha(1L, inicio, fin))
                .thenThrow(new CanchaNoDisponibleException(1L));

        assertThrows(CanchaNoDisponibleException.class,
                () -> service.crearReserva(1L, 1L, inicio, fin));

        verify(reservaRepo, never()).guardar(any());
    }
}