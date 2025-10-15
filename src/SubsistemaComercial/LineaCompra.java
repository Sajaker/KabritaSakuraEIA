package SubsistemaComercial;

public class LineaCompra {
    private int cantidad;
    private int precioUnit;
    private int subtotal;

    public LineaCompra(int cantidad, int precioUnit) {
        this.cantidad = cantidad;
        this.precioUnit = precioUnit;
        this.subtotal = cantidad * precioUnit;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getPrecioUnit() {
        return precioUnit;
    }

    public int getSubtotal() {
        return subtotal;
    }

    @Override
    public String toString() {
        return "Cantidad: " + cantidad +
                ", Precio Unitario: $" + precioUnit +
                ", Subtotal: $" + subtotal;
    }
}
