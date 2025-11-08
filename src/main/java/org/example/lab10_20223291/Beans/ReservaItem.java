package org.example.lab10_20223291.Beans;

import java.sql.Timestamp;

public class ReservaItem {

    private int idItem;
    private Usuario idUsuario;
    private TicketTipo idTicketTipo;
    private int cantidad;
    private Timestamp agregadoEn;

    public ReservaItem() {
    }

    public int getIdItem() {
        return idItem;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public Usuario getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Usuario idUsuario) {
        this.idUsuario = idUsuario;
    }

    public TicketTipo getIdTicketTipo() {
        return idTicketTipo;
    }

    public void setIdTicketTipo(TicketTipo idTicketTipo) {
        this.idTicketTipo = idTicketTipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Timestamp getAgregadoEn() {
        return agregadoEn;
    }

    public void setAgregadoEn(Timestamp agregadoEn) {
        this.agregadoEn = agregadoEn;
    }
}

