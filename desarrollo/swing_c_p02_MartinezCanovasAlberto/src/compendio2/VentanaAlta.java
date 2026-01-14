/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: compendio2
* Archivo: VentanaAlta.java
* Autor: Alberto Martínez Cánovas
* Fecha: 21 nov 2025 13:47:05
*/
package compendio2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.imageio.ImageIO;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import paneles.PanelBotonesAccion;
import paneles.PanelCabecera;
import paneles.PanelDatosArrendador;
import paneles.PanelDatosInmueble;
import paneles.PanelResumen;



/**
 * Descripción: [Ventana para dar de alta un nuevo piso] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:52:29
 */
public class VentanaAlta extends JDialog {
	
	/** The screen size. */
	private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	
	/** The panel cabecera. */
	private PanelCabecera panelCabecera;
	
	/** The panel datos arrendador. */
	private PanelDatosArrendador panelDatosArrendador;
	
	/** The panel datos inmueble. */
	private PanelDatosInmueble panelDatosInmueble;
	
	/** The panel resumen. */
	private PanelResumen panelResumen;
	
	/** The panel botones accion. */
	private PanelBotonesAccion panelBotonesAccion;
	
	/** The panel contenedor. */
	private JPanel panelContenedor;

	/**
	 * Instantiates a new ventana alta.
	 */
	public VentanaAlta() {
		this.setTitle("Alta Pisos");
		this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		this.setMinimumSize(new Dimension(screenSize.width-700, screenSize.height/2));

		panelContenedor = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 1.0;

		try {
			Image icono = ImageIO.read(getClass().getResource("/IndalDomusTransparente.png"));
			this.setIconImage(icono);
		} catch (Exception e) {}

		panelCabecera = new PanelCabecera();
		gbc.gridy = 0;
		gbc.weighty = 0.0;
		panelContenedor.add(panelCabecera, gbc);

		panelDatosArrendador = new PanelDatosArrendador();
		gbc.gridy = 1;
		gbc.weighty = 0.0;
		panelContenedor.add(panelDatosArrendador, gbc);

		panelDatosInmueble = new PanelDatosInmueble();
		gbc.gridy = 2;
		gbc.weighty = 0.0;
		panelContenedor.add(panelDatosInmueble, gbc);

		panelBotonesAccion = new PanelBotonesAccion();
		gbc.gridy = 3;
		gbc.weighty = 0.0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		panelContenedor.add(panelBotonesAccion, gbc);

		panelResumen = new PanelResumen();
		gbc.gridy = 4;
		gbc.weighty = 1.0;
		gbc.fill = GridBagConstraints.BOTH;
		panelContenedor.add(panelResumen, gbc);

		panelBotonesAccion.btnImprimir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				boolean arrendadorValido = panelDatosArrendador.validarDatos();
				boolean inmuebleValido = panelDatosInmueble.validarDatosInmueble();

				if (arrendadorValido && inmuebleValido) {
					panelResumen.setResumenArrendador(panelDatosArrendador.getResumenDatos());
					panelResumen.setResumenInmueble(panelDatosInmueble.getResumenCompleto());
				} else {
					JOptionPane.showMessageDialog(VentanaAlta.this,
							"Existen errores en el formulario.\nPor favor, revise los campos marcados en rojo.",
							"Error de Validación", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		panelBotonesAccion.btnNuevo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panelDatosArrendador.limpiarFormulario();
				panelDatosInmueble.limpiarTodo();
				panelResumen.limpiarResumen();
				panelDatosArrendador.resetearEstilos();
				panelDatosInmueble.resetearEstilos();
			}
		});
		

		panelBotonesAccion.btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				boolean arrendadorValido = panelDatosArrendador.validarDatos();
				boolean inmuebleValido = panelDatosInmueble.validarDatosInmueble();

				if (arrendadorValido && inmuebleValido) {
					JOptionPane.showMessageDialog(VentanaAlta.this, "Registro Guardado", "Éxito",
							JOptionPane.INFORMATION_MESSAGE);
					panelDatosInmueble.resetearFechasGuardar();
					panelDatosArrendador.solicitarFoco();
					panelDatosArrendador.resetearEstilos();
					panelDatosInmueble.resetearEstilos();
				} else {
					JOptionPane.showMessageDialog(VentanaAlta.this,
							"No se puede guardar.\nRevise los campos marcados en rojo.", "Error al Guardar",
							JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		panelBotonesAccion.btnGuardar.setBackground(Color.ORANGE.darker());
		panelBotonesAccion.btnGuardar.setForeground(Color.WHITE);
		panelBotonesAccion.btnImprimir.setBackground(Color.ORANGE.darker());
		panelBotonesAccion.btnImprimir.setForeground(Color.WHITE);
		panelBotonesAccion.btnNuevo.setBackground(Color.ORANGE.darker());
		panelBotonesAccion.btnNuevo.setForeground(Color.WHITE);

		this.getRootPane().setDefaultButton(panelBotonesAccion.btnGuardar);

		JScrollPane scrollPane = new JScrollPane(panelContenedor, 
				JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, 
				JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);
		this.add(scrollPane);

		this.setSize(screenSize.width, screenSize.height - 40);
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}
}