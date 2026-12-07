package tienda.consola;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import tienda.amodelo.Producto;
import tienda.amodelo.ProductoManager;

public class ProgramaPrincipal {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		// TODO Auto-generated method stub

		ProductoManager gestor = new ProductoManager("listadoProductos.txt");

		int opcion = 0;

		Scanner sc = new Scanner(System.in);

		// Bucle principal del menú de gestión de productos.
		do {
			// imprimir menú y leer opcion con Scanner
			System.out.println("===== GESTION DE PRODUCTOS ==•==");
			System.out.println("1. Leer productos desde el archivo");
			System.out.println("2. Mostrar productos cargados");
			System.out.println("3. Agregar un nuevo producto al archivo");
			System.out.println("4. Calcular precio medio por categoría");
			System.out.println("0. Salir");
			opcion = pedirEnteroEntreRangos(sc, "Elige una opcion: ", 0, 4);
			switch (opcion) {

			// Ejecuta la opción correspondiente elegida por el usuario.
			case 1:
				gestor.leerProductosDesdeArchivo();
				break;
			// Ejecuta la opción correspondiente elegida por el usuario.
			case 2:
				gestor.mostrarProductos();
				break;
			// Ejecuta la opción correspondiente elegida por el usuario.
			case 3:
				int codigo;
				String nombre;
				String categoria;
				double precio;
				codigo = pedirEnteroEntreRangos(sc, "Introduce el código: ", 1, Integer.MAX_VALUE);
				nombre = pedirTexto(sc, "Introduce el nombre: ");
				categoria = pedirTexto(sc, "Introduce la categoría: ");
				precio = pedirDecimalMinimo(sc, "Introduce el precio: ", 0.0);
				Producto nuevo = new Producto(codigo, nombre, categoria, precio);
				gestor.agregarProducto(nuevo);
				break;
			// Ejecuta la opción correspondiente elegida por el usuario.
			case 4:
				String cat = pedirTexto(sc, "Introduce la categoría: ");
				gestor.calcularPrecioMedioPorCategoria(cat);
				break;
			// Ejecuta la opción correspondiente elegida por el usuario.
			case 0:
				System.out.println("Saliendo del programa...");
				break;
			default:
				System.out.println("Opción no válida.");
			}
		} while (opcion != 0);

		sc.close();

	}

	private static int pedirEnteroEntreRangos(Scanner sc, String pregunta, int min, int max) {
		int numero = 0;
		boolean valido = false;

		while (!valido) {
			System.out.print(pregunta);
			String texto = sc.nextLine().trim();

			try {
				numero = Integer.parseInt(texto);
				if (numero < min || numero > max) {
					System.out.println(
							"El valor introducido está fuera del rango permitido (" + min + " a " + max + ")!");
				} else {
					valido = true;
				}
			} catch (NumberFormatException e) {
				System.out.println("Debe introducir un número entero válido!");
			}
		}
		return numero;
	}

	private static double pedirDecimalMinimo(Scanner sc, String pregunta, double min) {
		double numero = 0;
		boolean valido = false;

		while (!valido) {
			System.out.println(pregunta);
			String texto = sc.nextLine().trim();

			texto = texto.replace(',', '.');
			try {
				numero = Double.parseDouble(texto);

				if (numero < min)
					System.out.println("El numero tiene que ser al menos: " + min);
				else
					valido = true;
			} catch (NumberFormatException e) {
				System.out.println("Debe introducir un número decimal válido : ");

			}

		}
		return numero;
	}

	private static String pedirTexto(Scanner sc, String pregunta) {
		String texto = "";
		boolean valido = false;

		while (!valido) {
			System.out.println(pregunta);
			texto = sc.nextLine().trim();

			if (texto.isEmpty())
				System.out.println("Este campo no puede estar vacio!");
			else if (texto.contains(","))
				System.out.println("Lo sentimos pero no se permiten comas");
			else
				valido = true;
		}

		return texto;
	}

}
