/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelInmuebleWest.java
* Autor: Alberto Martínez Cánovas
* Fecha: 30 nov 2025 15:50:34
*/
package paneles;

import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;


/**
 * Descripción: [Panel con la botonera de guardar, nuevo e imprimir] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelBotonesAccion extends JPanel {

	/** The btn imprimir. */
	public JButton btnImprimir;
	
	/** The btn nuevo. */
	public JButton btnNuevo;
	
	/** The btn guardar. */
	public JButton btnGuardar;

	/**
	 * Instantiates a new panel botones accion.
	 */
	public PanelBotonesAccion() {
		this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

		btnImprimir = new JButton("Imprimir a Documento");
		btnImprimir.setIcon(new ImageIcon(getClass().getResource("/imprimir.png")));

		btnNuevo = new JButton("Nuevo");
		btnNuevo.setIcon(new ImageIcon(getClass().getResource("/nuevo.png")));

		btnGuardar = new JButton("Guardar");
		btnGuardar.setIcon(new ImageIcon(getClass().getResource("/guardar.png")));

		this.add(btnImprimir);
		this.add(btnNuevo);
		this.add(btnGuardar);
	}
}