package eJER1_Operacionesbasicasconficheros;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * ESCRITURA DE DATOS EN UN FICHERO
 * EJERCICIO 2 - Guardadr datos con BufferedWriter
 * 
 * Crea un programa que:
 * 
 * Pida por teclado: Nombre, Email, Password
 * 
 * Guarde los datos en un fichero de texto plano llamado usuarios.txt. Cada usuario debe guardarse en una línea con formato
 * tipico csv: nombre;email;password pq mas en adelante vamos a leer los datos de ese fichero y los guardaremos en un array list
 * de tipo, x ejemplo, una clase Usuario que tuviese esos 3 atributos! 
 * 
 * El programa debe permitir añadir multiples usuarios sin borrar los anteriores.
 */

public class Ficheros2Writer {
	
	/**
	 * Vamos a hacer un programa que nos permita escribir en un fichero:)
	 * hasta ahora cuando ejecutamos un programa no teniamos persistencia de la informacion, los valores de las variables se guardaban
	 * en memoria y obviamente cuando parabamos el programa ya perdiamos el valor y teníamos que volver a escribir...
	 * @param args
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String nombreFichero = "usuarios.txt";
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Nombre: ");
		String nombre = sc.nextLine();
		
		System.out.println("Correo electronico: ");
		String mail = sc.nextLine();
		
		System.out.println("Password: ");
		String password = sc.nextLine();
		
/**
 * hemos creado un Scanner que me tomaría esos datos y lo que vamos a hacer es que esos datos mer los guarde dentro de un fichero:)
 * para ello necesitaremos varios cositas:
 * 1º utilizaremos FileWriter que le llamaremos fw, crearemos una variable fw que es de tipo FileWriter, y aqui le pasaremos el
 * nombre del fichero (nombreFichero, y pondremos un true para que nos haga Append); !
 * ¿QUÉ SIGNIFICA? que si yo no le pongo ese true, cada vez que ejecuta el programa, me creara un fichero, que ahora lo llamaré
 * con String nombreFichero = "usuarios.txt"; 
 * lo que va a hacer es asociar el filewriter en modo lectura...
 */

		try {
			FileWriter fw = new FileWriter(nombreFichero, true);
			BufferedWriter bw = new BufferedWriter(fw);
			
/**
 * fijarse, si ahora hago bw. me saltan diferentes metodos entre cuales Write al cual le podremos pasar un string
 * en nuestro caso sera una cadena de texto (nombre; email...) + un bw.newLine(); - mas propio a usar que un \n(para linux y mac) \r\n (para windows)			
 */
			
			bw.write(nombre + ";" + mail + ";" + password);
			bw.newLine();
/**
 * ademas cerraremso el recurso y mostraremos mensaje por pantalla!			
 */
			bw.close();
			System.out.println("Usuario introducido correctamente!");
			
		} catch (IOException e) {
			System.out.println("ERROR: Error al guardar el fichero: " + e.getMessage());
		}
		
		sc.close(); // cerraremos el scanner y finito!
		
/**
 * para poder escribir nos vendra mucho mejor el BufferedWriter, y este bw necesita de un FileWriter
 * 
 *  Y ASI VA A SER NUESTRA ESTRUCTURA (SIEMPRE) DE FICHEROS - file necesita un fichero y buffered un fw
 */
		
		
		
	}

}
