package OperacionesOcultas;

public class ConsejoSombrio {
    private int IDconsejoSombrio;
    private int nombreClave;

    //Constructor

    public ConsejoSombrio(int IDconsejoSombrio, int nombreClave) {
        this.IDconsejoSombrio = IDconsejoSombrio;
        this.nombreClave = nombreClave;
    }

    //Getters y setters

    public int getIDconsejoSombrio() {
        return IDconsejoSombrio;
    }

    public void setIDconsejoSombrio(int IDconsejoSombrio) {
        this.IDconsejoSombrio = IDconsejoSombrio;
    }

    public int getNombreClave() {
        return nombreClave;
    }

    public void setNombreClave(int nombreClave) {
        this.nombreClave = nombreClave;
    }
}
