package ec.samanes.reservas.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Objeto de valor que representa un monto monetario.
 * Reemplaza el uso de `double` para precios y montos totales,
 * centralizando el redondeo y evitando errores de precisión
 * dispersos por el código.
 */
public final class Money {

    private static final int ESCALA = 2;

    private final BigDecimal valor;

    public Money(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El valor de Money no puede ser nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Money no puede ser negativo");
        }
        this.valor = valor.setScale(ESCALA, RoundingMode.HALF_UP);
    }

    public static Money of(double valor) {
        return new Money(BigDecimal.valueOf(valor));
    }

    public static Money cero() {
        return new Money(BigDecimal.ZERO);
    }

    public Money multiplicar(double factor) {
        return new Money(this.valor.multiply(BigDecimal.valueOf(factor)));
    }

    public Money sumar(Money otro) {
        return new Money(this.valor.add(otro.valor));
    }

    public double doubleValue() {
        return valor.doubleValue();
    }

    public BigDecimal getValor() { return valor; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money money)) return false;
        return valor.compareTo(money.valor) == 0;
    }

    @Override
    public int hashCode() { return Objects.hash(valor.stripTrailingZeros()); }

    @Override
    public String toString() { return "$" + valor.toPlainString(); }
}