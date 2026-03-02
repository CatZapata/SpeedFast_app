package com.SpeedFast.concurrente;

import java.util.concurrent.ThreadLocalRandom;

public class RepartidorSimulacion implements Runnable {

    private final String nombre;
    private final ZonaDeCarga zona;

    public RepartidorSimulacion(String nombre, ZonaDeCarga zona) {
        this.nombre = nombre;
        this.zona = zona;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Pedido pedido = zona.retirarPedido();
                if (pedido == null) {
                    if (zona.estaVacia()) {
                        synchronized (System.out) {
                            System.out.println("[RepartidorSimulacion - " + nombre + "] No hay mas pedidos. Finaliza su turno.");
                        }
                        break;
                    } else continue;
                }


                synchronized (System.out) {
                    System.out.println("────────────────────────────────────────────");
                    System.out.println("[RepartidorSimulacion - " + nombre + "] Retirando pedido #" + pedido.getId() + "...");
                    pedido.setEstado(EstadoPedido.EN_REPARTO);
                    System.out.println("[RepartidorSimulacion - " + nombre + "] Estado: " + pedido.getEstado());
                    System.out.println("[RepartidorSimulacion - " + nombre + "] Entregando pedido #" + pedido.getId() + "...");
                }


                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 2001));


                synchronized (System.out) {
                    pedido.setEstado(EstadoPedido.ENTREGADO);
                    System.out.println("[RepartidorSimulacion - " + nombre + "] Estado: " + pedido.getEstado());
                    System.out.println("────────────────────────────────────────────\n");
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            synchronized (System.out) {
                System.out.println("[RepartidorSimulacion - " + nombre + "] Error: " + e.getMessage());
            }
        }
    }
}
