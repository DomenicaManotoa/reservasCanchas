package ec.samanes.reservas.infrastructure.adapter.out.persistence.entity;

import ec.samanes.reservas.domain.model.TipoSuperficie;
import jakarta.persistence.*;

@Entity
@Table(name = "canchas")
public class CanchaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoSuperficie superficie;

    @Column(name = "capacidad_jugadores", nullable = false)
    private int capacidadJugadores;

    @Column(nullable = false)
    private boolean disponible = true;

    @Column(name = "precio_hora", nullable = false)
    private double precioHora;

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
}
