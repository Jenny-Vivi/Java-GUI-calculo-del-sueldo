package ups.vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Sueldo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textHora;
	private JTextField textValorHora;
	private JTextField txtSueldoBasico;
	private JTextField textBonificacion;
	private JTextField textSueldoBruto;
	private JTextField textDescuento;
	private JTextField textSueldoNeto;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Sueldo frame = new Sueldo();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Sueldo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 464, 483);
		contentPane = new JPanel();
		contentPane.setBackground(Color.PINK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("CALCULO DEL SUELDO DE UN EMPLEADO");
		lblTitulo.setForeground(Color.RED);
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(23, 11, 384, 27);
		contentPane.add(lblTitulo);
		
		JLabel lblHoras = new JLabel("Ingrese el numero de horas trabajadas");
		lblHoras.setBackground(Color.DARK_GRAY);
		lblHoras.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblHoras.setBounds(10, 66, 224, 16);
		contentPane.add(lblHoras);
		
		JLabel lblvalorhora = new JLabel("Ingrese el valor de la hora de trabajo");
		lblvalorhora.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblvalorhora.setBounds(10, 107, 214, 16);
		contentPane.add(lblvalorhora);
		
		textHora = new JTextField();
		textHora.setBounds(237, 65, 86, 20);
		contentPane.add(textHora);
		textHora.setColumns(10);
		
		textValorHora = new JTextField();
		textValorHora.setBounds(234, 106, 86, 20);
		contentPane.add(textValorHora);
		textValorHora.setColumns(10);
		JTextArea txtSalida = new JTextArea();
		txtSalida.setEditable(false);
		txtSalida.setBounds(10, 156, 410, 116);
		contentPane.add(txtSalida);
	
		
		JButton btnCalcular = new JButton("Cacular");
		btnCalcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double horas=Double.parseDouble(textHora.getText());
				double valorHoras=Double.parseDouble(textValorHora.getText());
				
				double sueldoBasico=horas*valorHoras;
				double bonificacion=sueldoBasico*30/100;
				double sueldobruto=sueldoBasico+bonificacion;
				double descuento=sueldobruto*9.45/100;
				double sueldoNeto=sueldobruto-descuento;
					txtSalida.append("el sueldo basico es: "+sueldoBasico +"\n");
					txtSalida.append("La bonificacion es:  "+bonificacion +"\n");
					txtSalida.append("El sueldo bruto es: "+sueldobruto +"\n");
					txtSalida.append("El descuento es: "+descuento +"\n");
					txtSalida.append("el sueldo neto es: "+sueldoNeto +"\n");
					


					
					txtSueldoBasico.setText(String.valueOf(sueldoBasico));
					textBonificacion.setText(String.valueOf(bonificacion));
					textSueldoBruto.setText(String.valueOf(sueldobruto));
					textDescuento.setText(String.valueOf(descuento));
					textSueldoNeto.setText(String.valueOf(sueldoNeto));
					textSueldoNeto.setText(String.valueOf(sueldoNeto));
					

				
				
			}
		});
		btnCalcular.setBounds(333, 64, 89, 23);
		contentPane.add(btnCalcular);
		
		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textHora.setText("");
				textValorHora.setText("");
				txtSalida.setText("");
				txtSueldoBasico.setText("");
				textBonificacion.setText("");
				textDescuento.setText("");
				textSueldoBruto.setText("");
				
				textSueldoNeto.setText("");
				textHora.grabFocus();
				
				
				
			}
		});
		btnBorrar.setBounds(330, 105, 89, 23);
		contentPane.add(btnBorrar);
		
		JLabel lblNewLabel = new JLabel("Sueldo Basico :");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel.setBounds(10, 301, 88, 16);
		contentPane.add(lblNewLabel);
		
		txtSueldoBasico = new JTextField();
		txtSueldoBasico.setEditable(false);
		txtSueldoBasico.setBounds(101, 300, 123, 20);
		contentPane.add(txtSueldoBasico);
		txtSueldoBasico.setColumns(10);
		
		JLabel lblBonificacion = new JLabel("Bonificación :");
		lblBonificacion.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblBonificacion.setBounds(10, 326, 76, 16);
		contentPane.add(lblBonificacion);
		
		textBonificacion = new JTextField();
		textBonificacion.setEditable(false);
		textBonificacion.setBounds(101, 325, 123, 20);
		contentPane.add(textBonificacion);
		textBonificacion.setColumns(10);
		
		JLabel lblSueldoBruto = new JLabel("Sueldo Bruto :");
		lblSueldoBruto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblSueldoBruto.setBounds(9, 353, 82, 16);
		contentPane.add(lblSueldoBruto);
		
		textSueldoBruto = new JTextField();
		textSueldoBruto.setEditable(false);
		textSueldoBruto.setBounds(101, 352, 123, 20);
		contentPane.add(textSueldoBruto);
		textSueldoBruto.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Descuento :");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(10, 380, 68, 16);
		contentPane.add(lblNewLabel_1);
		
		textDescuento = new JTextField();
		textDescuento.setEditable(false);
		textDescuento.setBounds(103, 379, 121, 20);
		contentPane.add(textDescuento);
		textDescuento.setColumns(10);
		
		JLabel lblSueldoNeto = new JLabel("Sueldo Neto :");
		lblSueldoNeto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblSueldoNeto.setBounds(10, 407, 78, 16);
		contentPane.add(lblSueldoNeto);
		
		textSueldoNeto = new JTextField();
		textSueldoNeto.setEditable(false);
		textSueldoNeto.setBounds(103, 406, 121, 20);
		contentPane.add(textSueldoNeto);
		textSueldoNeto.setColumns(10);
		
		
}
}

	
