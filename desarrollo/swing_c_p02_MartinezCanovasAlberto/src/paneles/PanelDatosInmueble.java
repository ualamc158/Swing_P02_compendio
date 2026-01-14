/*
* Proyecto: swing_c_p02_MartinezCanovasAlberto
* Paquete: paneles
* Archivo: PanelDatosInmueble.java
* Autor: Alberto Martínez Cánovas
* Fecha: 25 nov 2025 9:08:21
*/
package paneles;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;


/**
 * Descripción: [Panel que contiene todos los datos del inmueble divididos en 3 subpaneles, west, east y south] <br>
 * <br>
 * Licencia: [Licencia para uso educativo de Java Swing]
 *
 * @author Alberto Martínez Cánovas
 * @version 1.0
 * @since 1 dic 2025 8:51:56
 */
public class PanelDatosInmueble extends JPanel {
	
	/** The panel inmueble west. */
	private PanelInmuebleWest panelInmuebleWest;
	
	/** The panel inmueble east. */
	private PanelInmuebleEast panelInmuebleEast;
	
	/** The panel inmueble south botones. */
	private PanelInmuebleSouthBotones panelInmuebleSouthBotones;
	
	/** The panel inmueble south J spinner. */
	private PanelInmuebleSouthJSpinner panelInmuebleSouthJSpinner;
	
	/** The panel superior. */
	private JPanel panelSuperior;

	/**
	 * Instantiates a new panel datos inmueble.
	 */
	public PanelDatosInmueble() {
		this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.ORANGE.darker(), 2),
				"Datos del Inmueble", TitledBorder.CENTER, TitledBorder.TOP, null, Color.BLUE.darker()));
		this.setLayout(new BorderLayout());

		panelInmuebleWest = new PanelInmuebleWest();
		panelInmuebleEast = new PanelInmuebleEast();
		panelInmuebleSouthBotones = new PanelInmuebleSouthBotones();
//		panelInmuebleSouthJSpinner = new PanelInmuebleSouthJSpinner();

		panelInmuebleWest.setAlCambiarFecha(fechaNueva -> {
			panelInmuebleEast.calcularFechaFin(fechaNueva);
		});

		panelInmuebleEast.setAlCambiarCamas(numeroCamas -> {
			panelInmuebleWest.actualizarVisibilidadCamas(numeroCamas);
		});

		Runnable accionRecalcular = () -> {
			calcularPrecioTotal();
		};

		panelInmuebleWest.setAlCambiarVariablesPrecio(accionRecalcular);
		panelInmuebleEast.setAlCambiarVariablesPrecio(accionRecalcular);

		panelSuperior = new JPanel();
		panelSuperior.setLayout(new GridLayout(1, 2));

		panelSuperior.add(panelInmuebleWest);
		panelSuperior.add(panelInmuebleEast);

		this.add(panelSuperior, BorderLayout.NORTH);
		this.add(panelInmuebleSouthBotones, BorderLayout.CENTER);
//		this.add(panelInmuebleSouthJSpinner, BorderLayout.CENTER);
		calcularPrecioTotal();

	}

	/**
	 * Calcular precio total.
	 */
	private void calcularPrecioTotal() {
		int camasActivas = panelInmuebleEast.getNumeroCamas();
		double subtotalWest = panelInmuebleWest.calcularCosteWest(camasActivas);
		double subtotalEast = panelInmuebleEast.getCosteExtra();
		double total = subtotalWest + subtotalEast;
		panelInmuebleWest.actualizarTextoPrecio(total);
	}
	
	/**
	 * Gets the resumen completo.
	 *
	 * @return the resumen completo
	 */
	public String getResumenCompleto() {
        return panelInmuebleWest.getResumenDatos() + "\n" + panelInmuebleEast.getResumenDatos();
    }

    /**
	 * Limpiar todo.
	 */
    public void limpiarTodo() {
        panelInmuebleWest.limpiarFormulario();
        panelInmuebleEast.limpiarFormulario();
        panelInmuebleEast.calcularFechaFin(panelInmuebleWest.getFechaAlta());
    }
    
    /**
	 * Resetear fechas guardar.
	 */
    public void resetearFechasGuardar() {
        panelInmuebleWest.fechaAltaJFormatField.setText(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        panelInmuebleEast.calcularFechaFin(panelInmuebleWest.getFechaAlta());
    }
    
    /**
	 * Validar datos inmueble.
	 *
	 * @return true, if successful
	 */
    public boolean validarDatosInmueble() {
        return panelInmuebleWest.validarDatos();
    }

    /**
	 * Resetear estilos.
	 */
    public void resetearEstilos() {
        panelInmuebleWest.resetearEstilos();
    }

}
