package ec.samanes.reservas.application.dto;

import ec.samanes.reservas.domain.model.TipoSuperficie;

/**
 * DTO de respuesta para canchas.
 */
public record CanchaResponse(
        Long id,
        String nombre,
        TipoSuperficie superficie,
        int capacidadJugadores,
        boolean disponible,
        double precioHora
) {}
