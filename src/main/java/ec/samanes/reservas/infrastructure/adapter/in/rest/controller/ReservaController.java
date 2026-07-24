package ec.samanes.reservas.infrastructure.adapter.in.rest.controller;

import ec.samanes.reservas.application.dto.ReservaResponse;
import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.ports.in.ReservaUseCase;
import ec.samanes.reservas.infrastructure.adapter.in.rest.dto.CrearReservaRequest;
import ec.samanes.reservas.infrastructure.adapter.in.rest.mapper.ReservaRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Este controlador es un adaptador: traduce solicitudes HTTP a llamadas al puerto entrante {@link ReservaUseCase}.
 */
@RestController
@RequestMapping("/api/v1/reservas")
@Tag(name = "Reservas", description = "Gestión de reservas de canchas – Parque Samanes")
public class ReservaController {

    private final ReservaUseCase reservaUseCase;
    private final ReservaRestMapper mapper;

    public ReservaController(ReservaUseCase reservaUseCase, ReservaRestMapper mapper) {
        this.reservaUseCase = reservaUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @Operation(summary = "Crear una nueva reserva")
    public ResponseEntity<ReservaResponse> crear(
            @Valid @RequestBody CrearReservaRequest request,
            @RequestAttribute("usuarioId") Long usuarioId) {

        Reserva reserva = reservaUseCase.crearReserva(
                request.canchaId(), usuarioId,
                request.fechaHoraInicio(), request.fechaHoraFin());

        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(reserva));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una reserva por ID")
    public ResponseEntity<ReservaResponse> buscarPorId(@PathVariable Long id) {
        Reserva reserva = reservaUseCase.buscarReservaPorId(id);
        return ResponseEntity.ok(mapper.toResponse(reserva));
    }

    @GetMapping("/mis-reservas")
    @Operation(summary = "Listar mis reservas")
    public ResponseEntity<List<ReservaResponse>> misReservas(
            @RequestAttribute("usuarioId") Long usuarioId) {

        List<ReservaResponse> respuestas = reservaUseCase
                .listarReservasPorUsuario(usuarioId)
                .stream()
                .map(mapper::toResponse)
                .toList();

        return ResponseEntity.ok(respuestas);
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar una reserva")
    public ResponseEntity<ReservaResponse> cancelar(
            @PathVariable Long id,
            @RequestAttribute("usuarioId") Long usuarioId) {

        Reserva reserva = reservaUseCase.cancelarReserva(id, usuarioId);
        return ResponseEntity.ok(mapper.toResponse(reserva));
    }

    @PatchMapping("/{id}/confirmar")
    @Operation(summary = "Confirmar una reserva (tras pago)")
    public ResponseEntity<ReservaResponse> confirmar(@PathVariable Long id) {
        Reserva reserva = reservaUseCase.confirmarReserva(id);
        return ResponseEntity.ok(mapper.toResponse(reserva));
    }
}
