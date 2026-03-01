package com.SpeedFast.modelo;


public abstract class Pedido {
    private int idPedido;
    private String direccionEntrega;
    private double distanciaKm;
    private String repartidorAsignado;

    public Pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
    }

    public void mostrarResumen() {
        System.out.println("Pedido #" + idPedido);
        System.out.println("Direccion: " + direccionEntrega);
        System.out.println("Distancia: " + distanciaKm + " km");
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
}