package org.example.centroeventoslosaromos.model;
import java.security.SecureRandom;
import java.time.LocalDate;

public abstract class Evento {
    SecureRandom secureRandom = new SecureRandom();
    private String id_evento= "EV-";
    private int digito= secureRandom.nextInt(1000);

    private LocalDate fecha;
    private int cantidad_invitados;
    private String horario;
    private String estado;

    public Evento() {}

    public Evento(LocalDate fecha, int cantidad_invitados, String horario, String estado) {
        this.fecha = fecha;
        this.cantidad_invitados = cantidad_invitados;
        this.horario = horario;
        this.estado = estado;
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

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        if (estado.isEmpty()|| estado.equals(" ")){
            throw new IllegalArgumentException("El estado del evento no puede quedar vacio");
        }
        else if (!estado.equals("cotizado")){
            if (!estado.equals("reservado")) {
                if(!estado.equals("realizado")){
                    if (!estado.equals("pagado")) {
                        throw new IllegalArgumentException("El estado del evento solo puede ser cotizado, reservado, realizado o pagado.");
                    }
                }
            }
        }
        this.estado = estado;
    }

    public String getId_evento() {
        return id_evento;
    }
    public void setId_evento(String id_evento) {
        this.id_evento ="EV-"+String.valueOf(fecha.getYear()) +"-"+ String.valueOf(digito);
    }

    public abstract String getTipo();
    public abstract double calcularCostoTotal();
}
