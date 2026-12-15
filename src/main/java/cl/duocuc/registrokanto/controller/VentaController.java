package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.EntrenadorDAOJdbc;
import cl.duocuc.registrokanto.dao.EquipoDAOJdbc;
import cl.duocuc.registrokanto.dao.PersistenciaException;
import cl.duocuc.registrokanto.dao.PokemonDAOJdbc;
import cl.duocuc.registrokanto.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class VentaController {
    private final EntrenadorDAOJdbc entrenadorDAOJdbc = new EntrenadorDAOJdbc();
    private final PokemonDAOJdbc pokemonDAOJdbc = new PokemonDAOJdbc();
    private final EquipoDAOJdbc equipoDAOJdbc = new EquipoDAOJdbc();
    //reglas de negocio
    private static final int PRECIO_COMUN = 2500;
    private static final int PRECIO_RARO = 5000;
    private static final int PRECIO_LEGENDARIO = 10000;


    @FXML
    private TableView<Pokemon> tblMisPokemon;
    @FXML
    private TableColumn<Pokemon, String> colPokedex;
    @FXML
    private TableColumn<Pokemon, String> colNombre;
    @FXML
    private TableColumn<Pokemon, String> colRareza;
    @FXML
    private TableColumn<Pokemon, String> colPrecio;
    @FXML
    private Label lblSaldo;
    @FXML
    private Label lblEstado;

    @FXML
    private void initialize() {

        actualizarSaldo();
        colPokedex.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNPokedex()));
        colNombre.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNombre()));
        colRareza.setCellValueFactory(cd -> {
            Pokemon p = cd.getValue();
            String rareza = "-";
            if (p instanceof PokemonComun) {
                rareza = "Comun";
            } else if (p instanceof PokemonRaro) {
                rareza = "Raro";

            } else if (p instanceof PokemonLegendario) {
                rareza = "Legendario";
            }
            return new SimpleStringProperty(rareza);
        });
        colPrecio.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(calcularPrecio(cd.getValue()))));
        cargarMisPokemon();
    }


    private int calcularPrecio(Pokemon p) {

        if (p instanceof PokemonComun) {
            return PRECIO_COMUN;

        } else if (p instanceof PokemonRaro) {
            return PRECIO_RARO;
        } else if (p instanceof PokemonLegendario) {
            return PRECIO_LEGENDARIO;
        }
        return 0;
    }

    private void cargarMisPokemon() {
        try {
            Entrenador entrenador = Sesion.getEntrenadorActual();

            List<Pokemon> todos = pokemonDAOJdbc.obtenerPokemon();
            HashMap<String, String> equipo = equipoDAOJdbc.obtenerEquipo(entrenador.getId());
            List<Pokemon> misPokemon = new ArrayList<>();
            for (Pokemon p : todos) {
                String estado = equipo.get(p.getNPokedex());
                if ("CAPTURADO".equals(estado)) {
                    misPokemon.add(p);
                }
            }
            tblMisPokemon.setItems(FXCollections.observableList(misPokemon));


        } catch (PersistenciaException e) {
            lblEstado.setText("No se pudieron cargar tus Pokemon nub");
        }
    }

    @FXML
    private void vender() {
        Pokemon elegido = tblMisPokemon.getSelectionModel().getSelectedItem();
        if (elegido == null) {

            lblEstado.setText("Tiene que seleccionar un Pokemon");
            return;
        }
        int precio = calcularPrecio(elegido);
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmacion");
        alerta.setHeaderText("Seguro que deseas vender a  " + elegido.getNombre() + " por $" + precio);
        alerta.setContentText("No se puede deshacer , se vendera a: " + elegido.getNombre());
        Optional<ButtonType> respuesta = alerta.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }
        Entrenador entrenador = Sesion.getEntrenadorActual();
        int saldoNuevo = entrenador.getSaldoEntrenador() + precio;
        try {
            equipoDAOJdbc.venderPokemon(entrenador.getId(), elegido.getNPokedex(), saldoNuevo);   // guarda en la BD
            entrenador.setSaldoEntrenador(saldoNuevo);    // recién ahora cambio la memoria
        } catch (PersistenciaException e) {
            lblEstado.setText("No se pudo completar la venta");
            return;
        }
        cargarMisPokemon();
        actualizarSaldo();
        lblEstado.setText("Vendiste a " + elegido.getNombre() + " por $" + precio + " nuevo saldo: $" + entrenador.getSaldoEntrenador());

    }

    private void actualizarSaldo() {
        Entrenador entrenador = Sesion.getEntrenadorActual();

        lblSaldo.setText("Saldo: " + entrenador.getSaldoEntrenador());
    }

    @FXML
    private void salirPrincipal() {
        AppNavigator.cambiarVista("vista-principal.fxml", "Principal");

    }

}
