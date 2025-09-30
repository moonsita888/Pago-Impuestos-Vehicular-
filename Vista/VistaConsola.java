package Vista;

import java.util.List;
import java.util.Scanner;
import Modelo.Vehiculo;

public class VistaConsola {
    private Scanner sc;

    public VistaConsola() {
        sc = new Scanner(System.in);
    }

    public int mostrarMenu() {
        System.out.println("\n=== MENÚ IMPUESTO VEHICULAR ===");
        System.out.println("1. Registrar vehículo");
        System.out.println("2. Listar vehículos registrados");
        System.out.println("3. Consultar impuesto de un vehículo");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public Vehiculo registrarVehiculo(int id) {
        sc.nextLine(); // limpiar buffer
        System.out.print("Ingrese la marca: ");
        String marca = sc.nextLine();

        System.out.print("Ingrese la línea: ");
        String linea = sc.nextLine();

        System.out.print("Ingrese el modelo (año): ");
        int modelo = sc.nextInt();

        System.out.print("Ingrese el valor comercial: ");
        long valor = sc.nextLong();

        return new Vehiculo(id, marca, linea, modelo, valor);
    }

    public void mostrarVehiculos(List<Vehiculo> vehiculos) {
        if (vehiculos.isEmpty()) {
            System.out.println("\n⚠️ No hay vehículos registrados.");
        } else {
            System.out.println("\n--- Vehículos registrados ---");
            for (Vehiculo v : vehiculos) {
                System.out.println(v);
            }
        }
    }

    public int solicitarIdVehiculo() {
        System.out.print("Ingrese el ID del vehículo: ");
        return sc.nextInt();
    }

    public boolean preguntar(String mensaje) {
        System.out.print(mensaje + " (s/n): ");
        return sc.next().equalsIgnoreCase("s");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}