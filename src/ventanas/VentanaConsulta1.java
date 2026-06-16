package ventanas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import conexion.Conexion;
import vo.PersonaVo;
import dao.PersonaDao;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Toolkit;

public class VentanaConsulta1 extends JFrame implements ActionListener {
	
// PARA JBUTTON Y JTEXTFIELD
	
	private static final long serialVersionUID = -8680456340003162472L;
	private JLabel labelTitulo;
	JTable miTabla1;
	JScrollPane mibarra1;
	private JButton btnActualizar;
	private JTextField txtCodigo;
	private JTextField txtNombre;
	private JTextField txtProfesion;
	private JTextField txtEdad;
	private JTextField txtTelefono;

//VENTANA CONSULTA
	public VentanaConsulta1() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\icono_BD.png"));
		getContentPane().setBackground(Color.CYAN);
		setSize(822, 427);
		setTitle("BD CRUD ALEX ");
		setLocationRelativeTo(null);
		setResizable(false);
		
		inicializaComponentes();
		construirTabla();
	}
// CONSTRUCCION DE MI TABLA ALEX 
	private void construirTabla() {
		String titulos[]={ "Código", "Nombre", "Profesión", "Edad","Telefono" };
		String informacion[][]=obtenerMatriz();
		
		
		miTabla1=new JTable(informacion,titulos);
		miTabla1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Conexion con = new Conexion();
				try {
					int fila = miTabla1.getSelectedRow();
					int id = Integer.parseInt(miTabla1.getValueAt(fila, 0).toString());
					ResultSet rs;
					Connection conexion = con.getConnection();
					PreparedStatement ps = ((Connection) conexion).prepareStatement("SELECT nombre,edad,profesion,telefono FROM persona WHERE id=?");
					ps.setInt(1, id);
					rs= ps.executeQuery();
					
					while (rs.next()) {
						txtCodigo.setText(String.valueOf(id));
						txtNombre.setText(rs.getString("nombre"));
						txtEdad.setText(rs.getString("edad"));
						txtProfesion.setText(rs.getString("profesion"));
						txtTelefono.setText(rs.getString("telefono"));
					}
				} catch(SQLException e2) {
					JOptionPane.showMessageDialog(null, e.toString());
				}
			}
		});
		miTabla1.setFont(new Font("Montserrat", Font.PLAIN, 12));
		mibarra1.setViewportView(miTabla1);
		
	}

	private String[][] obtenerMatriz() {
		
		PersonaDao miPersonaDao=new PersonaDao();
		ArrayList<PersonaVo>miLista=miPersonaDao.buscarUsuariosConMatriz();
		
		String matrizInfo[][]=new String[miLista.size()][5];
		
		for (int i = 0; i < miLista.size(); i++) {
			matrizInfo[i][0]=miLista.get(i).getIdPersona()+"";
			matrizInfo[i][1]=miLista.get(i).getNombrePersona()+"";
			matrizInfo[i][2]=miLista.get(i).getProfesionPersona()+"";
			matrizInfo[i][3]=miLista.get(i).getEdadPersona()+"";
			matrizInfo[i][4]=miLista.get(i).getTelefonoPersona()+"";
		}
			
		return matrizInfo;
	}

	private void inicializaComponentes() {
		getContentPane().setLayout(null);

		labelTitulo = new JLabel();
		labelTitulo.setText("TABLA DE DATOS");
		labelTitulo.setBounds(487, 72, 206, 30);
		labelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		labelTitulo.setFont(new Font("Montserrat Black", Font.BOLD, 20));
		getContentPane().add(labelTitulo);
		
		mibarra1=new JScrollPane();
		mibarra1.setFont(new Font("Montserrat Light", Font.PLAIN, 12));
		mibarra1.setBounds(374, 113,418,221);
		getContentPane().add(mibarra1);
		
		btnActualizar = new JButton("");
		btnActualizar.setRolloverIcon(new ImageIcon("E:\\Eclipse IDE\\Workspace\\JamJTable\\imagen\\refresh30.png"));
		btnActualizar.setBackground(new Color(176, 196, 222));
		btnActualizar.setDoubleBuffered(true);
		btnActualizar.setSelected(true);
		btnActualizar.setFocusTraversalKeysEnabled(false);
		btnActualizar.setFocusPainted(false);
		btnActualizar.setFocusable(false);
		btnActualizar.setIcon(new ImageIcon("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\actualizar.png"));
		btnActualizar.setFont(new Font("Franklin Gothic Heavy", Font.BOLD, 14));
		btnActualizar.setBounds(161, 338, 71, 49);
		getContentPane().add(btnActualizar);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(10, 59, 360, 214);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("C\u00F3digo");
		lblNewLabel.setFont(new Font("Montserrat", Font.PLAIN, 12));
		lblNewLabel.setBounds(10, 12, 59, 22);
		panel.add(lblNewLabel);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Montserrat", Font.PLAIN, 12));
		lblNombre.setBounds(10, 55, 59, 22);
		panel.add(lblNombre);
		
		JLabel lblProfesion = new JLabel("Profesi\u00F3n");
		lblProfesion.setFont(new Font("Montserrat", Font.PLAIN, 12));
		lblProfesion.setBounds(10, 99, 59, 22);
		panel.add(lblProfesion);
		
		JLabel lblEdad = new JLabel("Edad");
		lblEdad.setFont(new Font("Montserrat", Font.PLAIN, 12));
		lblEdad.setBounds(10, 141, 59, 22);
		panel.add(lblEdad);
		
		JLabel lblTelfono = new JLabel("Tel\u00E9fono");
		lblTelfono.setFont(new Font("Montserrat", Font.PLAIN, 12));
		lblTelfono.setBounds(10, 184, 59, 22);
		panel.add(lblTelfono);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(79, 13, 257, 22);
		panel.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		txtNombre.setBounds(79, 58, 257, 22);
		panel.add(txtNombre);
		
		txtProfesion = new JTextField();
		txtProfesion.setColumns(10);
		txtProfesion.setBounds(79, 102, 257, 22);
		panel.add(txtProfesion);
		
		txtEdad = new JTextField();
		txtEdad.setColumns(10);
		txtEdad.setBounds(79, 144, 257, 22);
		panel.add(txtEdad);
		
		txtTelefono = new JTextField();
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(79, 186, 257, 22);
		panel.add(txtTelefono);
		
		JLabel lblDatos = new JLabel();
		lblDatos.setText("FORMULARIO");
		lblDatos.setHorizontalAlignment(SwingConstants.CENTER);
		lblDatos.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 21));
		lblDatos.setBounds(82, 18, 254, 30);
		getContentPane().add(lblDatos);
		
		JButton btnInsertar = new JButton("");
		btnInsertar.setIcon(new ImageIcon("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\insertar.png"));
		btnInsertar.setBackground(new Color(255, 175, 175));
		btnInsertar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Conexion con = new Conexion();
				int id = Integer.parseInt(txtCodigo.getText());
				String nombre = txtNombre.getText();
				String profesion = txtProfesion.getText();
				int edad = Integer.parseInt(txtEdad.getText());
				int telefono = Integer.parseInt(txtTelefono.getText());
				
				try {
					Connection conexion = con.getConnection();
					PreparedStatement ps = ((Connection) conexion).prepareStatement("INSERT INTO persona (id,nombre,edad,profesion,telefono) VALUES (?,?,?,?,?)");
					ps.setInt(1, id);
					ps.setString(2, nombre);
					ps.setInt(3, edad);
					ps.setString(4, profesion);
					ps.setInt(5, telefono);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(null, "Registro guardado");
				} catch(SQLException e3) {
					JOptionPane.showMessageDialog(null, e3.toString());
				}
			}
		});
		btnInsertar.setFont(new Font("Montserrat SemiBold", Font.PLAIN, 14));
		btnInsertar.setBounds(55, 278, 51, 49);
		getContentPane().add(btnInsertar);
		
		JButton btnBorrar = new JButton("");
		btnBorrar.setIcon(new ImageIcon("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\borrar.png"));
		btnBorrar.setBackground(new Color(255, 127, 80));
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Conexion con = new Conexion();
				int id = Integer.parseInt(txtCodigo.getText());
				
				try {
					Connection conexion = con.getConnection();
					PreparedStatement ps = ((Connection) conexion).prepareStatement("DELETE FROM persona WHERE id=?");
					ps.setInt(1, id);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(null, "Registro Eliminado");
				} catch(SQLException e1) {
					JOptionPane.showMessageDialog(null, e1.toString());
					
				}
				
			}
		});
		
		
		// BOTON BORRAR
		
		btnBorrar.setFont(new Font("Montserrat SemiBold", Font.PLAIN, 14));
		btnBorrar.setBounds(170, 297, 51, 37);
		getContentPane().add(btnBorrar);
		
		JButton btnLimpiar = new JButton("");
		btnLimpiar.setIcon(new ImageIcon("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\limipiar1.png"));
		btnLimpiar.setBackground(new Color(127, 255, 0));
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiar();
			}
		});
		btnLimpiar.setFont(new Font("Montserrat SemiBold", Font.PLAIN, 14));
		btnLimpiar.setBounds(272, 278, 57, 49);
		getContentPane().add(btnLimpiar);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\tabla.png"));
		lblNewLabel_2.setBounds(453, 76, 24, 26);
		getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\alex\\Documents\\UNAM\\Alex IV EPISI_ UNAM\\Programacion Orientada a Objetos II\\JAVA POOII\\EjemploJTable\\imagen\\icons8-formulario-64.png"));
		lblNewLabel_1.setBounds(20, 0, 64, 60);
		getContentPane().add(lblNewLabel_1);
		btnActualizar.addActionListener(this);
		
		
	}
	
	// BTN ACTUALIZAR 
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==btnActualizar) {
			construirTabla();
		}
	}
	
	// LIMPIAR 
	
	public void limpiar() {
		txtCodigo.setText("");
		txtNombre.setText("");
		txtProfesion.setText("");
		txtEdad.setText("");
		txtTelefono.setText("");
		
	}
}
