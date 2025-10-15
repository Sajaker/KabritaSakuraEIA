package OperacionesOcultas;

import java.util.Date;

public class TrabajadorEsclavizado {
    private int ID;
    public String nombre;
    public String paisOrigen;
    public int Edad;
    private Date fechaCaptura;
    private String salud;
    public String asgnadoA;

    //Constructor

    public TrabajadorEsclavizado(int ID, String nombre, String paisOrigen, int edad, Date fechaCaptura, String salud, String asgnadoA) {
        this.ID = ID;
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        Edad = edad;
        this.fechaCaptura = fechaCaptura;
        this.salud = salud;
        this.asgnadoA = asgnadoA;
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

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int edad) {
        Edad = edad;
    }

    public Date getFechaCaptura() {
        return fechaCaptura;
    }

    public void setFechaCaptura(Date fechaCaptura) {
        this.fechaCaptura = fechaCaptura;
    }

    public String getSalud() {
        return salud;
    }

    public void setSalud(String salud) {
        this.salud = salud;
    }

    public String getAsgnadoA() {
        return asgnadoA;
    }

    public void setAsgnadoA(String asgnadoA) {
        this.asgnadoA = asgnadoA;
    }
}
