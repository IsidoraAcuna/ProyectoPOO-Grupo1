package org.example.centroeventoslosaromos.model;
import java.time.LocalDate;

public abstract class Evento {
    private int id;
    private String codigo;
    private LocalDate fecha;
    private int cantidadInvitados;
    private String horario;
    private String estado;
    private String rutCliente;

    public Evento() {}

    public Evento(String codigo,LocalDate fecha, int cantidadInvitados, String horario, String estado,String rutCliente) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.cantidadInvitados = cantidadInvitados;
        this.horario = horario;
        this.estado = estado;
        this.rutCliente = rutCliente;
    }

    public int getId() {
        return id;}

    public void setId(int id) {
        if (id<=0){
            throw new IllegalArgumentException("El id del evento no puede ser menor o igual a cero.");
        }
        this.id = id;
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

    public int getCantidadInvitados() {
        return cantidadInvitados;
    }
    public void setcantidadInvitados(int cantidadInvitados) {
        if (cantidadInvitados<10||cantidadInvitados>30){
            throw new IllegalArgumentException("La cantidad de invitados solo puede estar entre 10 y 30 invitados.");
        }
        this.cantidadInvitados = cantidadInvitados;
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

    public String getRutCliente() {
        return rutCliente;
    }

    public void getRutCliente(String rutCliente) {
        if (rutCliente.isEmpty()|| rutCliente.equals(" ")){
            throw new IllegalArgumentException("El estado del evento no puede quedar vacio");
        }
        this.rutCliente = rutCliente;
    }

    public abstract String getTipo();
    public abstract double calcularCostoTotal();
}