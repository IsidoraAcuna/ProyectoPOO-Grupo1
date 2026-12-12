package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;
import java.util.*;


public class Cumpleanios extends Evento implements ConProveedorExterno {
    public static final String TIPO="cumpleaños";
    private static final double costoPorInvitado=18000;
    private static final double costoPorHoraMusica=90000;
    private String tematica;
    private double horasMusica;
    private boolean pasteleria;
    private boolean banda;
    private boolean ministro;

    public Cumpleanios() {}
    public Cumpleanios(String codigo,LocalDate fecha, int cantidad_invitados, String horario, String estado,String rut_cliente,String tematica, double horasMusica, boolean pasteleria, boolean banda, boolean ministro) {
        super(codigo,fecha, cantidad_invitados, horario,estado,rut_cliente);
        this.tematica = tematica;
        this.horasMusica = horasMusica;
        this.pasteleria = pasteleria;
        this.banda = banda;
        this.ministro = ministro;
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
        if (horasMusica < 0 || horasMusica > 4) {
            throw new IllegalArgumentException("Las horas de musica deben estra dentro del rangp de 0 a 4 horas.");
        }
        this.horasMusica = horasMusica;
    }

    public boolean isPasteleria() {
        return pasteleria;
    }
    public void setPasteleria(boolean pasteleria) {
        this.pasteleria = pasteleria;
    }

    public boolean isBanda() {
        return banda;
    }
    public void setBanda(boolean banda) {
        this.banda = banda;
    }

    public boolean isMinistro() {
        return ministro;
    }
    public void setMinistro(boolean ministro) {
        this.ministro = ministro;
    }

    @Override public String getTipo(){
        return TIPO;}

    @Override public double calcularCostoTotal(){
        if (getHorario().equals("cena")) {
            return 1.15*(costoPorInvitado*getCantidad_invitados()+costoPorHoraMusica*horasMusica);
        }return costoPorInvitado*getCantidad_invitados()+costoPorHoraMusica*horasMusica;
    }
    int count=0;
    @Override public void proveedoresRequeridos() {
        System.out.println("Los proveedores que hay que coordinar para el evento son");
        if (pasteleria) {
            System.out.println("    - Pateleria");
            count += 1;
        }
        if (banda) {
            System.out.println("    - Banda");
            count += 1;
        }
        if (ministro) {
            System.out.println("    - Ministro de fe");
            count += 1;
        }
        if (count == 0) {
            System.out.println("No hay poveedores externos en el evento.");
        }
    }
}
