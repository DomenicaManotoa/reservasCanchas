package ec.samanes.reservas.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Reserva {

    private Long id;
    private Cancha cancha;
    private Usuario usuario;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private EstadoReserva estado;
    private double montoTotal;
    private LocalDateTime fechaCreacion;

    public Reserva() {}

    public Reserva(Long id, Cancha cancha, Usuario usuario,
                   LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin) {
        this.id = id;
        this.cancha = cancha;
        this.usuario = usuario;
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.estado = EstadoReserva.PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
        this.montoTotal = calcularMonto();
    }

    public static Reserva reconstruir(Long id, Cancha cancha, Usuario usuario,
                                       LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin,
                                       EstadoReserva estado, double montoTotal,
                                       LocalDateTime fechaCreacion) {
        Reserva reserva = new Reserva();
        reserva.id = id;
        reserva.cancha = cancha;
        reserva.usuario = usuario;
        reserva.fechaHoraInicio = fechaHoraInicio;
        reserva.fechaHoraFin = fechaHoraFin;
        reserva.estado = estado;
        reserva.montoTotal = montoTotal;
        reserva.fechaCreacion = fechaCreacion;
        return reserva;
    }

    /** calcula el monto según horas reservadas. */
    public double calcularMonto() {
        if (cancha == null || fechaHoraInicio == null || fechaHoraFin == null) return 0;
        long minutos = java.time.Duration.between(fechaHoraInicio, fechaHoraFin).toMinutes();
        return (minutos / 60.0) * cancha.getPrecioHora();
    }

    /** solo se puede cancelar si está PENDIENTE o CONFIRMADA. */
    public boolean puedeCancelarse() {
        return estado == EstadoReserva.PENDIENTE || estado == EstadoReserva.CONFIRMADA;
    }

    /** la hora de fin debe ser posterior a la de inicio. */
    public boolean esHorarioValido() {
        return fechaHoraInicio != null && fechaHoraFin != null
                && fechaHoraFin.isAfter(fechaHoraInicio);
    }

    public Long getCanchaId() {
        return cancha != null ? cancha.getId() : null;
    }

    public String getCanchaNombre() {
        return cancha != null ? cancha.getNombre() : null;
    }

    public Long getUsuarioId() {
        return usuario != null ? usuario.getId() : null;
    }

    public String getUsuarioNombreCompleto() {
        return usuario != null ? usuario.getNombreCompleto() : null;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cancha getCancha() { return cancha; }
    public void setCancha(Cancha cancha) { this.cancha = cancha; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public LocalDateTime getFechaHoraInicio() { return fechaHoraInicio; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }

    public LocalDateTime getFechaHoraFin() { return fechaHoraFin; }
    public void setFechaHoraFin(LocalDateTime fechaHoraFin) { this.fechaHoraFin = fechaHoraFin; }

    public EstadoReserva getEstado() { return estado; }
    public void setEstado(EstadoReserva estado) { this.estado = estado; }

    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reserva r)) return false;
        return Objects.equals(id, r.id);
    }

    @Override
    public int hashCode() { return Objects.hashCode(id); }
}