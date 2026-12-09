package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Cumpleanios extends Evento {//agregrar el implement ConProovedor despues de arrglar la situacion de como hacer eso
    public static final String TIPO="cumpleaños";
    private static final double costoPorInvitado=18000;
    private static final double costoPorHoraMusica=90000;
    private String tematica;
    private double horasMusica;
    private Map<String,Boolean> proovedoresEvento = new HashMap<>();


    public Cumpleanios() {}
    public Cumpleanios(LocalDate fecha, int cantidad_invitados, String horario, String tematica, double horasMusica) {
        super(fecha, cantidad_invitados, horario);
        this.tematica = tematica;
        this.horasMusica = horasMusica;
    }

    public String getTematica() {
        return tematica;
    }
    public void setTematica(String tematica) {
        if (tematica.isEmpty()|| tematica.equals(" ")){
            throw new IllegalArgumentException("La tematica del evento no puede quedar vacio");
        }
        else if (!tematica.equals("clasica")){
            if (!tematica.equals("tematica")){
                if (!tematica.equals("sorpresa")){
                    throw new IllegalArgumentException("La tematica de la fiesta solo puede ser clasica, tematica o sorpresa.");
                }
            }
        }
        this.tematica = tematica;
    }
    public double getHorasMusica() {
        return horasMusica;
    }
    public void setHorasMusica(double horasMusica) {
        if (horasMusica<0||horasMusica>4){
            throw new IllegalArgumentException("Las horas de musica deben estra dentro del rangp de 0 a 4 horas.");
        }
        this.horasMusica = horasMusica;
    }

    public Map<String, Boolean> getProovedoresEvento() {
        return proovedoresEvento;
    }
    public void setProovedoresEvento(Map<String, Boolean> proovedoresEvento) {
        this.proovedoresEvento = proovedoresEvento;
    }

    @Override public String getTipo(){return TIPO;}
    @Override public double calcularCostoTotal(){
        if (getHorario().equals("cena")) {
            return 1.15*(costoPorInvitado*getCantidad_invitados()+costoPorHoraMusica*horasMusica);
        }return costoPorInvitado*getCantidad_invitados()+costoPorHoraMusica*horasMusica;
    }
}
