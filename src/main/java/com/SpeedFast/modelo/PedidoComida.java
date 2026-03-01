package com.SpeedFast.modelo;


import com.SpeedFast.interfaces.Despachable;
import com.SpeedFast.interfaces.Cancelable;

public class PedidoComida extends Pedido implements Despachable, Cancelable {

    public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido Comida]");
        System.out.println("Asignando repartidor...");
        System.out.println("→ Verificando mochila termica... OK");
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) (15 + 2 * getDistanciaKm());
    }

    @Override
    public void despachar() {
        System.out.println("Pedido despachado correctamente.");
    }

    @Override
    public void cancelar() {
        System.out.println("→ Pedido de comida cancelado exitosamente.");
    }
}