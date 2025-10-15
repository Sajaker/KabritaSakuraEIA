import GestionContenidoUsuarios.*;
import Produccion.DesarrolladorProducto;
import SubsistemaComercial.*;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        Scanner sc = new Scanner(System.in);
        Usuario usuarioActual = null;

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Log-in");
            System.out.println("3. Alta de producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Registrar compra");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: // Registrar usuario
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    usuarioActual = new AdministradorUsuario(
                            sistema.getListaProductos().size() + 1,
                            nombre, email, password,
                            "Administrador", new Date(), "Activo"
                    );
                    sistema.registrarUsuario(usuarioActual);
                    break;

                case 2: // Log-in
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();
                    usuarioActual = sistema.login(e, p);
                    break;

                case 3: // Alta de producto
                    if (usuarioActual == null) {
                        System.out.println("Debe iniciar sesión.");
                        break;
                    }
                    System.out.print("ID Producto: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreP = sc.nextLine();
                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();
                    System.out.print("Precio: ");
                    int precio = sc.nextInt(); sc.nextLine();
                    System.out.print("Stock: ");
                    String stock = sc.nextLine();
                    System.out.print("Categoría: ");
                    String cat = sc.nextLine();

                    Productos nuevo = new Productos(id, nombreP, desc, precio, stock, new Date(), cat);
                    sistema.altaProducto(nuevo);
                    break;

                case 4: // Listar productos
                    sistema.listarProductos();
                    break;

                case 5: // Registrar compra
                    if (usuarioActual == null) {
                        System.out.println("Debe iniciar sesión.");
                        break;
                    }
                    registrarCompra(sistema, sc);
                    break;

                case 6: // Salir
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }

    // Método auxiliar para registrar compra
    private static void registrarCompra(Sistema sistema, Scanner sc) {
        Compra compra = new Compra(1, "PAGADA");

        boolean seguir = true;
        while (seguir) {
            sistema.listarProductos();
            System.out.print("Ingrese el ID del producto a comprar: ");
            int id = sc.nextInt();

            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();

            Productos elegido = null;
            for (Productos p : sistema.getListaProductos()) {
                if (p.getIDproducto() == id) {
                    elegido = p;
                    break;
                }
            }

            if (elegido != null) {
                LineaCompra linea = new LineaCompra(cantidad, elegido.getPrecio());
                compra.agregarLinea(linea);
                System.out.println("Producto agregado.");
            } else {
                System.out.println("Producto no encontrado.");
            }

            System.out.print("¿Agregar otro producto? (s/n): ");
            String op = sc.next();
            if (op.equalsIgnoreCase("n")) {
                seguir = false;
            }
        }

        compra.mostrarDetalle();
    }
}