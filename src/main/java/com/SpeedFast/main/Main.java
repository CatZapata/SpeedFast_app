package com.SpeedFast.main;

import java.util.InputMismatchException;
import java.util.Scanner;
import com.SpeedFast.concurrente.SimuladorConcurrente;
import com.SpeedFast.controladores.ControladorDeEnvios;
import com.SpeedFast.modelo.Pedido;
import com.SpeedFast.modelo.PedidoComida;
import com.SpeedFast.modelo.PedidoEncomienda;
import com.SpeedFast.modelo.PedidoExpress;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ControladorDeEnvios controlador = new ControladorDeEnvios();
        Pedido pedidoActual = null;
        boolean salir = false;

        System.out.println("=== Bienvenido a SpeedFast ===");

        while (!salir) {
            try {
                System.out.println("\nMenu principal:");
                System.out.println("1. Crear nuevo pedido");
                System.out.println("2. Asignar repartidor");
                System.out.println("3. Despachar pedido");
                System.out.println("4. Cancelar pedido");
                System.out.println("5. Ver historial");
                System.out.println("6. Simular entregas concurrentes");
                System.out.println("7. Salir");
                System.out.print("Seleccione una opcion: ");

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1 -> pedidoActual = crearPedido(scanner);
                    case 2 -> {
                        if (pedidoActual != null) {
                            System.out.print("Nombre del repartidor: ");
                            String nombre = scanner.nextLine();
                            pedidoActual.asignarRepartidor(nombre);
                            System.out.println("→ RepartidorSimulacion asignado correctamente.");
                        } else {
                            System.out.println("No hay un pedido activo. Crea uno primero.");
                        }
                    }
                    case 3 -> {
                        if (pedidoActual != null) {
                            controlador.agregarAlHistorial(
                                    pedidoActual.getClass().getSimpleName(),
                                    pedidoActual.getIdPedido(),
                                    pedidoActual.getRepartidorAsignado(),
                                    pedidoActual.getDistanciaKm(),
                                    pedidoActual.calcularTiempoEntrega()
                            );
                            System.out.println("Pedido despachado correctamente.");
                            pedidoActual = null;
                        } else {
                            System.out.println("No hay un pedido activo para despachar.");
                        }
                    }
                    case 4 -> {
                        if (pedidoActual != null) {
                            System.out.println("→ Pedido cancelado exitosamente.");
                            pedidoActual = null;
                        } else {
                            System.out.println("No hay un pedido activo para cancelar.");
                        }
                    }
                    case 5 -> controlador.verHistorial();
                    case 6 -> SimuladorConcurrente.ejecutarSimulacion();
                    case 7 -> {
                        salir = true;
                        System.out.println("Saliendo del sistema... ¡Gracias por usar SpeedFast!");
                    }
                    default -> System.out.println("Opcion invalida, intenta nuevamente.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Opcion invalida, intenta nuevamente.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Ocurrio un error inesperado: " + e.getMessage());
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static Pedido crearPedido(Scanner scanner) {
        try {
            System.out.println("\nSeleccione el tipo de pedido:");
            System.out.println("1. Comida");
            System.out.println("2. Encomienda");
            System.out.println("3. Express");
            System.out.print("Opcion: ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese el ID del pedido: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese la direccion de entrega: ");
            String direccion = scanner.nextLine();

            System.out.print("Ingrese la distancia (km): ");
            double distancia = scanner.nextDouble();
            scanner.nextLine();

            Pedido pedido = switch (tipo) {
                case 1 -> new PedidoComida(id, direccion, distancia);
                case 2 -> new PedidoEncomienda(id, direccion, distancia);
                case 3 -> new PedidoExpress(id, direccion, distancia);
                default -> null;
            };

            if (pedido != null) {
                System.out.println("\nPedido creado exitosamente:");
                pedido.mostrarResumen();
                System.out.println("Tiempo estimado de entrega: " + pedido.calcularTiempoEntrega() + " minutos");
            } else {
                System.out.println("Error. No se creo el pedido.");
            }

            return pedido;

        } catch (InputMismatchException e) {
            System.out.println("Error: Opcion invalida, intenta nuevamente.");
            scanner.nextLine();
            return null;
        } catch (Exception e) {
            System.out.println("Error al crear el pedido: " + e.getMessage());
            return null;
        }
    }
}
