package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.EntrenadorDAOJdbc;
import cl.duocuc.registrokanto.dao.PersistenciaException;
import cl.duocuc.registrokanto.model.Entrenador;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class InicialController {
    // DAO para buscar al entrenador en la base de datos
    private final EntrenadorDAOJdbc entrenadorDAO = new EntrenadorDAOJdbc();

    // Elementos de la pantalla (los fx:id deben existir en vista-inicial.fxml)
    @FXML
    private TextField txtUsuario;
    @FXML
    private Label lblEstado;

    // Se ejecuta sola una vez, justo cuando la pantalla termina de cargar
    @FXML
    private void initialize() {
        Sesion.setEntrenadorActual(null); // al volver al inicio, no hay nadie con sesión
        lblEstado.setText("");
    }

    // Botón "Iniciar Sesion" (también se activa con Enter en el campo de texto)
    @FXML
    public void iniciarSesion() {

        String nombre = txtUsuario.getText().trim();

        if (nombre.isEmpty()) {
            lblEstado.setText("Ingresa un nombre registrado para iniciar sesion");
            lblEstado.setStyle("-fx-text-fill: red");
            return;
        }

        try {
            // El DAO nuevo no busca por nombre: traemos la lista y buscamos el nombre en ella
            Entrenador entrenador = null;
            for (Entrenador e : entrenadorDAO.obtenerEntrenadores()) {
                if (e.getNombre().equalsIgnoreCase(nombre)) {
                    entrenador = e;
                    break;
                }
            }

            if (entrenador == null) {
                lblEstado.setText("Ingresa un nombre registrado");
                lblEstado.setStyle("-fx-text-fill: red");
                return;
            }
            Sesion.setEntrenadorActual(entrenador); // lo dejamos "guardado" para las demás vistas
            AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
        } catch (PersistenciaException e) {
            lblEstado.setText(e.getMessage()); // error de base de datos
        } catch (Exception e) {
            e.printStackTrace();
            lblEstado.setText("Error al abrir la vista principal");// error al cargar la pantalla
            lblEstado.setStyle("-fx-text-fill: red");
        }
    }

    // Botón "Registrarse"
    @FXML
    public void registrarse() {
        try {
            AppNavigator.cambiarVista("vista-registro.fxml", "Registro de entrenador");
        } catch (Exception e) {
            lblEstado.setText("Error al abrir el registro de entrenador");
            lblEstado.setStyle("-fx-text-fill: red");
        }
    }
}
