/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelResumen.java
* Autor: Alberto Martínez Cánovas
* Fecha: 25 nov 2025 9:16:35
*/
package paneles;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;


/**
 * Descripción: [Panel que al pulsar el botón de imprimir muestra todos los datos introducidos en los paneles anteriores si estos son válidos] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelResumen extends JPanel {
	
	/** The pestanas. */
	private JTabbedPane pestanas;
	
	/** The area arrendador. */
	private JTextArea areaArrendador;
	
	/** The area inmueble. */
	private JTextArea areaInmueble;
	
	/**
	 * Instantiates a new panel resumen.
	 */
	public PanelResumen() {
		this.setLayout(new BorderLayout());
		
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.ORANGE.darker(), 2), 
				"Resumen", TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));

		pestanas = new JTabbedPane();
		
		areaArrendador = new JTextArea();
		areaArrendador.setEditable(false);
		areaArrendador.setFont(new Font("Monospaced", Font.PLAIN, 12));
		
		areaInmueble = new JTextArea();
		areaInmueble.setEditable(false);
		areaInmueble.setFont(new Font("Monospaced", Font.PLAIN, 12));
		
		pestanas.addTab("Arrendador", new JScrollPane(areaArrendador));
		pestanas.addTab("Inmueble", new JScrollPane(areaInmueble));
		
		this.add(pestanas, BorderLayout.CENTER);
	}
	

	/**
	 * Sets the resumen arrendador.
	 *
	 * @param texto the new resumen arrendador
	 */
	public void setResumenArrendador(String texto) {
		areaArrendador.setText(texto);
		pestanas.setSelectedIndex(0); 
	}
	
	/**
	 * Sets the resumen inmueble.
	 *
	 * @param texto the new resumen inmueble
	 */
	public void setResumenInmueble(String texto) {
		areaInmueble.setText(texto);
	}

	/**
	 * Limpiar resumen.
	 */
	public void limpiarResumen() {
		areaArrendador.setText("");
		areaInmueble.setText("");
	}

}