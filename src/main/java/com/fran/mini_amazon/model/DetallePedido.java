package com.fran.mini_amazon.model;
import java.math.BigDecimal;


public class DetallePedido {

    private int id;
    private int pedidoId;
    private long producotId;
    private int cantidad;
    private BigDecimal precioUnitario;


    public DetallePedido() {}

    public DetallePedido(int pedidoId, long producotId, int cantidad, BigDecimal precioUnitario) {
        this.pedidoId = pedidoId;
        this.producotId = producotId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(int pedidoId) {
        this.pedidoId = pedidoId;
    }

    public long getProducotId() {
        return producotId;
    }

    public void setProducotId(long producotId) {
        this.producotId = producotId;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
