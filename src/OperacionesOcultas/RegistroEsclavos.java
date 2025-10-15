package OperacionesOcultas;

public class RegistroEsclavos {
    private String ultimoAcceso;
    private String nivelCifrado;

    //Constructor

    public RegistroEsclavos(String ultimoAcceso, String nivelCifrado) {
        this.ultimoAcceso = ultimoAcceso;
        this.nivelCifrado = nivelCifrado;
    }

    //Getters y setters

    public String getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(String ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    public String getNivelCifrado() {
        return nivelCifrado;
    }

    public void setNivelCifrado(String nivelCifrado) {
        this.nivelCifrado = nivelCifrado;
    }
}
