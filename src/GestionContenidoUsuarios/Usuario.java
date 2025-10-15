package GestionContenidoUsuarios;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Usuario {
    private int ID;
    public String nombre;
    private String email;
    private String passwordHash;
    public String rol;
    public Date fechaRegistro;
    private String estadoCuenta;
    private String direccionEnvio;
    private int telefono;
    private String metodoPago;

    //Constructor

    public Usuario(int ID, String nombre, String email, String passwordHash, String rol, Date fechaRegistro, String estadoCuenta) {
        this.ID = ID;
        this.nombre = nombre;
        this.email = email;
        this.passwordHash = passwordHash;
        this.rol = rol;
        this.fechaRegistro = fechaRegistro;
        this.estadoCuenta = estadoCuenta;
    }

    //Getters y setters

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getEstadoCuenta() {
        return estadoCuenta;
    }

    public void setEstadoCuenta(String estadoCuenta) {
        this.estadoCuenta = estadoCuenta;
    }

    //metodos

    public abstract void agregarUsuario();

    public abstract void listarUsuarios();

    public abstract boolean login(String email, String password);

}
