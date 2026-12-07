package programaPrincipal;

/**
 * Lo siguiente que vamos a hacer es un programita que nos sume 2 números, 
 * pondremos los números en un JTextField lr daremos al boton CALCULAR y nos devolverá el resultado! :]
 * 
 * Absolute Layout + JLabel (CALCULADORA en negrita)
 *  - debajo le pondemos un JTextField (txtNum1) JLabel(+) JTextField(txtNum2) JLabel(=) jlabel(lblResultado);
 *   - debajo de eso un JButton(txtCalcular/Calcular);
 *  
 */

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EJE02_jLabel_jText_conversiones {

	private JFrame frame;
	private JTextField txtNum1;
	private JLabel label;
	private JTextField txtNum2;
	private JLabel lblNewLabel;
	private JLabel lblResultado;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EJE02_jLabel_jText_conversiones window = new EJE02_jLabel_jText_conversiones();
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
	public EJE02_jLabel_jText_conversiones() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 787, 296);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNombre = new JLabel("- CALCULADORA +");
		lblNombre.setFont(new Font("Arial Nova", Font.BOLD | Font.ITALIC, 20));
		lblNombre.setForeground(new Color(0, 0, 0));
		lblNombre.setBounds(123, 11, 185, 25);
		frame.getContentPane().add(lblNombre);

		txtNum1 = new JTextField();
		txtNum1.setBounds(22, 54, 62, 25);
		frame.getContentPane().add(txtNum1);
		txtNum1.setColumns(10);

		label = new JLabel("+");
		label.setFont(new Font("Tahoma", Font.ITALIC, 15));
		label.setBounds(94, 54, 17, 25);
		frame.getContentPane().add(label);

		txtNum2 = new JTextField();
		txtNum2.setBounds(113, 56, 62, 25);
		frame.getContentPane().add(txtNum2);
		txtNum2.setColumns(10);

		lblNewLabel = new JLabel("=");
		lblNewLabel.setFont(new Font("Tahoma", Font.ITALIC, 15));
		lblNewLabel.setBounds(185, 59, 17, 14);
		frame.getContentPane().add(lblNewLabel);

		lblResultado = new JLabel("");
		lblResultado.setBounds(201, 59, 560, 14);
		frame.getContentPane().add(lblResultado);

		btnNewButton = new JButton("[- calcular +]");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					String num1Texto = txtNum1.getText().toString();
					String num2Texto = txtNum2.getText().toString();

					float num1 = Float.parseFloat(num1Texto);
					float num2 = Float.parseFloat(num2Texto);
					float resultado = num1 + num2;

					lblResultado.setText("" + resultado);
				} catch (NumberFormatException er) {
					lblResultado.setText("ERROR:");
				}

			}
		});
		btnNewButton.setBounds(22, 100, 384, 150);
		frame.getContentPane().add(btnNewButton);
	}

}
