package org.example.centroeventoslosaromos.model;
import java.time.LocalDate;

public abstract class Evento {
    private String codigo;
    private LocalDate fecha;
    private int cantidad_invitados;
    private String horario;
    private String estado;
    private String rut_cliente;

    public Evento() {}

    public Evento(String codigo,LocalDate fecha, int cantidad_invitados, String horario, String estado,String rut_cliente) {
        this.fecha = fecha;
        this.cantidad_invitados = cantidad_invitados;
        this.horario = horario;
        this.estado = estado;
        this.rut_cliente=rut_cliente;
    }

    public String getCodigo() {
        return codigo;}

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo del evento no puede estar vacio.");
        }
        codigo = codigo.trim();
        if (codigo.length() != 11) {
            throw new IllegalArgumentException("Codigo invalido.");
        }

        String iniciales = codigo.substring(0, 3);
        String anioStr = codigo.substring(3, 7);
        String simbolo = codigo.substring(7, 8);
        String digitos = codigo.substring(8, 11);
        if (!iniciales.equals("EV-") || !simbolo.equals("-")) {
            throw new IllegalArgumentException("Codigo invalido.");
        }
        try {
            int anio = Integer.parseInt(anioStr);
            if (anio < 2026 || anio > 2050) {
                throw new IllegalArgumentException("Codigo invalido.");
            }
            for (char c : digitos.toCharArray()) {
                if (!Character.isDigit(c)) {
                    throw new IllegalArgumentException("Codigo invalido.");
                }
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Codigo invalido.");
        }
        this.codigo = codigo;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        if (fecha==null){
            throw new IllegalArgumentException("Es obligatorio ingresar una fecha para poder registrar un evento, este campo no puede quedar vacio.");
        }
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

    public String getRut_cliente() {
        return rut_cliente;
    }

    public void setRut_cliente(String rut_cliente) {
        if (rut_cliente.isEmpty()|| rut_cliente.equals(" ")){
            throw new IllegalArgumentException("El estado del evento no puede quedar vacio");
        }
        this.rut_cliente = rut_cliente;
    }

    public abstract String getTipo();
    public abstract double calcularCostoTotal();
}
