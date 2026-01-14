/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelInmuebleEast.java
* Autor: Alberto Martínez Cánovas
* Fecha: 25 nov 2025 13:39:07
*/
package paneles;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.function.Consumer;

import javax.swing.InputVerifier;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.MaskFormatter;


/**
 * Descripción: [Primer panel con datos sobre el inmueble] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelInmuebleEast extends JPanel {
	
	/** The puntuacion. */
	private JLabel provincia, fechaFin, numDormitorios, numCamas, ninos, edadNinos, puntuacion;
	
	/** The provincia J combo. */
	private JComboBox provinciaJCombo;
	
	/** The listado provincias. */
	private String[] listadoProvincias = { "Álava", "Albacete", "Alicante", "Almería", "Asturias", "Ávila", "Badajoz",
			"Baleares", "Barcelona", "Burgos", "Cáceres", "Cádiz", "Cantabria", "Castellón", "Ceuta", "Ciudad Real",
			"Córdoba", "Cuenca", "Girona", "Granada", "Guadalajara", "Guipúzcoa", "Huelva", "Huesca", "Jaén",
			"La Coruña", "La Rioja", "Las Palmas", "León", "Lleida", "Lugo", "Madrid", "Málaga", "Melilla", "Murcia",
			"Navarra", "Ourense", "Palencia", "Pontevedra", "Salamanca", "Santa Cruz de Tenerife", "Segovia", "Sevilla",
			"Soria", "Tarragona", "Teruel", "Toledo", "Valencia", "Valladolid", "Vizcaya", "Zamora", "Zaragoza" };

	/** The fecha fin J format field. */
	private JFormattedTextField fechaFinJFormatField;
	
	/** The formato. */
	private DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	/** The fecha inicio referencia. */
	private LocalDate fechaInicioReferencia;
	
	/** The edad ninos J spinner. */
	private JSpinner numDormitoriosJSpinner, numCamasJSpinner, edadNinosJSpinner;
	
	/** The listener cambio camas. */
	private Consumer<Integer> listenerCambioCamas;
	
	/** The ninos J check box. */
	private JCheckBox ninosJCheckBox;
	
	/** The panel contenedor ninos. */
	private JPanel extrasNinos, panelContenedorNinos;
	
	/** The extra ninos J text field. */
	private JTextField extraNinosJTextField;
	
	/** The listener cambio precio. */
	private Runnable listenerCambioPrecio;
	
	/** The slider puntuacion. */
	private JSlider sliderPuntuacion;

	/**
	 * Instantiates a new panel inmueble east.
	 */
	public PanelInmuebleEast() {
//		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2), "East",
//				TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));
		this.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.anchor = GridBagConstraints.WEST;

		provincia = new JLabel("Provincia:");
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.fill = GridBagConstraints.NONE;
		gbc.weightx = 0.0;
		this.add(provincia, gbc);

		provinciaJCombo = new JComboBox(listadoProvincias);
		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(provinciaJCombo, gbc);

		fechaFin = new JLabel("Fecha de Fin:");
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.fill = GridBagConstraints.NONE;
		gbc.weightx = 0.0;
		this.add(fechaFin, gbc);

		try {
			MaskFormatter mascara = new MaskFormatter("##/##/####");
			mascara.setPlaceholderCharacter('_');
			fechaFinJFormatField = new JFormattedTextField(mascara);
		} catch (Exception e) {
			fechaFinJFormatField = new JFormattedTextField();
		}

		fechaFinJFormatField.setInputVerifier(new InputVerifier() {
			@Override
			public boolean verify(JComponent input) {
				JFormattedTextField tf = (JFormattedTextField) input;
				String texto = tf.getText();

				try {
					LocalDate fechaIntroducida = LocalDate.parse(texto, formato);

					if (fechaInicioReferencia != null && fechaIntroducida.isBefore(fechaInicioReferencia)) {
						JOptionPane.showMessageDialog(PanelInmuebleEast.this,
								"La fecha de fin no puede ser anterior a la fecha de alta ("
										+ fechaInicioReferencia.format(formato) + ").",
								"Error Fecha", JOptionPane.WARNING_MESSAGE);

						LocalDate fechaSugerida = fechaInicioReferencia.plusYears(1);
						tf.setText(fechaSugerida.format(formato));
						return false;
					}
					return true;

				} catch (DateTimeParseException e) {
					return true;
				}
			}
		});

		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(fechaFinJFormatField, gbc);

		numDormitorios = new JLabel("Número de dormitorios");
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(numDormitorios, gbc);

		numDormitoriosJSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 4, 1));
		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(numDormitoriosJSpinner, gbc);

		numCamas = new JLabel("Número de camas");
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(numCamas, gbc);

		numCamasJSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 4, 1));
		numCamasJSpinner.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				int valor = (int) numCamasJSpinner.getValue();
				if (listenerCambioCamas != null) {
					listenerCambioCamas.accept(valor);
				}
				notificarCambioPrecio();
			}
		});

		gbc.gridx = 1;
		gbc.gridy = 3;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(numCamasJSpinner, gbc);

		ninos = new JLabel("¿Niños?");
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		this.add(ninos, gbc);

		panelContenedorNinos = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));

		ninosJCheckBox = new JCheckBox();
		ninosJCheckBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				extrasNinos.setVisible(ninosJCheckBox.isSelected());
				notificarCambioPrecio();
			}
		});
		panelContenedorNinos.add(ninosJCheckBox, gbc);

		extrasNinos = new JPanel();

		edadNinos = new JLabel("Edad:");
		extrasNinos.add(edadNinos);

		edadNinosJSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
		extrasNinos.add(edadNinosJSpinner);

		extraNinosJTextField = new JTextField(15);
		extraNinosJTextField.addFocusListener(new FocusListener() {
			@Override
			public void focusGained(FocusEvent e) {
				int edad = (int) edadNinosJSpinner.getValue();
				if (edad >= 0 && edad <= 3) {
					extraNinosJTextField.setText("Cuna");
				} else if (edad >= 4 && edad <= 10) {
					extraNinosJTextField.setText("Cama supletoria pequeña");
				}
			}

			@Override
			public void focusLost(FocusEvent e) {
			}
		});

		extrasNinos.add(extraNinosJTextField);
		extrasNinos.setVisible(false);

		panelContenedorNinos.add(extrasNinos);
		gbc.gridx = 1;
		gbc.gridy = 4;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		gbc.gridwidth = 1;
		this.add(panelContenedorNinos, gbc);

		puntuacion = new JLabel("Valoración Zona: 5/10");
		gbc.gridx = 0;
		gbc.gridy = 5;
		this.add(puntuacion, gbc);

		sliderPuntuacion = new JSlider(JSlider.HORIZONTAL, 0, 10, 5);
		sliderPuntuacion.setMajorTickSpacing(5);
		sliderPuntuacion.setMinorTickSpacing(1);
		sliderPuntuacion.setPaintTicks(true);
		sliderPuntuacion.setPaintLabels(true);
		sliderPuntuacion.setToolTipText("Desliza para puntuar la zona del inmueble");

		sliderPuntuacion.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				puntuacion.setText("Valoración Zona: " + sliderPuntuacion.getValue() + "/10");
			}
		});

		gbc.gridx = 1;
		gbc.gridy = 5;
		this.add(sliderPuntuacion, gbc);
	}

	/**
	 * Sets the al cambiar camas.
	 *
	 * @param listener the new al cambiar camas
	 */
	public void setAlCambiarCamas(Consumer<Integer> listener) {
		this.listenerCambioCamas = listener;
	}

	/**
	 * Calcular fecha fin.
	 *
	 * @param fechaInicio the fecha inicio
	 */
	public void calcularFechaFin(LocalDate fechaInicio) {
		if (fechaInicio != null) {
			this.fechaInicioReferencia = fechaInicio;
			LocalDate fechaCalculada = fechaInicio.plusYears(1);
			fechaFinJFormatField.setText(fechaCalculada.format(formato));
			fechaFinJFormatField.setValue(fechaCalculada.format(formato));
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
	 * Gets the numero camas.
	 *
	 * @return the numero camas
	 */
	public int getNumeroCamas() {
		return (int) numCamasJSpinner.getValue();
	}

	/**
	 * Gets the coste extra.
	 *
	 * @return the coste extra
	 */
	public double getCosteExtra() {
		if (ninosJCheckBox.isSelected()) {
			return 12.0;
		}
		return 0.0;
	}
	
	/**
	 * Gets the resumen datos.
	 *
	 * @return the resumen datos
	 */
	public String getResumenDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Provincia:   ").append(provinciaJCombo.getSelectedItem()).append("\n");
        sb.append("Fecha Fin:   ").append(fechaFinJFormatField.getText()).append("\n");
        sb.append("Dormitorios: ").append(numDormitoriosJSpinner.getValue()).append("\n");
        sb.append("Camas Total: ").append(numCamasJSpinner.getValue()).append("\n");
        sb.append("Con Niños:   ").append(ninosJCheckBox.isSelected() ? "Sí" : "No").append("\n");
        if(ninosJCheckBox.isSelected()) {
            sb.append(" - Edad:     ").append(edadNinosJSpinner.getValue()).append("\n");
            sb.append(" - Extra:    ").append(extraNinosJTextField.getText()).append("\n");
        }
        sb.append("Valoración:  ").append(sliderPuntuacion.getValue()).append("/10\n");
        return sb.toString();
    }

    /**
	 * Limpiar formulario.
	 */
    public void limpiarFormulario() {
        provinciaJCombo.setSelectedIndex(0);
        // Las fechas se reiniciarán desde lógica externa (botón guardar) o aquí a vacío
        fechaFinJFormatField.setText("");
        fechaFinJFormatField.setValue(null);
        numDormitoriosJSpinner.setValue(1);
        numCamasJSpinner.setValue(1);
        ninosJCheckBox.setSelected(false);
        extrasNinos.setVisible(false);
        edadNinosJSpinner.setValue(0);
        extraNinosJTextField.setText("");
        sliderPuntuacion.setValue(5);
    }
    
    /**
	 * Resetear fecha fin.
	 *
	 * @param fechaInicio the fecha inicio
	 */
    // Método auxiliar para el botón Guardar (restablecer fecha fin)
    public void resetearFechaFin(LocalDate fechaInicio) {
        calcularFechaFin(fechaInicio);
    }

}
