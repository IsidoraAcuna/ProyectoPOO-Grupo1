package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;

public class Cumpleanios extends Evento{
    public static final String TIPO="cumpleaños";
    private static final double costoPorInvitado=18000;
    private static final double costoPorHoraMusica=90000;
    private String tematica;
    private int horasMusica;

    public Cumpleanios() {}
    public Cumpleanios(LocalDate fecha, int cantidad_invitados, String horario, String tematica, int horasMusica) {
        super(fecha, cantidad_invitados, horario);
        this.tematica = tematica;
        this.horasMusica = horasMusica;
    }

    public String getTematica() {
        return tematica;
    }
    public void setTematica(String tematica) {
        if (!tematica.equals("clasica")){
            if (!tematica.equals("tematica")){
                if (!tematica.equals("sorpresa")){
                    throw new IllegalArgumentException("La tematica de la fiesta solo puede ser clasica, tematica o sorpresa.");
                }
            }
        }
        this.tematica = tematica;
    }

    public int getHorasMusica() {
        return horasMusica;
    }

    public void setHorasMusica(int horasMusica) {
        this.horasMusica = horasMusica;
    }
}
