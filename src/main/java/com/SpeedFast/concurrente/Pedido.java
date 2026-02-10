package com.SpeedFast.concurrente;

public class Pedido {
    private final int id;
    private final String direccionEntrega;
    private EstadoPedido estado;

    public Pedido(int id, String direccionEntrega) {
        this.id = id;
        this.direccionEntrega = direccionEntrega;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() { return id; }
    public String getDireccionEntrega() { return direccionEntrega; }

    public synchronized EstadoPedido getEstado() { return estado; }
    public synchronized void setEstado(EstadoPedido nuevo) { this.estado = nuevo; }

    @Override
    public String toString() {
        return "Pedido #" + id + " (" + direccionEntrega + " - " + estado + ")";
    }
}
