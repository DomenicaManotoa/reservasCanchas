package ec.samanes.reservas.domain.model;

import java.util.Objects;

public class Cancha {

    private Long id;
    private String nombre;
    private TipoSuperficie superficie; 
    private int capacidadJugadores;
    private boolean disponible;
    private double precioHora;       

    public Cancha() {}

    public Cancha(Long id, String nombre, TipoSuperficie superficie,
                  int capacidadJugadores, boolean disponible, double precioHora) {
        this.id = id;
        this.nombre = nombre;
        this.superficie = superficie;
        this.capacidadJugadores = capacidadJugadores;
        this.disponible = disponible;
        this.precioHora = precioHora;
    }

    /** Una cancha puede reservarse solo si está disponible. */
    public boolean puedeReservarse() {
        return this.disponible;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public TipoSuperficie getSuperficie() { return superficie; }
    public void setSuperficie(TipoSuperficie superficie) { this.superficie = superficie; }

    public int getCapacidadJugadores() { return capacidadJugadores; }
    public void setCapacidadJugadores(int capacidadJugadores) { this.capacidadJugadores = capacidadJugadores; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public double getPrecioHora() { return precioHora; }
    public void setPrecioHora(double precioHora) { this.precioHora = precioHora; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cancha c)) return false;
        return Objects.equals(id, c.id);
    }

    @Override
    public int hashCode() { return Objects.hashCode(id); }

    @Override
    public String toString() {
        return "Cancha{id=%d, nombre='%s', superficie=%s, disponible=%b}"
                .formatted(id, nombre, superficie, disponible);
    }

    public boolean estaDisponibleParaReserva() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'estaDisponibleParaReserva'");
    }
}
