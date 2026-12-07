package tienda.amodelo;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

//Gestiona la lista de productos y las operaciones con el archivo.
public class ProductoManager {

	public static final int NUM_CAMPOS = 4;
	public static final String SEPARADOR = ",";
	private ArrayList<Producto> productos;
	private String rutaArchivo;

	public ProductoManager(String rutaArchivo) {
		this.rutaArchivo = rutaArchivo;
		this.productos = new ArrayList<>();

	}

	// Muestra los productos cargados o un aviso si la lista está vacía.
	public void mostrarProductos() {
		if (productos.isEmpty()) {
			System.out.println("NO hay productos cargados en memoría!");
			return;
		}
		System.out.printf("%-8s %-32s %-18s %10s%n", "CÓDIGO", "NOMBRE", "CATEGORÍA", "PRECIO");

		for (Producto p : productos) {
			System.out.println(p);
		}
		System.out.println("Total: " + productos.size() + " productos");
	}

	// Lee el archivo y carga los productos válidos en la lista.
	public void leerProductosDesdeArchivo() throws FileNotFoundException, IOException {
		productos.clear();

		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			int numLinea = 0;
			while ((linea = br.readLine()) != null) {
				numLinea++;

				if (linea.trim().isEmpty()) {
					continue;
				}

				String[] partes = linea.split(SEPARADOR);
				if (partes.length != NUM_CAMPOS) {
					System.out.println("Línea " + numLinea + " ignorada: número de campos incorrecto.");
					continue;
				}

				try {
					double precio = Double.parseDouble(partes[3].trim());
					String categoria = partes[2].trim();
					String nombre = partes[1].trim();
					int codigo = Integer.parseInt(partes[0].trim());

					if (codigo <= 0 || precio < 0) {
						System.out.println("Línea " + numLinea + " ignorada: código o precio fuera de rango.");
						continue;
					}

					productos.add(new Producto(codigo, nombre, categoria, precio));
				} catch (NumberFormatException e) {
					System.out.println("Línea " + numLinea + " ignorada: error de formato numérico.");
				}
			}
		}
	}


	// Añade el producto a la lista y lo guarda al final del archivo.
	public void agregarProducto(Producto p) {
		productos.add(p);
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
			bw.write(p.toLineaFichero().trim());
			bw.newLine();
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	// Calcula el precio medio de los productos de la categoría indicada.
	public void calcularPrecioMedioPorCategoria(String categoria) {
		double suma = 0;
		int contador = 0;

		for (Producto p : productos) {
			if (p.getCategoria() != null && p.getCategoria().equalsIgnoreCase(categoria.trim())) {
				suma += p.getPrecio();
				contador++;
			}
		}

		if (contador == 0) {
			System.out.println("No hay productos en esta categoría");
		} else {
			System.out.println("Precio medio: " + (suma / contador));
		}

	}

}
