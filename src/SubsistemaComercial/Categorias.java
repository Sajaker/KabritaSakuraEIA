package SubsistemaComercial;

public class Categorias {
    private int IDcategoria;
    public String nombre;
    public String descripcion;

    //Constructor

    public Categorias(int IDcategoria, String nombre, String descripcion) {
        this.IDcategoria = IDcategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    //Getters y setters

    public int getIDcategoria() {
        return IDcategoria;
    }

    public void setIDcategoria(int IDcategoria) {
        this.IDcategoria = IDcategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
