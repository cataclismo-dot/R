package IO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class BaseDatos {
	
	public static Connection abrirConexion() {

		String url = "jdbc:mysql://localhost:3306/ejemplopersistenciadb";
		String usuario = "root";
		String password = "";
		
		
		Connection conexion = null;
		try {
			conexion = DriverManager.getConnection(url, usuario, password);
			System.out.println("Conexión exitosa!");
			
			  
		
		} catch (SQLException e) {
			System.out.println("Error en la conexión...");
			
			e.printStackTrace();
		}
		return conexion;
		
	}
	
	public static void cerrarConexion(Connection conexion) {
		
		try {
			conexion.close();
		} catch (SQLException e) {
			System.out.println("Error al cerrar la conexion con BDs");
		}
		
		
	}
	
	
	
	
}	
