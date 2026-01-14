/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: compendio2
* Archivo: VentanaPrincipal.java
* Autor: Alberto Martínez Cánovas
* Fecha: 21 nov 2025 12:57:34
*/
package compendio2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;



/**
 * Descripción: [ventana principal de la clase con nemotecnicos y atajos de teclado] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:52:29
 */
public class VentanaPrincipal extends JFrame {
	
	/** The screen size. */
	private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

	/** The mi barra. */
	private JMenuBar miBarra;
	
	/** The ayuda. */
	private JMenu archivo, registro, ayuda;
	
	/** The acerca de. */
	private JMenuItem salir, altaPisos, bajaPisos, acercaDe;

	/** The boton alta pisos. */
	public JButton botonAltaPisos;
	
	/** The boton baja pisos. */
	public JButton botonBajaPisos;
	
	/** The panel. */
	private JPanel panel;

	/**
	 * Instantiates a new ventana principal.
	 */
	public VentanaPrincipal() {
		setTitle("Gestión Apartamentos Turísticos 'IndalDomus by Alberto'"); // Título de la ventana
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Para que al dar a la X la ventana se cierre
		this.getContentPane().setBackground(Color.CYAN);
		this.setLayout(new GridBagLayout());
		

//		Hacemos que la ventana se inicialice con la mitad del tamaño de la pantalla
		int ancho = screenSize.width / 2;
		int alto = screenSize.height / 2;
		this.setMinimumSize(new Dimension(ancho, alto));

//		Cargamos el icono personalizado de nuestra ventana
		try {
			Image icono = ImageIO.read(getClass().getResource("/IndalDomusTransparente.png"));
			this.setIconImage(icono);
		} catch (Exception e) {
			System.err.println("Error al cargar el icono de la ventana: " + e.getMessage());
		}

//		Llamamos al método iniciar componentes que se encarga del menú de la parte superior
		this.iniciarComponentes();

//		Creamos un panel dentro de la ventana con FlowLayout
		panel = new JPanel();
		panel.setLayout(new FlowLayout(FlowLayout.CENTER));
		panel.setBackground(Color.CYAN);

//		Creamos el primer botón con el icono correspondiente para que sea reconocible, 
//		le ponemos el mismo atajo que la opción del menú y que haga lo mismo que esta.
		botonAltaPisos = new JButton("Alta Pisos");
		botonAltaPisos.setToolTipText("Alt+N o Ctrl+N");
		botonAltaPisos.setIcon(new ImageIcon(getClass().getResource("/altaPisos.png")));
		botonAltaPisos.setBackground(Color.ORANGE.darker());
		botonAltaPisos.setForeground(Color.WHITE);
		botonAltaPisos.setMnemonic(KeyEvent.VK_N);
		botonAltaPisos.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				VentanaAlta ventanaAlta = new VentanaAlta();
			}
		});

//		Creamos el segundo botón con el icono correspondiente para que sea reconocible, 
//		le ponemos el mismo atajo que la opción del menú y que haga lo mismo que esta.
		botonBajaPisos = new JButton("Baja Pisos");
		botonBajaPisos.setToolTipText("Alt+M o Ctrl+M");
		botonBajaPisos.setIcon(new ImageIcon(getClass().getResource("/bajaPisos.png")));
		botonBajaPisos.setBackground(Color.ORANGE.darker());
		botonBajaPisos.setForeground(Color.WHITE);
		botonBajaPisos.setMnemonic(KeyEvent.VK_M);
		botonBajaPisos.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JOptionPane.showMessageDialog(null, "La opción no está desarrollada", "Baja Pisos",
						JOptionPane.INFORMATION_MESSAGE);
			}
		});

//		Añadimos al panel los dos botones y este a la ventana
		panel.add(botonAltaPisos);
		panel.add(botonBajaPisos);
		this.add(panel);

//		Definimos cuál va a ser el botón por defecto
		this.getRootPane().setDefaultButton(botonAltaPisos);

		this.setResizable(true); // se puede redimensionar la ventana
		this.pack();
		setLocationRelativeTo(null); // centra la ventana
		this.setVisible(true); // pone visible la ventana
	}

	/**
	 * Iniciar componentes.
	 */
	private void iniciarComponentes() {
		// TODO Auto-generated method stub

//		Creamos la barra
		miBarra = new JMenuBar();
		miBarra.setBackground(Color.ORANGE.darker());

//		Creamos los menús
		archivo = new JMenu("Archivo");
		archivo.setMnemonic(KeyEvent.VK_A);
		archivo.setForeground(Color.WHITE);
		registro = new JMenu("Registro");
		registro.setMnemonic(KeyEvent.VK_R);
		registro.setForeground(Color.WHITE);
		ayuda = new JMenu("Ayuda");
		ayuda.setMnemonic(KeyEvent.VK_H);
		ayuda.setForeground(Color.WHITE);

//		Creamos los item de menú
		salir = new JMenuItem("Salir");
		salir.setMnemonic(KeyEvent.VK_F4);
		salir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
		salir.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.exit(0);
			}
		});

		altaPisos = new JMenuItem("Alta Pisos");
		altaPisos.setMnemonic(KeyEvent.VK_N);
		altaPisos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
		altaPisos.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				VentanaAlta ventanaAlta = new VentanaAlta();
			}
		});

		bajaPisos = new JMenuItem("Baja Pisos");
		bajaPisos.setMnemonic(KeyEvent.VK_M);
		bajaPisos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, InputEvent.CTRL_DOWN_MASK));
		bajaPisos.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JOptionPane.showMessageDialog(null, "La opción no está desarrollada", "Baja Pisos",
						JOptionPane.INFORMATION_MESSAGE);
			}
		});

		acercaDe = new JMenuItem("Acerca de...");
		acercaDe.setMnemonic(KeyEvent.VK_C);
		acercaDe.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK));
		acercaDe.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JOptionPane.showMessageDialog(null,
						"Nombre de la empresa: IndalDomus by Alberto \nAutor: Alberto Martínez Cánovas \nVersión: 1.0",
						"Acerca de...", JOptionPane.INFORMATION_MESSAGE);
			}
		});

//		Añadimos los item al menú
		archivo.add(salir);

		registro.add(altaPisos);
		registro.add(bajaPisos);

		ayuda.add(acercaDe);

//		Añadimos los menús a la barra
		miBarra.add(archivo);
		miBarra.add(registro);
		miBarra.add(ayuda);

//		Añadimos la barra al frame
		this.setJMenuBar(miBarra);
	}

}
