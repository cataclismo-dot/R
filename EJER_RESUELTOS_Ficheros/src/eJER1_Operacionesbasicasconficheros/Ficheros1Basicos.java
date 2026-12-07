package eJER1_Operacionesbasicasconficheros;

import java.io.File;
import java.io.IOException;

/**
 * EJERCICIO 1 - Gestión básica de ficheros 
 * Crea en Java un programa que:
 * Cree un fichero llamado datos.txt.
 * Compruebe si el fichero existe.
 * Indique si es un fichero o un directorio.
 * Debe mostrar:
 *    Ruta absoluta
 *    Permisos de lectura y escritura
 *    Escriba una línea de texto dentro dl fichero.
 *    
 *Debes tener en cuenta excepciones.
 */





public class Ficheros1Basicos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
/** 
 * Lo primero que vamos a hacer es crear una variable de tipo fichero! e importar a java.io.File
 */
		
		File fichero = new File("datos.txt");
		
/**
 * despues de eso le diremos: 
 * oye, si el fichero NO existe, crealo y si lo creas saca mensaje por pantalla de que lo hiciste con exito:)
 */
		
		try {
			if(fichero.createNewFile()) {
				System.out.println("El fichero se creó con exito!");
			}else {
				System.out.println("El fichero ya existe!");
			}
			
/**
 * vamos a ver si el fichero existe con un metodo (fichero.exists) y haremos que nos devuleva una funcion:
 * esto nos ira bien en otro tipo de ejercicios tambien por que si nosotros queremos leer x ejemplo un fichero
 * primero tenemos que ver si existe, pq si no, logicamente al querer leerlo nos saltaria un ERROR...			
 */

			System.out.println("¿Existe?" + fichero.exists());
			
/**
 * mas cosa a poder hacer: 
 */
			
			System.out.println("¿Es un fichero?" + fichero.isFile());
			System.out.println("¿Es un directorio?" + fichero.isDirectory());

/**
 * mas cosas, podemos demostrar donde esta ubicado:
 */
			
			System.out.println("Ruta absoluta: " + fichero.getAbsolutePath());
			System.out.println("Permiso de lectura: " + fichero.canRead());
			System.out.println("Permiso de escritura: " + fichero.canWrite());
			
			
		} catch (IOException e) {
			
			System.out.println("Error al trabajar con el fichero" + e.getMessage());
		}

	}

}
