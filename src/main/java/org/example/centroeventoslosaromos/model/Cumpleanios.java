package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;
import java.util.*;


public class Cumpleanios extends Evento implements ConProveedorExterno {
    public static final String TIPO="cumpleaños";
    private static final double costoPorInvitado=18000;
    private static final double costoPorHoraMusica=90000;
    private String tematica;
    private double horasMusica;
    private Map<String,Boolean> proveedores=new HashMap<>();

    public Cumpleanios() {}
    public Cumpleanios(LocalDate fecha, int cantidad_invitados, String horario,String estado, String tematica, double horasMusica) {
        super(fecha, cantidad_invitados, horario,estado);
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

    public Map<String, Boolean> getProvedores() {
        return proveedores;
    }
    public void setProvedores(Map<String, Boolean> provedores) {
        provedores.put("pateleria",null);
        provedores.put("banda",null);
        provedores.put("ministro de fe",null);
        this.proveedores = provedores;
    }

    @Override public String getTipo(){
        return TIPO;}

    @Override public double calcularCostoTotal(){
        if (getHorario().equals("cena")) {
            return 1.15*(costoPorInvitado*getCantidad_invitados()+costoPorHoraMusica*horasMusica);
        }return costoPorInvitado*getCantidad_invitados()+costoPorHoraMusica*horasMusica;
    }
    private String contenido;
    @Override
    public String proveedoresRequerios() {
        for (Map.Entry<String, Boolean> entry : proveedores.entrySet()) {
            String clave = entry.getKey();
            Boolean valor = entry.getValue();
            if (valor){
                contenido+=", "+clave;
            }
        }
        if (contenido.isEmpty()){
            return "El evento no tiene proveedores externos que haya que coordinar";
        }return contenido;
    }
}
