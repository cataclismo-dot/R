package eJER1_Operacionesbasicasconficheros;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * EJERCICIO 3: Lectura de datos de un fichero Realizar un programa en Java que:
 * 
 * Crear una clase Usuario con los atributos nombre, mail y password, un
 * constructor que reciba los tres valores y el método toString(). En el método
 * main: Crear una variable de tipo String llamada nombreFichero y asignarle el
 * valor usuarios.txt. Crear un ArrayList de tipo Usuario llamado listaUsuarios.
 * Dentro de un bloque try-catch: Crear un objeto FileReader asociado al
 * fichero. Crear un objeto BufferedReader asociado al FileReader. Leer el
 * fichero línea a línea con readLine() mediante un bucle while, hasta que la
 * línea leída sea null. Para cada línea: Separar los datos con el método
 * split(";"). Comprobar que la línea contiene exactamente 3 datos. Si no es
 * así, mostrar el mensaje “Línea incorrecta: “ seguido de la línea. Si es
 * correcta, crear un objeto Usuario con los datos leídos y añadirlo al
 * ArrayList. Cerrar el BufferedReader con close(), lo que cierra también el
 * FileReader y el fichero. Mostrar el título “LISTADO DE USUARIOS” y recorrer
 * el ArrayList con un bucle for-each, mostrando cada usuario con toString().
 * Capturar la excepción IOException y mostrar un mensaje de error indicando que
 * no se ha podido leer el fichero.
 * 
 */

public class Fichero3Read {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String nombreFichero = "usuarios.txt";
		ArrayList<Usuario> listaUsuarios = new ArrayList();

		try {
			FileReader fr = new FileReader(nombreFichero);
			BufferedReader br = new BufferedReader(fr);

			String linea;

			linea = br.readLine();

			while (linea != null) {
				String[] parte = linea.split(";");

				if (parte.length != 3)
					System.out.println("Linea incorrecta..." + linea);
				else {
					String nombre = parte[0];
					String mail = parte[1];
					String password = parte[2];

					Usuario usu = new Usuario(nombre, mail, password);
					listaUsuarios.add(usu);
				}
				linea = br.readLine();

			}
			br.close();
			System.out.println("************** LISTADO DE USUARIOS *****************");
			
			for (Usuario usu: listaUsuarios) {
				
				System.out.println(usu.toString());
			}

		} catch (IOException e) {
			System.out.println("ERROR: Error al leer el fichero!");
		}

	}

}
