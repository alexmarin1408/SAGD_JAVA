package conexion;
import java.sql.Connection;
import java.sql.DriverManager;
public class ConexionDB {
    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sagd","root","");
            System.out.println("Conectado correctamente");
        } catch (Exception e) {
            System.out.println("Error conexion: " + e.getMessage());
        }
        return conn;
    }
}