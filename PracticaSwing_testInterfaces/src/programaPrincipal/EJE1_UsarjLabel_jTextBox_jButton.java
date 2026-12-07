package programaPrincipal;

/**
 * Trabajaremos cajas de texto(TextBox), etiquetas(JLabel), botones(jButton) y el evento que usaríamos al hacer click 
 * en un buton!
 * 
 * lo 1º vamos a poner un layout, un layout es un sitio donde nosotros vamos a poner los componentes de un frame; Java Swing 
 * nos proporciona varios pero el que mas trabajaremos es el Absolute Layout - el AL lo que me permitirá es poner los componentes
 * prácticamente donde yo quiera como si fuera un Canva!
 * 
 * Vamos a components:
 * 
 * 1º un JLabel - como caracteristica principal, el JB no puede editarse ni interactuar con el usuario en tiempo de ejecuccion!
 * a diferencia del JTextField...
 * 
 * A nuestro JLabel lo llamaremos: "Introduzca su nombre"; a ese mismo ahora, nos permite cambiarle el nombre, ponerlo en negrita
 * , subrallarlo, etc.. ¡COSAS IMPORTANTES!
 *
 * el text sería el texto que veríamos en tiempo de ejecucion y variable es el nombre que tendría la etiqueta intermnamente!
 * generalmente los labels que no van a interactuar con nada del objeto no le pondremoa nombre..-
 * 
 * A continuacion, vamos a poner algo que el usuario si pueda interactuar con (JTextField) - a diferencia de Jlabel tenemos el 
 * JTextfield que me permite introducir texto de una unica línea, el JTextArea que me permite escribir multiplelínea, y por ultimo
 * el JPassword que lo que escriba sea de tipo password..
 * 
 * Aqui si le pondremos un nombre de variable interno: txtNombre! a nivel de texto no le pondremos nada pq queremos que sea el usuario
 * quien escriba, y el toolTipText(el texto que me aparece siempre en tiempo de ejecucion si me dejo el raton encima) pero lo 
 * podríamos rellenar con 'Sitio para introducir el nombre' :]
 *
 * Le pondremos un JButton y le pondremos: btnGuardar y Guardar!
 *
 *
 *PEEEEEEEEEEEEERfecto, a partir de TODO esto ¿QUÉ ES LO QUE VOY A HACER?
 *
 * - cuando clique GUARDAR, me saldrá un mensaje diciendo que 'El nombre se ha guardado con exito!'
 * y si no le pongo nada y le doy a GUARDAR que me salte un mensaje de ERROR!
 * Asi que, para poder mostrar eso aqui tenemos que poner un JB debajo de guardar, y le pondremos nombre(lblInfo) sin nada de texto!
 * 
 * Pasamos a design y le damos doble click en guardar y veremos que se nos abre un Listener; entoncesTODO  lo que pondre dentro 
 * de ese listener(en ese coodigo de ahi) - es lo que se va a ejecutar a la hora de yo pulsar ese boton! :] (baja 104 down below)
 * 
 */

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EJE1_UsarjLabel_jTextBox_jButton {

	private JFrame frame;
	private JTextField txtNombre;
	private JLabel lblNewLabel;
	private JLabel lblInfo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EJE1_UsarjLabel_jTextBox_jButton window = new EJE1_UsarjLabel_jTextBox_jButton();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public EJE1_UsarjLabel_jTextBox_jButton() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		txtNombre = new JTextField();
		txtNombre.setToolTipText("- Sitio para introducir el nombre -");
		txtNombre.setBounds(29, 65, 159, 20);
		frame.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				/**
				 * lo 1º que vamos a hacer es guardar el contenido de la caja ¿no? :
				 * 
				 */
				String texto = txtNombre.getText().toString(); // toString() para asegurarme de que ponga lo que ponga
																// sera un texto!
				/**
				 * haremos un:
				 */
				if (texto.equalsIgnoreCase(""))
					lblInfo.setText("ERROR: NO se ha introducido un nombre...");
				else
					lblInfo.setText("Se ha guardado con exito: " + texto);
					txtNombre.setText("");
				

			}
		});
		btnGuardar.setBounds(39, 96, 89, 23);
		frame.getContentPane().add(btnGuardar);

		lblNewLabel = new JLabel("Introduzca su nombre");
		lblNewLabel.setBounds(29, 40, 159, 14);
		frame.getContentPane().add(lblNewLabel);

		lblInfo = new JLabel("");
		lblInfo.setBounds(29, 130, 331, 28);
		frame.getContentPane().add(lblInfo);
	}
}
