/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelInmuebleSouth.java
* Autor: Alberto Martínez Cánovas
* Fecha: 25 nov 2025 13:39:21
*/
package paneles;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;


/**
 * Descripción: [Uno de los dos paneles que he realizado para manejar las fotos del piso, en este caso con un 
 * JSpinner que va mostrando las imagenes dependiendo del número que elijas mostrar] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelInmuebleSouthJSpinner extends JPanel implements ChangeListener {
	
	/** The rutas imagenes. */
	private String[] rutasImagenes = { "/salon.png", "/bano.png", "/dormitorio.png" };
	
	/** The spinner. */
	private JSpinner spinner;
	
	/** The etiqueta texto. */
	private JLabel etiquetaTexto;
	
	/** The panel imagenes. */
	private JPanel panelImagenes;

	/**
	 * Instantiates a new panel inmueble south J spinner.
	 */
	public PanelInmuebleSouthJSpinner() {
		this.setLayout(new BorderLayout());
//		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2),
//				"Galería de Imágenes", TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));
		JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));

		etiquetaTexto = new JLabel("¿Cuántas imágenes quieres mostrar?");
		spinner = new JSpinner(new SpinnerNumberModel(0, 0, 3, 1));
		spinner.addChangeListener(this);

		panelSuperior.add(etiquetaTexto);
		panelSuperior.add(spinner);

		panelImagenes = new JPanel(new FlowLayout(FlowLayout.CENTER));

		this.add(panelSuperior, BorderLayout.NORTH);
		this.add(panelImagenes, BorderLayout.CENTER);
	}

	/**
	 * State changed.
	 *
	 * @param e the e
	 */
	@Override
	public void stateChanged(ChangeEvent e) {
		int valor;
		if (e.getSource() == spinner) {
			valor = (int) spinner.getValue();
			panelImagenes.removeAll();

			for (int i = 0; i < valor; i++) {
				try {
					ImageIcon iconoOriginal = new ImageIcon(getClass().getResource(rutasImagenes[i]));
					Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(300, -1, Image.SCALE_SMOOTH);
					ImageIcon iconoEscalado = new ImageIcon(imagenEscalada);
					panelImagenes.add(new JLabel(iconoEscalado));

				} catch (Exception ex) {
					System.err.println("No se pudo cargar la imagen: " + rutasImagenes[i]);
					panelImagenes.add(new JLabel("Img " + (i + 1)));
				}
			}

			panelImagenes.revalidate();
			panelImagenes.repaint();
		}
	}

}
