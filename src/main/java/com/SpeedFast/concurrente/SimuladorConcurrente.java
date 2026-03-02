package com.SpeedFast.concurrente;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimuladorConcurrente {

    public static void ejecutarSimulacion() {
        System.out.println("\n=== Simulacion concurrente de entregas ===");
        System.out.println("[Zona de carga inicializada]\n");

        ZonaDeCarga zona = new ZonaDeCarga();


        zona.agregarPedido(new Pedido(1, "Av. Siempre Viva 2342"));
        zona.agregarPedido(new Pedido(2, "Av. Providencia 123"));
        zona.agregarPedido(new Pedido(3, "Calle los alomos 654"));
        zona.agregarPedido(new Pedido(4, "Calle los palomos 1312"));
        zona.agregarPedido(new Pedido(5, "Av. Reyes 543"));

        System.out.println();


        ExecutorService executor = Executors.newFixedThreadPool(3);
        executor.submit(new RepartidorSimulacion("Nath", zona));
        executor.submit(new RepartidorSimulacion("Hige", zona));
        executor.submit(new RepartidorSimulacion("Diego", zona));

        executor.shutdown();
        try {
            boolean terminado = executor.awaitTermination(2, TimeUnit.MINUTES);
            if (!terminado) {
                System.out.println("Advertencia: algunos repartidores no finalizaron a tiempo.");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            System.out.println("Simulacion interrumpida.");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\n[Zona de carga vacia]");
        System.out.println("Todos los pedidos han sido entregados correctamente.\n");
    }
}
