package SubsistemaComercial;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Compra {
    private int id;
    private Date fecha;
    private int total;
    private String estado; // "PAGADA", "ENVIADA", etc.
    private List<LineaCompra> lineas = new ArrayList<>();

    public Compra(int id, String estado) {
        this.id = id;
        this.fecha = new Date(); // toma la fecha actual
        this.estado = estado;
        this.total = 0;
    }

    public void agregarLinea(LineaCompra linea) {
        lineas.add(linea);
        total += linea.getSubtotal();
    }

    public int getTotal() {
        return total;
    }

    public void mostrarDetalle() {
        System.out.println("=== COMPRA #" + id + " ===");
        System.out.println("Fecha: " + fecha);
        System.out.println("Estado: " + estado);
        for (LineaCompra l : lineas) {
            System.out.println(l);
        }
        System.out.println("TOTAL: $" + total);
    }
}
