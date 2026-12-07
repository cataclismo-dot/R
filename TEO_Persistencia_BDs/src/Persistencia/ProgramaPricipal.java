package Persistencia;

/**
 * Este ha sido el apartado del TEMA2_NF4 

* TEO: Tema 02 - Persistencia en BDs con JAVA
* 
* VT - Conexión a BDs (MySQL):
* 
* 1. Conexión básica a la base de datos

* En este video se explica como conectar a una base de datos MySQL y la cierre. La conexión y el cierre se realizarán 
* directamente dentro del método main, sin encapsular la lógica en métodos separados. Se gestionan las excepciones 
* mediante un bloque try-catch y mostrar mensajes por consola indicando si la conexión se ha abierto y cerrado correctamente.
* 
*/

/**
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ProgramaPricipal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String url = "jdbc:mysql://localhost:3306/ejemplopersistenciadb";
		String usuario = "root";
		String password = "";
		
		try {
			Connection conexion = DriverManager.getConnection(url, usuario, password);
			System.out.println("Conexión exitosa!");
			
			//Cerrar conexión
			conexion.close();
		} catch (SQLException e) {
			System.out.println("Error en la conexión...");
			
			e.printStackTrace();
		}
		
		
	}

}*/





/**
* 2. Conexión encapsulada en métodos

* En este otro video se puede ver la conexión a una base de datos MySQL mediante una clase auxiliar. Esta clase contiene 
* los métodos estáticos abrirConexion() y cerrarConexion(), encapsulando toda la lógica de conexión y cierre. El método 
* main únicamente deberá llamar a dichos métodos
 */


import java.sql.Connection;

import java.sql.SQLException;

import IO.BaseDatos;



public class ProgramaPricipal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection conexion = BaseDatos.abrirConexion();
		
		
	}
	
}		
