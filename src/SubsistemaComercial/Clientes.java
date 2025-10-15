package SubsistemaComercial;

import GestionContenidoUsuarios.Usuario;
import java.util.Date;

public class Clientes {
    private String direccionEnvio="carrera12";
    private int telefono=123456;
    private String metodoPago="mastercard";

    //Constructor
    public Clientes(String direccionEnvio, int telefono, String metodoPago) {
        super();
        this.direccionEnvio = direccionEnvio;
        this.telefono = telefono;
        this.metodoPago = metodoPago;
    }

    //Getters y setters

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
}
