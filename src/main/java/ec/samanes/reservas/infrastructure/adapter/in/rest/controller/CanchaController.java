package ec.samanes.reservas.infrastructure.adapter.in.rest.controller;

import ec.samanes.reservas.application.dto.CanchaResponse;
import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.TipoSuperficie;
import ec.samanes.reservas.domain.ports.in.CanchaUseCase;
import ec.samanes.reservas.infrastructure.adapter.in.rest.mapper.CanchaRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/canchas")
@Tag(name = "Canchas", description = "Consulta y gestión de canchas de fútbol")
public class CanchaController {

    private final CanchaUseCase canchaUseCase;
    private final CanchaRestMapper mapper;

    public CanchaController(CanchaUseCase canchaUseCase, CanchaRestMapper mapper) {
        this.canchaUseCase = canchaUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    @Operation(summary = "Listar todas las canchas")
    public ResponseEntity<List<CanchaResponse>> listar() {
        return ResponseEntity.ok(canchaUseCase.listarCanchas().stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar canchas disponibles en un rango de fechas")
    public ResponseEntity<List<CanchaResponse>> disponibles(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {

        return ResponseEntity.ok(
                canchaUseCase.listarCanchasDisponibles(inicio, fin)
                        .stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de una cancha")
    public ResponseEntity<CanchaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponse(canchaUseCase.buscarCanchaPorId(id)));
    }

    @GetMapping("/superficie/{tipo}")
    @Operation(summary = "Filtrar canchas por tipo de superficie")
    public ResponseEntity<List<CanchaResponse>> porSuperficie(@PathVariable TipoSuperficie tipo) {
        return ResponseEntity.ok(
                canchaUseCase.listarCanchasPorSuperficie(tipo)
                        .stream().map(mapper::toResponse).toList());
    }
}
