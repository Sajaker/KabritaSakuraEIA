package GestionContenidoUsuarios;

import GestionContenidoUsuarios.*;
import Produccion.DesarrolladorProducto;
import SubsistemaComercial.Productos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Sistema {
    private List<Usuario> usuarios = new ArrayList<>();
    private DesarrolladorProducto desarrollador = new DesarrolladorProducto(1, "Dev", new ArrayList<>());

    // Gestión de usuarios
    public void registrarUsuario(Usuario u) {
        usuarios.add(u);
        System.out.println("Usuario registrado: " + u.getNombre());
    }

    public Usuario login(String email, String password) {
        for (Usuario u : usuarios) {
            if (u.login(email, password)) {
                System.out.println("Bienvenido " + u.getNombre());
                return u;
            }
        }
        System.out.println("Credenciales incorrectas.");
        return null;
    }

    // Gestión de productos
    public void altaProducto(Productos p) {
        desarrollador.altaProducto(p);
    }

    public void listarProductos() {
        desarrollador.listarProductos();
    }

    public List<Productos> getListaProductos() {
        return desarrollador.getListaProductos();
    }
}
