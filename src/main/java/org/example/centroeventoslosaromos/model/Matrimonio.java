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
    private Map<String,Boolean> proveedores=new HashMap<>();

    public Matrimonio() {}
    public Matrimonio(LocalDate fecha, int cantidad_invitados, String horario,String estado, boolean ceremoniaEnLugar, int pisosTorta) {
        super(fecha, cantidad_invitados, horario,estado);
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

    public Map<String, Boolean> getProvedores() {
        return proveedores;
    }
    public void setProvedores(Map<String, Boolean> provedores) {
        provedores.put("pateleria",null);
        provedores.put("banda",null);
        provedores.put("ministro de fe",null);
        this.proveedores = provedores;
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
