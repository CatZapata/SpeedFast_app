package com.SpeedFast.modelo;

public abstract class Pedido {
    private int idPedido;
    private String direccionEntrega;
    private double distanciaKm;
    private String repartidorAsignado;

    private String tipo;
    private String estado;


    public Pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
        this.estado = "PENDIENTE";
        this.tipo = getClass().getSimpleName().replace("Pedido", "").toUpperCase();
    }

    public Pedido(int idPedido, String direccionEntrega, String tipo, String estado) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipo = tipo;
        this.estado = estado;
        this.distanciaKm = 0;
    }

    public void mostrarResumen() {
        System.out.println("Pedido #" + idPedido);
        System.out.println("Direccion: " + direccionEntrega);
        System.out.println("Distancia: " + distanciaKm + " km");
        System.out.println("Tipo: " + tipo);
        System.out.println("Estado: " + estado);
    }

    public abstract int calcularTiempoEntrega();
    public abstract void asignarRepartidor();

    public void asignarRepartidor(String nombre) {
        this.repartidorAsignado = nombre;
        System.out.println("→ Pedido asignado a " + nombre);
    }

    public int getIdPedido() { return idPedido; }
    public String getDireccionEntrega() { return direccionEntrega; }
    public double getDistanciaKm() { return distanciaKm; }
    public String getRepartidorAsignado() { return repartidorAsignado; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}