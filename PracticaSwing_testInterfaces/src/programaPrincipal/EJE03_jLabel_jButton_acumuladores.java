package programaPrincipal;


/**
 * 
 */


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EJE03_jLabel_jButton_acumuladores {

	private JFrame frame;
	private JTextField txtVocales;
	private String texto;
	private JLabel lblA;
	private JLabel lblE;
	private JLabel lbli;
	private JLabel lblO;
	private JLabel lblU;

	int numA = 0, numE = 0, numi = 0, numO = 0, numU = 0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EJE03_jLabel_jButton_acumuladores window = new EJE03_jLabel_jButton_acumuladores();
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
	public EJE03_jLabel_jButton_acumuladores() {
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
		
		JLabel lblNewLabel = new JLabel("Vocal");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel.setBounds(26, 33, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		txtVocales = new JTextField();
		txtVocales.setBounds(0, 58, 374, 20);
		frame.getContentPane().add(txtVocales);
		txtVocales.setColumns(10);
		
		JButton btnNewButton = new JButton("A");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				texto = txtVocales.getText();
				txtVocales.setText(texto + "A");
				numA++;
				lblA.setText("" + numA);
			}
		});
		btnNewButton.setBounds(0, 87, 45, 23);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("E");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				texto = txtVocales.getText();
				txtVocales.setText(texto + "E");
				numE++;
				lblE.setText("" + numE);
			}
		});
		btnNewButton_1.setBounds(44, 89, 46, 23);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("i");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				texto = txtVocales.getText();
				txtVocales.setText(texto + "i");
				numi++;
				lbli.setText("" + numi);

			}
		
		});
		btnNewButton_2.setBounds(89, 87, 46, 23);
		frame.getContentPane().add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("O");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				texto = txtVocales.getText();
				txtVocales.setText(texto + "O");
				numO++;
				lblO.setText("" + numO);

			}
		});
		btnNewButton_3.setBounds(134, 87, 46, 23);
		frame.getContentPane().add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("U");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				texto = txtVocales.getText();
				txtVocales.setText(texto + "U");
				numU++;
				lblU.setText("" + numU);

			}
		});
		btnNewButton_4.setBounds(190, 87, 46, 23);
		frame.getContentPane().add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("New button");
		btnNewButton_5.setBounds(235, 87, 35, 23);
		frame.getContentPane().add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("New button");
		btnNewButton_6.setBounds(293, 87, 35, 23);
		frame.getContentPane().add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("New button");
		btnNewButton_7.setBounds(365, 87, 35, 23);
		frame.getContentPane().add(btnNewButton_7);
		
		JLabel lblNewLabel_1 = new JLabel("total A");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1.setBounds(10, 132, 46, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("total E");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1_1.setBounds(10, 157, 62, 14);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("total i");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1_2.setBounds(10, 182, 46, 14);
		frame.getContentPane().add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("total O");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1_3.setBounds(10, 207, 46, 14);
		frame.getContentPane().add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("total U");
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1_4.setBounds(10, 232, 46, 14);
		frame.getContentPane().add(lblNewLabel_1_4);
		
		JButton btnNewButton_8 = new JButton("sAlir");
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnNewButton_8.setBounds(311, 148, 89, 23);
		frame.getContentPane().add(btnNewButton_8);
		
		JButton btnNewButton_8_1 = new JButton("boRRar");
		btnNewButton_8_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVocales.setText("");
				numA = 0; numE = 0; numi = 0; numO = 0; numU = 0;
				lblA.setText("" + numA);
				lblE.setText("" + numE);
				lbli.setText("" + numi);
				lblO.setText("" + numO);
				lblU.setText("" + numU);
			}
		});
		btnNewButton_8_1.setBounds(311, 203, 89, 23);
		frame.getContentPane().add(btnNewButton_8_1);
		
		lblA = new JLabel("0");
		lblA.setBounds(54, 132, 46, 14);
		frame.getContentPane().add(lblA);
		
		lblE = new JLabel("0");
		lblE.setBounds(64, 157, 46, 14);
		frame.getContentPane().add(lblE);
		
		lbli = new JLabel("0");
		lbli.setBounds(54, 182, 46, 14);
		frame.getContentPane().add(lbli);
		
		lblO = new JLabel("0");
		lblO.setBounds(54, 207, 46, 14);
		frame.getContentPane().add(lblO);
		
		lblU = new JLabel("0");
		lblU.setBounds(54, 232, 46, 14);
		frame.getContentPane().add(lblU);
	}

}
