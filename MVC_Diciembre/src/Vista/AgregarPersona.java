package Vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;
import javax.swing.SpinnerNumberModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingConstants;
import javax.swing.JCheckBox;
import javax.swing.JButton;

public class AgregarPersona extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtNombre;
	private JTextField txtAño;
	
	private JSpinner S_Dia;
	
	private JLabel lblDia;
	private JLabel lblMes;
	private JLabel lblAño;
	private JLabel lblNacimiento;
	private JLabel lblNombre;
	
	private JComboBox cbmMes;
	private JComboBox cbmEstudios;
	
	/**
	 * Create the panel.
	 */
	
	
	public AgregarPersona() {
		setLayout(null);
		setBounds(100, 100, 800, 500);
		crearSpinner();
		crearComoBox();
		crearLabels();
		crearBotones();
		crearCheckBox();
		crearTxt();

		

	
	}
	
	public void crearSpinner() {
		
		JSpinner S_Dia = new JSpinner();
		S_Dia.setModel(new SpinnerNumberModel(1, 1, 31, 0));
		S_Dia.setBounds(160, 150, 46, 20);
		add(S_Dia);
		
	}
	
	public void crearCheckBox() {
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("¿Tiene Hijos/as?");
		chckbxNewCheckBox.setBounds(43, 341, 110, 23);
		add(chckbxNewCheckBox);
		
	}
	
	public void crearComoBox() {
		
		JComboBox cmbMes = new JComboBox();
		cmbMes.setModel(new DefaultComboBoxModel(new String[] {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"}));
		cmbMes.setBounds(235, 149, 60, 22);
		add(cmbMes);
		
		JComboBox cmbEstudios = new JComboBox();
		cmbEstudios.setBounds(113, 233, 93, 22);
		add(cmbEstudios);
		
	}
	
	public void crearTxt() {

		txtAño = new JTextField();
		txtAño.setBounds(326, 150, 86, 20);
		add(txtAño);
		txtAño.setColumns(10);

		txtNombre = new JTextField();
		txtNombre.setBounds(113, 79, 86, 20);
		add(txtNombre);
		txtNombre.setColumns(10);
	
	}
	
	public void crearLabels() {
		JLabel lblDia = new JLabel("Dia");
		lblDia.setHorizontalAlignment(SwingConstants.CENTER);
		lblDia.setBounds(160, 125, 46, 14);
		add(lblDia);
		
		JLabel lblMes = new JLabel("Mes");
		lblMes.setHorizontalAlignment(SwingConstants.CENTER);
		lblMes.setBounds(235, 125, 46, 14);
		add(lblMes);
		
		JLabel lblAño = new JLabel("Año");
		lblAño.setHorizontalAlignment(SwingConstants.CENTER);
		lblAño.setBounds(346, 125, 46, 14);
		add(lblAño);
		
		JLabel lblNacimiento = new JLabel("Fecha Nacimiento:");
		lblNacimiento.setBounds(43, 152, 93, 17);
		add(lblNacimiento);
		
		JLabel lblEstudios = new JLabel("Estudios");
		lblEstudios.setBounds(43, 237, 46, 14);
		add(lblEstudios);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(43, 82, 46, 14);
		add(lblNombre);
	}
	
	public void crearBotones() {
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(25, 466, 89, 23);
		add(btnGuardar);
		
		JButton btnSalir = new JButton("Volver / Salir");
		btnSalir.setBounds(667, 466, 99, 23);
		add(btnSalir);

	}
}
