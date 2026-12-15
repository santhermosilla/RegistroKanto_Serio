package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.EntrenadorDAOJdbc;
import cl.duocuc.registrokanto.dao.PersistenciaException;
import cl.duocuc.registrokanto.model.Entrenador;
import cl.duocuc.registrokanto.model.EntrenadorErrante;
import cl.duocuc.registrokanto.model.EntrenadorGimnasio;
import cl.duocuc.registrokanto.model.EntrenadorLiga;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.List;
import java.util.Optional;

public class EntrenadoresController {
    private final EntrenadorDAOJdbc entrenadorDAO = new EntrenadorDAOJdbc();

    @FXML
    private TableView<Entrenador> tblEntrenadores;
    @FXML
    private TableColumn<Entrenador, String> colNombre;
    @FXML
    private TableColumn<Entrenador, String> colTipo;
    @FXML
    private TableColumn<Entrenador, String> colPueblo;
    @FXML
    private TableColumn<Entrenador, String> colSaldo;
    @FXML
    private TableColumn<Entrenador, String> colAtrapados;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(cd -> new SimpleStringProperty((cd.getValue().getNombre())));
        colSaldo.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getSaldoEntrenador())));
        colAtrapados.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getCantAtrapados())));
        colPueblo.setCellValueFactory(cd -> {
            Entrenador e = cd.getValue();
            String pueblo = "-";
            if (e instanceof EntrenadorGimnasio eg) {
                pueblo = eg.getPueblo();
            }
            return new SimpleStringProperty(pueblo);
        });
        colTipo.setCellValueFactory(cd -> {
            Entrenador e = cd.getValue();
            String tipo = "-";
            if (e instanceof EntrenadorErrante) {
                tipo = "Errante";
            } else if (e instanceof EntrenadorGimnasio) {
                tipo = "Gimnasio";
            } else if (e instanceof EntrenadorLiga) {
                tipo = "Liga";
            }
            return new SimpleStringProperty(tipo);
        });
        cargarEntrenadores();

    }

    private void cargarEntrenadores() {
        try {
            List<Entrenador>entrenadores = entrenadorDAO.obtenerEntrenadores();
            tblEntrenadores.setItems(FXCollections.observableArrayList(entrenadores));
        }catch (PersistenciaException e){
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setTitle("Error");
            error.setHeaderText("No se cargaron los entrenadores");
            error.setContentText("Vuelve mas tarde");
            error.showAndWait();
        }
    }

    @FXML
    private void eliminarCuenta() {
        Entrenador entrenador = Sesion.getEntrenadorActual();
        if (entrenador == null) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.setTitle("Sin sesion");
            aviso.setHeaderText(null);
            aviso.setContentText("No hay ningun entrenador en la sesion , prende la gameboy bro");
            aviso.showAndWait();
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmacion");
        alerta.setHeaderText("Deseas eliminar tu cuenta " + entrenador.getNombre() + "?");
        alerta.setContentText("No se puede deshacer , se borraran todos sus datos y pokemon atrapados ");
        Optional<ButtonType> respuesta = alerta.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;

        }
        try {

            entrenadorDAO.eliminarEntrenador(entrenador.getId());

        } catch (PersistenciaException e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setTitle("Error");
            error.setHeaderText("Error al eliminar entrenador");
            error.setContentText("Intente de nuevo mas tarde");
            error.showAndWait();
            return;
        }
        Alert ok =new Alert(Alert.AlertType.INFORMATION);
        ok.setTitle("Entrenador eliminado");
        ok.setHeaderText(null);
        ok.setContentText("RESUMEN : Tuviste " + entrenador.getCantAtrapados() + " Pokemon atrapados , " + entrenador.getNombre() + " tu cuenta fue eliminada. ¡Hasta pronto!");
        ok.showAndWait();
        cerrarSesion();

    }


    @FXML
    private void volverPrincipal() {
        AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
    }

    @FXML
    private void cerrarSesion() {
        Sesion.setEntrenadorActual(null);
        AppNavigator.cambiarVista("vista-inicial.fxml", "Bienvenido a Registro Kanto!");
    }

}
