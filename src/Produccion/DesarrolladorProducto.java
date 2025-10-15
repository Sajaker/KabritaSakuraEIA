package Produccion;

import SubsistemaComercial.Productos;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class DesarrolladorProducto {
    private int DIdesarrolladorProducto;
    private String nombre;
    private List<Productos> productos = new ArrayList<>();


    //Constructor

    public DesarrolladorProducto(int DIdesarrolladorProducto, String nombre, List<Productos> productos) {
        this.DIdesarrolladorProducto = DIdesarrolladorProducto;
        this.nombre = nombre;
        this.productos = productos;
    }

    //Getters y setters

    public int getDIdesarrolladorProducto() {
        return DIdesarrolladorProducto;
    }

    public void setDIdesarrolladorProducto(int DIdesarrolladorProducto) {
        this.DIdesarrolladorProducto = DIdesarrolladorProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProductos(List<Productos> productos) {
        this.productos = productos;
    }

    //Metodos

    public void altaProducto(Productos producto) {
        productos.add(producto);
        System.out.println("Producto registrado con éxito: " + producto.getNombre());
    }

    public void listarProductos() {
        System.out.println("Lista de productos:");
        for (Productos p : productos) {
            System.out.println(p.getIDproducto() + " - " + p.getNombre() + " | $" + p.getPrecio());
        }
    }

    public List<Productos> getListaProductos() {
        return productos;
    }

    public void registrarProductoConsola(DesarrolladorProducto sistema) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese ID del producto:");
        int id = sc.nextInt(); sc.nextLine();

        System.out.println("Ingrese nombre del producto:");
        String nombre = sc.nextLine();

        System.out.println("Ingrese descripción:");
        String descripcion = sc.nextLine();

        System.out.println("Ingrese precio:");
        int precio = sc.nextInt(); sc.nextLine();

        System.out.println("Ingrese stock:");
        String stock = sc.nextLine();

        System.out.println("Ingrese categoría:");
        String categoria = sc.nextLine();

        Date fecha = new Date(); // puedes usar la fecha actual por ahora

        Productos nuevo = new Productos(id, nombre, descripcion, precio, stock, fecha, categoria);
        sistema.altaProducto(nuevo);

    }
}
