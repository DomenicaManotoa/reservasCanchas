package ec.samanes.reservas.domain.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoReservaTest {

    @ParameterizedTest
    @CsvSource({
        "PENDIENTE, true",
        "CONFIRMADA, true",
        "CANCELADA, false",
        "COMPLETADA, false"
    })
    void esCancelable_segunEstado(EstadoReserva estado, boolean esperado) {
        assertEquals(esperado, estado.esCancelable());
    }
}