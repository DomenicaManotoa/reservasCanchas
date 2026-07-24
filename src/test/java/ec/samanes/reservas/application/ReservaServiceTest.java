package ec.samanes.reservas.application;

import ec.samanes.reservas.application.service.ReservaService;
import ec.samanes.reservas.domain.exception.CanchaNoDisponibleException;
import ec.samanes.reservas.domain.model.*;
import ec.samanes.reservas.domain.ports.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests del servicio de aplicación usando Mockito para
 * simular los puertos salientes.
 */
@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock private ReservaRepositoryPort reservaRepo;
    @Mock private CanchaRepositoryPort  canchaRepo;
    @Mock private UsuarioRepositoryPort usuarioRepo;
    @Mock private NotificacionPort      notificacion;

    private ReservaService service;

    private Cancha  canchaDisponible;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        service = new ReservaService(reservaRepo, canchaRepo, usuarioRepo, notificacion);

        canchaDisponible = new Cancha(1L, "Cancha A", TipoSuperficie.CESPED_SINTETICO,
                10, true, 15.0);
        usuario = new Usuario(1L, "Juan", "Pérez",
                "juan@test.com", "0991234567", RolUsuario.CLIENTE);
    }

    @Test
    void crearReserva_exitoso() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(1);
        LocalDateTime fin    = inicio.plusHours(2);

        when(canchaRepo.buscarPorId(1L)).thenReturn(Optional.of(canchaDisponible));
        when(usuarioRepo.buscarPorId(1L)).thenReturn(Optional.of(usuario));
        when(reservaRepo.existeConflictoHorario(anyLong(), any(), any())).thenReturn(false);
        when(reservaRepo.guardar(any())).thenAnswer(inv -> {
            Reserva r = inv.getArgument(0);
            r.setId(100L);
            return r;
        });

        Reserva resultado = service.crearReserva(1L, 1L, inicio, fin);

        assertNotNull(resultado);
        assertEquals(EstadoReserva.PENDIENTE, resultado.getEstado());
        assertEquals(30.0, resultado.getMontoTotal(), 0.001);
        verify(notificacion).notificarReservaCreada(any());
    }

    @Test
    void crearReserva_conConflicto_lanzaExcepcion() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(1);
        LocalDateTime fin    = inicio.plusHours(1);

        when(canchaRepo.buscarPorId(1L)).thenReturn(Optional.of(canchaDisponible));
        when(usuarioRepo.buscarPorId(1L)).thenReturn(Optional.of(usuario));
        when(reservaRepo.existeConflictoHorario(anyLong(), any(), any())).thenReturn(true);

        assertThrows(CanchaNoDisponibleException.class,
                () -> service.crearReserva(1L, 1L, inicio, fin));

        verify(reservaRepo, never()).guardar(any());
    }
}
