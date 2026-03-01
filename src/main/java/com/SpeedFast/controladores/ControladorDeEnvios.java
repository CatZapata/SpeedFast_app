package com.SpeedFast.controladores;

import com.SpeedFast.interfaces.Rastreable;
import java.util.ArrayList;
import java.util.List;

public class ControladorDeEnvios implements Rastreable {
    private List<String[]> historial = new ArrayList<>();

    public void agregarAlHistorial(String tipoPedido, int id, String repartidor, double distancia, int tiempo) {
        historial.add(new String[]{
                tipoPedido,
                String.valueOf(id),
                repartidor,
                distancia + " km",
                tiempo + " min"
        });
    }

    @Override
    public void verHistorial() {
        System.out.println("\n=== Historial de entregas ===");
        if (historial.isEmpty()) {
            System.out.println("No hay entregas registradas aun.");
        } else {
            for (String[] registro : historial) {
                System.out.println("- " + registro[0] + " #" + registro[1] + " – entregado por " + registro[2]
                        + " (" + registro[3] + ", " + registro[4] + ")");
            }
        }
    }
}