package dao;
import conexion.ConexionDB;
import modelo.Usuario;
import java.sql.*;
import java.util.*;
public class UsuarioDAO {
    public void insertar(Usuario u) {
        try {
            Connection conn = ConexionDB.conectar();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO usuarios(nombre, correo) VALUES (?, ?)");
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.executeUpdate();
            System.out.println("Insertado");
        } catch (Exception e) {
            System.out.println("Error insertar: " + e.getMessage());
        }
    }
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        try {
            Connection conn = ConexionDB.conectar();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM usuarios");
            while (rs.next()) {
                lista.add(new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("correo")));
            }
        } catch (Exception e) {
            System.out.println("Error listar: " + e.getMessage());
        }
        return lista;
    }
    public void actualizar(Usuario u) {
        try {
            Connection conn = ConexionDB.conectar();
            PreparedStatement ps = conn.prepareStatement("UPDATE usuarios SET nombre=?, correo=? WHERE id=?");
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setInt(3, u.getId());
            ps.executeUpdate();
            System.out.println("Actualizado");
        } catch (Exception e) {
            System.out.println("Error actualizar: " + e.getMessage());
        }
    }
    public void eliminar(int id) {
        try {
            Connection conn = ConexionDB.conectar();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM usuarios WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Eliminado");
        } catch (Exception e) {
            System.out.println("Error eliminar: " + e.getMessage());
        }
    }
}