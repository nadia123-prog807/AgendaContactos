/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author UserPC
 */


    
import java.util.HashMap;
import java.util.Scanner;

public class AgendaContactos {

    public static void main(String[] args) {

        HashMap<String, String> contactos = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese teléfono: ");
                    String telefono = sc.nextLine();
                    contactos.put(nombre, telefono);
                    System.out.println("Contacto agregado.");
                    break;

                case 2:
                    if (contactos.isEmpty()) {
                        System.out.println("No hay contactos.");
                    } else {
                        System.out.println("\nLista de contactos:");
                        for (String key : contactos.keySet()) {
                            System.out.println(key + ": " + contactos.get(key));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese nombre a buscar: ");
                    String buscar = sc.nextLine();
                    if (contactos.containsKey(buscar)) {
                        System.out.println("Teléfono: " + contactos.get(buscar));
                    } else {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese nombre a eliminar: ");
                    String eliminar = sc.nextLine();
                    if (contactos.containsKey(eliminar)) {
                        contactos.remove(eliminar);
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("No existe ese contacto.");
                    }
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}

