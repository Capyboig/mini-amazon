package com.fran.mini_amazon.model;
import java.sql.Timestamp;
import java.math.BigDecimal;


public class Pedido {
    private int id;
    private int usuarioId;
    private Timestamp fecha;
    private String metodoPago;
    private String estado;
    private BigDecimal total;


    public Pedido () {}

    public Pedido(int id, int usuarioId, String metodoPago, String estado, BigDecimal total) {
        this.usuarioId = usuarioId;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.total = total;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
