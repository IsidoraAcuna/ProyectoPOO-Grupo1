package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;

public class Matrimonio extends Evento{
    public static final String TIPO="matrimonio";
    private static final double costoPorInvitado = 32000;
    private static final double costoCeremoniaEnLugar =250000;
    private static final double costoPorPisoTorta =35000;
    private boolean ceremoniaEnLugar;
    private int pisosTorta;

    public Matrimonio() {}
    public Matrimonio(LocalDate fecha, int cantidad_invitados, String horario, boolean ceremoniaEnLugar, int pisosTorta) {
        super(fecha, cantidad_invitados, horario);
        this.ceremoniaEnLugar = ceremoniaEnLugar;
        this.pisosTorta = pisosTorta;
    }
    public boolean isCeremoniaEnLugar() {
        return ceremoniaEnLugar;
    }
    public void setCeremoniaEnLugar(boolean ceremoniaEnLugar) {
        this.ceremoniaEnLugar = ceremoniaEnLugar;
    }

    public int getPisosTorta() {
        return pisosTorta;
    }
    public void setPisosTorta(int pisosTorta) {
        if (pisosTorta<1||pisosTorta>5){
            throw new IllegalArgumentException("La cantidad de pisos de la torta solo puede estar entre 1 y 5 pisos.");
        }
        this.pisosTorta = pisosTorta;
    }
    @Override public String getTipo(){return TIPO;}
    @Override public double calcularCostoTotal(){
        if (getHorario().equals("cena")) {
            if (ceremoniaEnLugar) {
                return 1.15*(costoPorInvitado * getCantidad_invitados() + costoCeremoniaEnLugar + costoPorPisoTorta * getPisosTorta());
            }return 1.15*(costoPorInvitado * getCantidad_invitados() + costoPorPisoTorta * getPisosTorta());
        }
        else if (ceremoniaEnLugar) {
            return costoPorInvitado * getCantidad_invitados() + costoCeremoniaEnLugar + costoPorPisoTorta * getPisosTorta();
        }return costoPorInvitado * getCantidad_invitados() + costoPorPisoTorta * getPisosTorta();
    }
}
