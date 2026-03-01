package com.SpeedFast.modelo;

import com.SpeedFast.interfaces.Despachable;
import com.SpeedFast.interfaces.Cancelable;

public class PedidoEncomienda extends Pedido implements Despachable, Cancelable {

    public PedidoEncomienda(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido Encomienda]");
        System.out.println("Asignando repartidor...");
        System.out.println("→ Validando peso y embalaje... OK");
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) Math.round(20 + 1.5 * getDistanciaKm());
    }

    @Override
    public void despachar() {
        System.out.println("Pedido despachado correctamente.");
    }

    @Override
    public void cancelar() {
        System.out.println("→ Pedido de encomienda cancelado exitosamente.");
    }
}