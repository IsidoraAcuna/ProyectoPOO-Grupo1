package org.example.centroeventoslosaromos.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Matrimonio extends Evento implements ConProveedorExterno{
    public static final String TIPO="matrimonio";
    private static final double costoPorInvitado = 32000;
    private static final double costoCeremoniaEnLugar =250000;
    private static final double costoPorPisoTorta =35000;
    private boolean ceremoniaEnLugar;
    private int pisosTorta;
    private boolean pasteleria;
    private boolean banda;
    private boolean ministro;

    public Matrimonio() {}

    public Matrimonio(String codigo,LocalDate fecha, int cantidad_invitados, String horario, String estado, String rut_cliente,boolean ceremoniaEnLugar, int pisosTorta, boolean pasteleria, boolean banda, boolean ministro) {
        super(codigo,fecha, cantidad_invitados, horario,estado,rut_cliente);
        this.ceremoniaEnLugar = ceremoniaEnLugar;
        this.pisosTorta = pisosTorta;
        this.pasteleria = pasteleria;
        this.banda = banda;
        this.ministro = ministro;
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
