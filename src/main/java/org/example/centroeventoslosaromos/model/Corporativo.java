package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;

public class Corporativo extends Evento{
    public static final String TIPO="Corporativo";
    private static final double costoPorInvitado = 22000;
    private static final double costoUsoEquipoCompleto =150000;
    private static final double costoPorCofeeBreak =4000;
    private String equipoAudiovisual;
    private int coffeBreaks;

    public Corporativo() {}
    public Corporativo(String codigo,LocalDate fecha, int cantidad_invitados, String horario,String estado,String rut_cliente ,String equipoAudiovisual, int coffeBreaks) {
        super(codigo,fecha, cantidad_invitados, horario,estado,rut_cliente);
        this.equipoAudiovisual = equipoAudiovisual;
        this.coffeBreaks = coffeBreaks;
    }

    public String getEquipoAudiovisual() {
        return equipoAudiovisual;
    }
    public void setEquipoAudiovisual(String equipoAudiovisual) {
        if (equipoAudiovisual.isEmpty()|| equipoAudiovisual.equals(" ")){
            throw new IllegalArgumentException("El equipo audiovisual del evento no puede quedar vacio");
        }
        else if (!equipoAudiovisual.equals("basico")){
            if (!equipoAudiovisual.equals("completo")){
                throw new IllegalArgumentException("El equipo audiovisual del evento solo puede ser basico o completo.");
            }
        }
        this.equipoAudiovisual = equipoAudiovisual;
    }

    public int getCoffeBreaks() {
        return coffeBreaks;
    }
    public void setCoffeBreaks(int coffeBreaks) {
        if (coffeBreaks<0||coffeBreaks>4){
            throw new IllegalArgumentException("La cantidad de coffe breaks del evento solo puede estar de 1 a 4 breaks.");
        }
        this.coffeBreaks = coffeBreaks;
    }

    @Override public String getTipo(){return TIPO;}
    @Override public double calcularCostoTotal() {
        if (getHorario().equals("cena")) {
            if (equipoAudiovisual.equals("completo")){
                return 1.15*(costoPorInvitado * getCantidad_invitados() + costoUsoEquipoCompleto + costoPorCofeeBreak * getCantidad_invitados() * coffeBreaks);
            }return 1.15*(costoPorInvitado * getCantidad_invitados() + costoPorCofeeBreak * getCantidad_invitados() * coffeBreaks);
        }
        else if (equipoAudiovisual.equals("completo")){
            return costoPorInvitado * getCantidad_invitados() + costoUsoEquipoCompleto + costoPorCofeeBreak * getCantidad_invitados() * coffeBreaks;
        }return costoPorInvitado * getCantidad_invitados() + costoPorCofeeBreak * getCantidad_invitados() * coffeBreaks;
    }
}