package Produccion;

import OperacionesOcultas.TrabajadorEsclavizado;
import java.util.ArrayList;
import java.util.List;

public class Fabrica {
    private int IDfabrica;
    public String pais;
    public String ciudad;
    private int capacidad;
    private String nivelAutomatizacion;

    //Relacion *->1 trabajadorEsclavizado->Fabrica
    private List<TrabajadorEsclavizado> trabajadores;

    //constructor
    public Fabrica(int IDfabrica, String pais, String ciudad, int capacidad, String nivelAutomatizacion) {
        this.IDfabrica = IDfabrica;
        this.pais = pais;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
        this.nivelAutomatizacion = nivelAutomatizacion;
    }

    //Getters y setters

    public int getIDfabrica() {
        return IDfabrica;
    }

    public void setIDfabrica(int IDfabrica) {
        this.IDfabrica = IDfabrica;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getNivelAutomatizacion() {
        return nivelAutomatizacion;
    }

    public void setNivelAutomatizacion(String nivelAutomatizacion) {
        this.nivelAutomatizacion = nivelAutomatizacion;
    }

    public List<TrabajadorEsclavizado> getTrabajadores() {
        return trabajadores;
    }

    public void setTrabajadores(List<TrabajadorEsclavizado> trabajadores) {
        this.trabajadores = trabajadores;
    }
}
