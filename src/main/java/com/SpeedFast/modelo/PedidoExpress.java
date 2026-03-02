package com.SpeedFast.modelo;

import com.SpeedFast.interfaces.Despachable;
import com.SpeedFast.interfaces.Cancelable;

public class PedidoExpress extends Pedido implements Despachable, Cancelable {

    public PedidoExpress(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido Express]");
        System.out.println("Asignando repartidor...");
        System.out.println("→ RepartidorSimulacion mas cercano con disponibilidad inmediata encontrado.");
    }

    @Override
    public int calcularTiempoEntrega() {
        return getDistanciaKm() > 5 ? 15 : 10;
    }

    @Override
    public void despachar() {
        System.out.println("Pedido despachado correctamente.");
    }

    @Override
    public void cancelar() {
        System.out.println("→ Pedido express cancelado exitosamente.");
    }
}