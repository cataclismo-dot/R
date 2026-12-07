package tienda.amodelo;

import java.util.Locale;

//Modelo de datos que representa un producto de la tienda.
public class Producto {

	private int codigo;
	private String nombre;
	private String categoria;
	private double precio;

	public Producto(int codigo, String nombre, String categoria, double precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.categoria = categoria;
		this.precio = precio;

	}

	public int getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCategoria() {
		return categoria;
	}

	public double getPrecio() {
		return precio;
	}

	// Formatea los datos del producto para mostrarlos en la tabla.
	@Override
	public String toString() {
		return String.format("%-8d %-32s %-18s %.2f €", codigo, nombre, categoria, precio);

	}

	// Devuelve el producto en formato de línea para guardar en el archivo.
	public String toLineaFichero() {
		return (codigo + ", " + nombre + ", " + categoria + ", " + String.format(Locale.US, "%.2f", precio));
	}

}