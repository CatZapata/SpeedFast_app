package com.SpeedFast.concurrente;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class ZonaDeCarga {

    private final BlockingQueue<Pedido> cola = new LinkedBlockingQueue<>();

    public synchronized void agregarPedido(Pedido p) {
        if (p == null) return;
        p.setEstado(EstadoPedido.PENDIENTE);
        cola.offer(p);
        System.out.println("Pedido #" + p.getId() + " agregado. Destino: " + p.getDireccionEntrega());
    }

    public synchronized Pedido retirarPedido() {
        try {
            return cola.poll(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public boolean estaVacia() { return cola.isEmpty(); }
}
