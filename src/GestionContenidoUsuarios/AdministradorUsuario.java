package GestionContenidoUsuarios;

import java.util.Date;

public class AdministradorUsuario extends Usuario{

    public AdministradorUsuario(int ID, String nombre, String email, String passwordHash, String rol, Date fechaRegistro, String estadoCuenta) {
        super(ID, nombre, email, passwordHash, rol, fechaRegistro, estadoCuenta);}

    @Override
    public void agregarUsuario() {
        System.out.println("Cliente agregado: " + getNombre() + " con email " + getEmail());
    }

    @Override
    public void listarUsuarios() {
        System.out.println("ID: " + getID() + " - Nombre: " + getNombre() + " - Rol: " + getRol());
    }

    @Override
    public boolean login(String email, String password) {
        // Validamos email y password
        return this.getEmail().equals(email) && this.getPasswordHash().equals(password);
    }
}
