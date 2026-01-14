/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelInmuebleWest.java
* Autor: Alberto Martínez Cánovas
* Fecha: 25 nov 2025 13:38:49
*/
package paneles;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.InputVerifier;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.Border;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.MaskFormatter;


/**
 * Descripción: [Panel ubicado a la derecha que contiene el resto de datos del inmueble] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelInmuebleWest extends JPanel {
	
	/** The precio min. */
	private JLabel direccion, fechaAlta, numHuespedes, numBanos, tipoCamas, precioMin;
	
	/** The direccion J text field. */
	private JTextField direccionJTextField;
	
	/** The fecha alta J format field. */
	public JFormattedTextField fechaAltaJFormatField;
	
	/** The formato. */
	private DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	/** The listener cambio fecha. */
	private Consumer<LocalDate> listenerCambioFecha;
	
	/** The num banos J spinner. */
	private JSpinner numHuespedesJSpinner, numBanosJSpinner;
	
	/** The tipo cama 4. */
	private JComboBox<String> tipoCama1, tipoCama2, tipoCama3, tipoCama4;
	
	/** The tipos de cama strings. */
	private String[] tiposDeCamaStrings = { "Cama simple", "Cama doble", "Sofá cama" };
	
	/** The panel camas. */
	private JPanel panelCamas;
	
	/** The listener cambio precio. */
	private Runnable listenerCambioPrecio;

	/**
	 * Instantiates a new panel inmueble west.
	 */
	public PanelInmuebleWest() {
//		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2), "West",
//				TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));
		this.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.anchor = GridBagConstraints.WEST;

		direccion = new JLabel("Dirección:");
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 0.0;
		this.add(direccion, gbc);

		direccionJTextField = new JTextField(15);
		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.weightx = 1.0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		this.add(direccionJTextField, gbc);

		fechaAlta = new JLabel("Fecha de Alta");
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.0;
		this.add(fechaAlta, gbc);

		try {
			MaskFormatter mascara = new MaskFormatter("##/##/####");
			mascara.setPlaceholderCharacter('_');
			fechaAltaJFormatField = new JFormattedTextField(mascara);
		} catch (Exception e) {
			fechaAltaJFormatField = new JFormattedTextField();
		}

		fechaAltaJFormatField.setText(LocalDate.now().format(formato));

		fechaAltaJFormatField.setInputVerifier(new InputVerifier() {
			@Override
			public boolean verify(JComponent input) {
				JFormattedTextField tf = (JFormattedTextField) input;
				String texto = tf.getText();

				try {
					LocalDate fechaIntroducida = LocalDate.parse(texto, formato);
					LocalDate hoy = LocalDate.now();

					if (fechaIntroducida.isBefore(hoy)) {
						JOptionPane.showMessageDialog(PanelInmuebleWest.this, "La fecha no puede ser anterior a hoy.",
								"Error Fecha", JOptionPane.WARNING_MESSAGE);
						tf.setText(hoy.format(formato));
						notificarCambio(hoy);
						return false;
					}

					notificarCambio(fechaIntroducida);
					return true;

				} catch (DateTimeParseException e) {
					return true;
				}
			}
		});

		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 1.0;
		this.add(fechaAltaJFormatField, gbc);

		numHuespedes = new JLabel("Número de huespedes");
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.weightx = 1.0;
		this.add(numHuespedes, gbc);

		numHuespedesJSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 8, 1));
		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.weightx = 1.0;
		this.add(numHuespedesJSpinner, gbc);

		numBanos = new JLabel("Número de baños");
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.weightx = 1.0;
		this.add(numBanos, gbc);

		numBanosJSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
		numBanosJSpinner.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				notificarCambioPrecio();
			}
		});
		gbc.gridx = 1;
		gbc.gridy = 3;
		gbc.weightx = 1.0;
		this.add(numBanosJSpinner, gbc);

		tipoCamas = new JLabel("Configuración de camas");
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.weightx = 0.0;
		this.add(tipoCamas, gbc);

		panelCamas = new JPanel();
		panelCamas.setLayout(new GridLayout(1, 4, 5, 0));

		tipoCama1 = new JComboBox<>(tiposDeCamaStrings);
		tipoCama2 = new JComboBox<>(tiposDeCamaStrings);
		tipoCama3 = new JComboBox<>(tiposDeCamaStrings);
		tipoCama4 = new JComboBox<>(tiposDeCamaStrings);

		ActionListener accionCamas = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				notificarCambioPrecio();
			}
		};

		tipoCama1.addActionListener(accionCamas);
		tipoCama2.addActionListener(accionCamas);
		tipoCama3.addActionListener(accionCamas);
		tipoCama4.addActionListener(accionCamas);

		panelCamas.add(tipoCama1);
		panelCamas.add(tipoCama2);
		panelCamas.add(tipoCama3);
		panelCamas.add(tipoCama4);

		gbc.gridx = 1;
		gbc.gridy = 4;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(panelCamas, gbc);
		actualizarVisibilidadCamas(1);

		precioMin = new JLabel("Precio Mínimo: 0€");
		gbc.gridx = 0;
		gbc.gridy = 5;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 0.0;
		this.add(precioMin, gbc);

	}

	/**
	 * Actualizar visibilidad camas.
	 *
	 * @param numeroCamas the numero camas
	 */
	public void actualizarVisibilidadCamas(int numeroCamas) {
		tipoCama1.setVisible(numeroCamas >= 1);
		tipoCama2.setVisible(numeroCamas >= 2);
		tipoCama3.setVisible(numeroCamas >= 3);
		tipoCama4.setVisible(numeroCamas >= 4);

		this.revalidate();
		this.repaint();
	}

	/**
	 * Notificar cambio.
	 *
	 * @param fecha the fecha
	 */
	private void notificarCambio(LocalDate fecha) {
		if (listenerCambioFecha != null) {
			listenerCambioFecha.accept(fecha);
		}
	}

	/**
	 * Sets the al cambiar fecha.
	 *
	 * @param listener the new al cambiar fecha
	 */
	public void setAlCambiarFecha(Consumer<LocalDate> listener) {
		this.listenerCambioFecha = listener;
		notificarCambio(LocalDate.parse(fechaAltaJFormatField.getText(), formato));
	}

	/**
	 * Gets the fecha alta.
	 *
	 * @return the fecha alta
	 */
	public LocalDate getFechaAlta() {
		try {
			return LocalDate.parse(fechaAltaJFormatField.getText(), formato);
		} catch (Exception e) {
			return LocalDate.now();
		}
	}

	/**
	 * Sets the al cambiar variables precio.
	 *
	 * @param listener the new al cambiar variables precio
	 */
	public void setAlCambiarVariablesPrecio(Runnable listener) {
		this.listenerCambioPrecio = listener;
	}

	/**
	 * Notificar cambio precio.
	 */
	private void notificarCambioPrecio() {
		if (listenerCambioPrecio != null) {
			listenerCambioPrecio.run();
		}
	}

	/**
	 * Actualizar texto precio.
	 *
	 * @param precioTotal the precio total
	 */
	public void actualizarTextoPrecio(double precioTotal) {
		precioMin.setText("Precio Mínimo: " + precioTotal + "€");
	}

	/**
	 * Calcular coste west.
	 *
	 * @param numCamasActivas the num camas activas
	 * @return the double
	 */
	public double calcularCosteWest(int numCamasActivas) {
		double subtotal = 0;

		int numBanos = (int) numBanosJSpinner.getValue();
		subtotal += (numBanos * 25);

		JComboBox[] combos = { tipoCama1, tipoCama2, tipoCama3, tipoCama4 };

		for (int i = 0; i < numCamasActivas; i++) {
			String seleccion = (String) combos[i].getSelectedItem();
			if ("Cama doble".equals(seleccion)) {
				subtotal += 20;
			} else if ("Sofá cama".equals(seleccion) || "Cama simple".equals(seleccion)) {
				subtotal += 15;
			}
		}

		return subtotal;
	}

	/**
	 * Gets the resumen datos.
	 *
	 * @return the resumen datos
	 */
	public String getResumenDatos() {
		StringBuilder sb = new StringBuilder();
		sb.append("Dirección:   ").append(direccionJTextField.getText()).append("\n");
		sb.append("Fecha Alta:  ").append(fechaAltaJFormatField.getText()).append("\n");
		sb.append("Huéspedes:   ").append(numHuespedesJSpinner.getValue()).append("\n");
		sb.append("Baños:       ").append(numBanosJSpinner.getValue()).append("\n");
		sb.append("PRECIO MIN:  ").append(precioMin.getText()).append("\n");
		return sb.toString();
	}

	/**
	 * Limpiar formulario.
	 */
	public void limpiarFormulario() {
		direccionJTextField.setText("");
		fechaAltaJFormatField.setText(LocalDate.now().format(formato));
		numHuespedesJSpinner.setValue(1);
		numBanosJSpinner.setValue(1);
		tipoCama1.setSelectedIndex(0);
		tipoCama2.setSelectedIndex(0);
		tipoCama3.setSelectedIndex(0);
		tipoCama4.setSelectedIndex(0);
		precioMin.setText("Precio Mínimo: 0€");
	}

	/**
	 * Validar datos.
	 *
	 * @return true, if successful
	 */
	public boolean validarDatos() {
		boolean todoCorrecto = true;
		Border bordeError = BorderFactory.createLineBorder(Color.RED, 2);
		Border bordeNormal = javax.swing.UIManager.getBorder("TextField.border");

		if (direccionJTextField.getText().trim().isEmpty()) {
			direccionJTextField.setBorder(bordeError);
			direccionJTextField.setToolTipText("Error: La dirección del inmueble es obligatoria.");
			todoCorrecto = false;
		} else {
			direccionJTextField.setBorder(bordeNormal);
			direccionJTextField.setToolTipText(null);
		}

		return todoCorrecto;
	}

	/**
	 * Resetear estilos.
	 */
	public void resetearEstilos() {
		Border bordeNormal = javax.swing.UIManager.getBorder("TextField.border");
		direccionJTextField.setBorder(bordeNormal);
	}

}
