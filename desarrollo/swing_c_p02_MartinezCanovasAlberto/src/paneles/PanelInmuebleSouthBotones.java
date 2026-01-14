/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelInmuebleSouth.java
* Autor: Alberto Martínez Cánovas
* Fecha: 25 nov 2025 13:39:21
*/

package paneles;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;


/**
 * Descripción: [Uno de los dos paneles que he realizado para manejar las fotos del piso, 
 * en este caso con un boton que hace un carrusel de fotos infinito] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelInmuebleSouthBotones extends JPanel {

	/** The rutas imagenes. */
	private String[] rutasImagenes = { "/salon.png", "/bano.png", "/dormitorio.png" };
	
	/** The indice actual. */
	private int indiceActual = 0;
	
	/** The imagen J label. */
	private JLabel imagenJLabel;
	
	/** The siguiente J button. */
	private JButton anteriorJButton, siguienteJButton;

	/**
	 * Instantiates a new panel inmueble south botones.
	 */
	public PanelInmuebleSouthBotones() {
		this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
//		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2),
//				"Galería de Imágenes", TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));

		anteriorJButton = new JButton(" < Anterior ");
		siguienteJButton = new JButton(" Siguiente > ");
		imagenJLabel = new JLabel();

		this.add(anteriorJButton);
		this.add(imagenJLabel);
		this.add(siguienteJButton);

		anteriorJButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cambiarIndice(-1);
			}
		});

		siguienteJButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cambiarIndice(1);
			}
		});
		anteriorJButton.setBackground(Color.ORANGE.darker());
		anteriorJButton.setForeground(Color.WHITE);
		siguienteJButton.setBackground(Color.ORANGE.darker());
		siguienteJButton.setForeground(Color.WHITE);

		mostrarImagen();
	}

	/**
	 * Cambiar indice.
	 *
	 * @param direccion the direccion
	 */
	private void cambiarIndice(int direccion) {
		indiceActual += direccion;

		if (indiceActual < 0) {
			indiceActual = rutasImagenes.length - 1;
		} else if (indiceActual >= rutasImagenes.length) {
			indiceActual = 0;
		}

		mostrarImagen();
	}

	/**
	 * Mostrar imagen.
	 */
	private void mostrarImagen() {
		try {

			ImageIcon iconoOriginal = new ImageIcon(getClass().getResource(rutasImagenes[indiceActual]));
			Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(200, -1, Image.SCALE_SMOOTH);
			imagenJLabel.setIcon(new ImageIcon(imagenEscalada));
			imagenJLabel.setText("");

		} catch (Exception ex) {
			System.err.println("Error cargando imagen: " + rutasImagenes[indiceActual]);
			imagenJLabel.setIcon(null);
			imagenJLabel.setText("Error al cargar");
		}
	}
}