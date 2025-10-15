package SubsistemaComercial;

import java.util.Date;

public class Carrito {
        private int IDcarrito;
        private Date fechaCreacion;

        //Constructor

        public Carrito(int IDcarrito, Date fechaCreacion) {
            this.IDcarrito = IDcarrito;
            this.fechaCreacion = fechaCreacion;
        }

        //Getters y setters

        public int getIDcarrito() {
            return IDcarrito;
        }

        public void setIDcarrito(int IDcarrito) {
            this.IDcarrito = IDcarrito;
        }

        public Date getFechaCreacion() {
            return fechaCreacion;
        }

        public void setFechaCreacion(Date fechaCreacion) {
            this.fechaCreacion = fechaCreacion;
        }
}
