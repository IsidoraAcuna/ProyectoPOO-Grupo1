package org.example.centroeventoslosaromos.model;
import java.time.LocalDate;

public abstract class Evento {
    private LocalDate fecha;
    private int cantidad_invitados;
    private String horario;

    public Evento() {}

    public Evento(LocalDate fecha, int cantidad_invitados, String horario) {
        this.fecha = fecha;
        this.cantidad_invitados = cantidad_invitados;
        this.horario = horario;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getCantidad_invitados() {
        return cantidad_invitados;
    }
    public void setCantidad_invitados(int cantidad_invitados) {
        if (cantidad_invitados<10||cantidad_invitados>30){
            throw new IllegalArgumentException("La cantidad de invitados solo puede estar entre 10 y 30 invitados.");
        }
        this.cantidad_invitados = cantidad_invitados;
    }

    public String getHorario() {
        return horario;
    }
    public void setHorario(String horario) {
        if (horario.isEmpty()|| horario.equals(" ")){
            throw new IllegalArgumentException("El horario del evento no puede quedar vacio");
        }
        else if (!horario.equals("almuerzo")){
            if (!horario.equals("cena")) {
                throw new IllegalArgumentException("El horario del evento solo puede ser almuerzo o cena");
            }
        }
        this.horario = horario;
    }
    public abstract String getTipo();
    public abstract double calcularCostoTotal();
}
