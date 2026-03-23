package main;
import dao.UsuarioDAO;
import modelo.Usuario;
public class Main {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();
        Usuario u = new Usuario(0, "Alexander", "alex@email.com");
        dao.insertar(u);
        for (Usuario user : dao.listar()) {
            System.out.println(user.getId() + " - " + user.getNombre());
        }
        u.setId(1);
        u.setNombre("Actualizado");
        dao.actualizar(u);
        dao.eliminar(1);
    }
}