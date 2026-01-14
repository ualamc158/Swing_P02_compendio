/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelCabecera.java
* Autor: Alberto Martínez Cánovas
* Fecha: 24 nov 2025 17:48:09
*/
package paneles;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;


/**
 * Descripción: [Panel cabecera con fondo de color azul cyan] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelCabecera extends JPanel{
	
	/** The nombre empresa. */
	private JLabel nombreEmpresa;
	
	/**
	 * Instantiates a new panel cabecera.
	 */
	public PanelCabecera() {
		this.setBackground(Color.CYAN);
		this.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 30));
        this.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.ORANGE.darker()));

		nombreEmpresa = new JLabel("IndalDomus by Alberto");
		nombreEmpresa.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 25));
		nombreEmpresa.setForeground(Color.BLUE.darker());
		
		this.add(nombreEmpresa);		
	}

}