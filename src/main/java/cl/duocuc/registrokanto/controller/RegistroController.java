
package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.dao.EntrenadorDAOJdbc;
import cl.duocuc.registrokanto.dao.PersistenciaException;
import cl.duocuc.registrokanto.model.Entrenador;
import cl.duocuc.registrokanto.model.EntrenadorErrante;
import cl.duocuc.registrokanto.model.EntrenadorGimnasio;
import cl.duocuc.registrokanto.model.EntrenadorLiga;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegistroController {
    // Valores con los que nace todo entrenador nuevo (tomados del entrenador de prueba del script SQL)
    private static final int POKEBALLS_INICIALES = 10;
    private static final int SUPERBALLS_INICIALES = 10;
    private static final int SALDO_INICIAL = 10000;

    private final EntrenadorDAOJdbc entrenadorDAO = new EntrenadorDAOJdbc();

    // Datos generales
    @FXML
    private TextField txtNombre;
    @FXML
    private ComboBox<String> cmbTipoEntrenador;
    // Datos de entrenador Liga
    @FXML
    private TextField txtPuesto;
    @FXML
    private CheckBox chkCampeon;
    // Datos de entrenador Gimnasio
    @FXML
    private TextField txtPueblo;
    @FXML
    private TextField txtTipo;
    // Datos de entrenador Errante
    @FXML
    private TextField txtMedallas;
    @FXML
    private CheckBox chkBotas;
    // Mensajes para el usuario
    @FXML
    private Label lblEstado;

    // Se ejecuta sola al abrir la pantalla: llena el combo con los 3 tipos 
    @FXML
    private void initialize() {
        cmbTipoEntrenador.getItems().addAll("Errante", "Gimnasio", "Liga");
        lblEstado.setText("");
        cmbTipoEntrenador.valueProperty().addListener((obs, valorAnterior, nuevoValor) -> {
            actualizarCampos(nuevoValor);
        });
        actualizarCampos(null);

    }

private void actualizarCampos(String TipoEntrenador) {
    boolean esErrante = "Errante".equals(TipoEntrenador);
    boolean esGimnasio = "Gimnasio".equals(TipoEntrenador);
    boolean esLiga = "Liga".equals(TipoEntrenador);
    txtPuesto.setDisable(!esLiga);
    chkCampeon.setDisable(!esLiga);

    txtPueblo.setDisable(!esGimnasio);
    txtTipo.setDisable(!esGimnasio);

    txtMedallas.setDisable(!esErrante);
    chkBotas.setDisable(!esErrante);


}

    // Botón "Registrar"
    @FXML
    public void guardarEntrenador() {
        String nombre = txtNombre.getText().trim();
        String tipo = cmbTipoEntrenador.getValue();

        if (nombre.isEmpty()) {
            lblEstado.setText("Ingresa el nombre del entrenador");
            return;
        }
        if (tipo == null) {
            lblEstado.setText("Selecciona el tipo de entrenador");
            return;
        }

        try {
            // Evitamos nombres repetidos, porque el login busca por nombre
            for (Entrenador e : entrenadorDAO.obtenerEntrenadores()) {
                if (e.getNombre().equalsIgnoreCase(nombre)) {
                    lblEstado.setText("Ya existe un entrenador con ese nombre");
                    return;
                }
            }

            Entrenador nuevo = crearEntrenador(tipo, nombre);
            if (nuevo == null) {
                return; // crearEntrenador ya dejó el mensaje de error
            }

            entrenadorDAO.insertarEntrenador(nuevo); // guarda en la BD
            limpiarFormulario();
            lblEstado.setText("Entrenador registrado. Ya puedes volver e iniciar sesión");
        } catch (NumberFormatException e) {
            lblEstado.setText("Medallas y puesto deben ser números enteros");
        } catch (PersistenciaException e) {
            lblEstado.setText(e.getMessage()); // error de base de datos
        } catch (Exception e) {
            lblEstado.setText("Error inesperado al registrar el entrenador");
        }
    }

    // Botón "Volver"
    @FXML
    public void volverMenu() {
        try {
            AppNavigator.cambiarVista("vista-inicial.fxml", "Registro Kanto");
        } catch (Exception e) {
            lblEstado.setText("Error al volver al inicio");
        }
    }

    // Arma el objeto correcto (Errante, Gimnasio o Liga) según lo elegido en el combo
    private Entrenador crearEntrenador(String tipo, String nombre) {
        switch (tipo) {
            case "Errante": {
                int medallas = Integer.parseInt(txtMedallas.getText().trim());
                if (medallas < 0) {
                    lblEstado.setText("Las medallas no pueden ser negativas");
                    return null;
                }
                // id = 0: el id real lo asigna la base de datos (AUTO_INCREMENT)
                return new EntrenadorErrante(0, nombre, 0, POKEBALLS_INICIALES,
                        SUPERBALLS_INICIALES, SALDO_INICIAL, chkBotas.isSelected(), medallas);
            }
            case "Gimnasio": {
                String pueblo = txtPueblo.getText().trim();
                String tipoUsado = txtTipo.getText().trim();
                if (pueblo.isEmpty() || tipoUsado.isEmpty()) {
                    lblEstado.setText("Ingresa el pueblo y el tipo usado del gimnasio");
                    return null;
                }
                return new EntrenadorGimnasio(0, nombre, 0, POKEBALLS_INICIALES,
                        SUPERBALLS_INICIALES, SALDO_INICIAL, pueblo, tipoUsado);
            }
            case "Liga": {
                int puesto = Integer.parseInt(txtPuesto.getText().trim());
                if (puesto <= 0) {
                    lblEstado.setText("El puesto debe ser mayor que cero");
                    return null;
                }
                return new EntrenadorLiga(0, nombre, 0, POKEBALLS_INICIALES,
                        SUPERBALLS_INICIALES, SALDO_INICIAL, chkCampeon.isSelected(), puesto);
            }
            default:
                lblEstado.setText("Tipo de entrenador no válido");
                return null;
        }
    }

    // Deja la pantalla en blanco después de registrar
    private void limpiarFormulario() {
        txtNombre.clear();
        txtPuesto.clear();
        txtPueblo.clear();
        txtTipo.clear();
        txtMedallas.clear();
        chkCampeon.setSelected(false);
        chkBotas.setSelected(false);
        cmbTipoEntrenador.setValue(null);
    }
}