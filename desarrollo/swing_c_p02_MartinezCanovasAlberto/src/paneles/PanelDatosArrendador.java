/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: DatosArrendador.java
* Autor: Alberto Martínez Cánovas
* Fecha: 24 nov 2025 18:19:39
*/
package paneles;

import java.awt.Color;
import java.awt.Dimension;
import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.text.MaskFormatter;


/**
 * Descripción: [Panel donde se introducen los datos del arrendador y se validan al guardar o imprimir, dni y teléfono 
 * tienen máscara para mayor seguridad] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelDatosArrendador extends JPanel {
	
	/** The telefono. */
	private JLabel nombre, apellidos, dni, telefono;
	
	/** The apellidos J text field. */
	private JTextField nombreJTextField, apellidosJTextField;
	
	/** The telefono format field. */
	private JFormattedTextField dniFormatField, telefonoFormatField;
	
	/** The mascara. */
	private MaskFormatter mascara;

	/**
	 * Instantiates a new panel datos arrendador.
	 */
	public PanelDatosArrendador() {
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.ORANGE.darker(), 2),
				"Datos del Arrendador", TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));

		nombre = new JLabel("Nombre:");
		nombreJTextField = new JTextField(20);
		apellidos = new JLabel("Apellidos:");
		apellidosJTextField = new JTextField(20);
		dni = new JLabel("DNI:");
		telefono = new JLabel("Teléfono:");

		try {
			mascara = new MaskFormatter("########U");
			dniFormatField = new JFormattedTextField(mascara);
			dniFormatField.setBounds(330, 60, 100, 23);
			dniFormatField.setPreferredSize(new Dimension(120, 25));
		} catch (ParseException e) {
			e.printStackTrace();
		}

		try {
			mascara = new MaskFormatter("#########");
			telefonoFormatField = new JFormattedTextField(mascara);
			telefonoFormatField.setBounds(330, 60, 100, 23);
			telefonoFormatField.setPreferredSize(new Dimension(120, 25));
		} catch (ParseException e) {
			e.printStackTrace();
		}

		this.add(nombre);
		this.add(nombreJTextField);
		this.add(apellidos);
		this.add(apellidosJTextField);
		this.add(dni);
		this.add(dniFormatField);
		this.add(telefono);
		this.add(telefonoFormatField);

	}

	/**
	 * Gets the resumen datos.
	 *
	 * @return the resumen datos
	 */
	public String getResumenDatos() {
		StringBuilder sb = new StringBuilder();
		sb.append("Nombre:   ").append(nombreJTextField.getText()).append("\n");
		sb.append("Apellidos:").append(apellidosJTextField.getText()).append("\n");
		sb.append("DNI:      ").append(dniFormatField.getText()).append("\n");
		sb.append("Teléfono: ").append(telefonoFormatField.getText()).append("\n");
		return sb.toString();
	}

	/**
	 * Limpiar formulario.
	 */
	public void limpiarFormulario() {
		nombreJTextField.setText("");
		apellidosJTextField.setText("");
		dniFormatField.setValue(null);
		dniFormatField.setText("");
		telefonoFormatField.setValue(null);
		telefonoFormatField.setText("");
		nombreJTextField.requestFocus();
	}

	/**
	 * Solicitar foco.
	 */
	public void solicitarFoco() {
		nombreJTextField.requestFocus();
	}

	/**
	 * Validar datos.
	 *
	 * @return true, if successful
	 */
	public boolean validarDatos() {
		boolean todoCorrecto = true;
		Border bordeError = BorderFactory.createLineBorder(Color.RED, 2);
		Border bordeNormal = UIManager.getBorder("TextField.border"); 

		if (nombreJTextField.getText().trim().isEmpty()) {
			nombreJTextField.setBorder(bordeError);
			nombreJTextField.setToolTipText("Error: El nombre es obligatorio.");
			todoCorrecto = false;
		} else {
			nombreJTextField.setBorder(bordeNormal);
			nombreJTextField.setToolTipText(null); 
		}

		if (apellidosJTextField.getText().trim().isEmpty()) {
			apellidosJTextField.setBorder(bordeError);
			apellidosJTextField.setToolTipText("Error: Los apellidos son obligatorios.");
			todoCorrecto = false;
		} else {
			apellidosJTextField.setBorder(bordeNormal);
			apellidosJTextField.setToolTipText(null);
		}

		if (!dniFormatField.isEditValid() || dniFormatField.getText().trim().isEmpty()) {
			dniFormatField.setBorder(bordeError);
			dniFormatField.setToolTipText("Error: DNI incompleto o formato incorrecto (8 números + Letra).");
			todoCorrecto = false;
		} else {
			dniFormatField.setBorder(bordeNormal);
			dniFormatField.setToolTipText(null);
		}

		if (!telefonoFormatField.isEditValid() || telefonoFormatField.getText().trim().isEmpty()) {
			telefonoFormatField.setBorder(bordeError);
			telefonoFormatField.setToolTipText("Error: El teléfono debe tener 9 dígitos.");
			todoCorrecto = false;
		} else {
			telefonoFormatField.setBorder(bordeNormal);
			telefonoFormatField.setToolTipText(null);
		}

		return todoCorrecto;
	}

	/**
	 * Resetear estilos.
	 */
	public void resetearEstilos() {
		Border bordeNormal = UIManager.getBorder("TextField.border");
		nombreJTextField.setBorder(bordeNormal);
		apellidosJTextField.setBorder(bordeNormal);
		dniFormatField.setBorder(bordeNormal);
		telefonoFormatField.setBorder(bordeNormal);
	}

}
