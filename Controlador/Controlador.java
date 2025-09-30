package Controlador;

import java.util.ArrayList;
import java.util.List;
import Modelo.Vehiculo;
import Modelo.CalculadoraImpuestos;
import Vista.VistaConsola;

public class Controlador {
    private List<Vehiculo> vehiculos;
    private CalculadoraImpuestos calculadora;
    private VistaConsola vista;
    private int contadorId;

    public Controlador(CalculadoraImpuestos calculadora, VistaConsola vista) {
        this.vehiculos = new ArrayList<>();
        this.calculadora = calculadora;
        this.vista = vista;
        this.contadorId = 1;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1: // Registrar vehículo
                    Vehiculo nuevo = vista.registrarVehiculo(contadorId++);
                    vehiculos.add(nuevo);
                    vista.mostrarMensaje("✅ Vehículo registrado con ID: " + nuevo.getId());
                    break;

                case 2: // Listar vehículos
                    vista.mostrarVehiculos(vehiculos);
                    break;

                case 3: // Consultar y calcular impuesto
                    if (vehiculos.isEmpty()) {
                        vista.mostrarMensaje("⚠️ No hay vehículos registrados para calcular impuestos.");
                    } else {
                        // Ahora solo pedimos el ID directamente
                        int idBuscado = vista.solicitarIdVehiculo();
                        Vehiculo elegido = buscarVehiculo(idBuscado);

                        if (elegido == null) {
                            vista.mostrarMensaje("❌ No se encontró un vehículo con ese ID.");
                        } else {
                            // Solo mostramos el vehículo elegido
                            vista.mostrarMensaje("\n--- Vehículo seleccionado ---");
                            vista.mostrarMensaje(elegido.toString());

                            // Preguntamos por los descuentos
                            boolean pronto = vista.preguntar("¿Aplica pronto pago?");
                            boolean publico = vista.preguntar("¿Es de servicio público?");
                            boolean traslado = vista.preguntar("¿Aplica traslado de cuenta?");

                            // Calculamos el impuesto
                            calculadora.calcularImpuesto(elegido, pronto, publico, traslado);
                        }
                    }
                    break;

                case 4:
                    vista.mostrarMensaje("👋 Saliendo del sistema...");
                    break;

                default:
                    vista.mostrarMensaje("❌ Opción no válida.");
            }
        } while (opcion != 4);
    }

    private Vehiculo buscarVehiculo(int id) {
        for (Vehiculo v : vehiculos) {
            if (v.getId() == id) return v;
        }
        return null;
    }
}