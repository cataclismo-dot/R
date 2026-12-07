package Persistencia;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import IO.BaseDatos;

public class InsercionDatos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// INSERCION DE DATOS CON STATMENET
		
	try(Connection conexion = BaseDatos.abrirConexion();
		Statement st = conexion.createStatement()) {
		
		String query = "INSERT INTO Alumno (nombre, apellidos, edad, mail) VALUES ('David', 'Jordi Pujal', 20, 'dporti@ifp.es');";
		
		st.executeUpdate(query);
		
		System.out.println("Alumno guardado correctamente");
		
	} catch(SQLException e) {
		System.out.println("Error al insertar en la base de datos");
	}
		
	}

}
