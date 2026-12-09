package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.EquipoDAOJdbc;
import cl.duocuc.registrokanto.dao.PokemonDAOJdbc;
import cl.duocuc.registrokanto.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;


public class PrincipalController {
    private final EquipoDAOJdbc equipoDAO = new EquipoDAOJdbc();
    private final PokemonDAOJdbc pokemonDAO = new PokemonDAOJdbc();

    @FXML
    private TableView<Pokemon> tblPokemon;
    @FXML
    private TableColumn<Pokemon, String> colPokedex;
    @FXML
    private TableColumn<Pokemon, String> colPokemon;
    @FXML
    private TableColumn<Pokemon, String> colTipo;
    @FXML
    private TableColumn<Pokemon, String> colRareza;
    @FXML
    private TableColumn<Pokemon, String> colEstado;
    @FXML
    private Label usuario;
    @FXML
    private Label saldo;

    @FXML
    private void initialize() {
        Entrenador entrenador = Sesion.getEntrenadorActual();

        Sesion.setEquipo(equipoDAO.obtenerEquipo(entrenador.getId()));

        usuario.setText("Usuario:" + entrenador.getNombre());
        saldo.setText("Saldo: " + entrenador.getSaldoEntrenador());

        colPokedex.setCellValueFactory(CellData -> new SimpleStringProperty(CellData.getValue().getNPokedex()));
        colPokemon.setCellValueFactory(CellData -> new SimpleStringProperty(CellData.getValue().getNombre()));
        colTipo.setCellValueFactory(CellData -> new SimpleStringProperty(CellData.getValue().getTipo()));

        colRareza.setCellValueFactory(CellData -> {
            Pokemon p = CellData.getValue();
            String rareza;
            if (p instanceof PokemonLegendario) {
                rareza = "Legendario";
            } else if (p instanceof PokemonRaro) {
                rareza = "Raro";

            } else  {
                rareza = "Comun";
            }
            return new SimpleStringProperty(rareza);
        });
        colEstado.setCellValueFactory(CellData ->{
            String estado =Sesion.getEquipo().get(CellData.getValue().getNPokedex());
            if(estado==null){
                estado="SIN VER";
            }
            return new SimpleStringProperty(estado);
        });
        tblPokemon.setItems(FXCollections.observableArrayList(pokemonDAO.obtenerPokemon()));
    }
    @FXML
    private void cerrarSesion(){
        AppNavigator.cambiarVista("vista-inicial.fxml" ,"Bienvenido a Registro Kanto!");
    }
    @FXML
    private void verEntrenadores(){
        AppNavigator.cambiarVista("vista-entrenadores.fxml","Entrenadores!");
    }
    @FXML
    private void atrapar(){
        AppNavigator.cambiarVista("vista-atrapar.fxml","Atrapar!");
    }
    @FXML
    private void tienda(){
        AppNavigator.cambiarVista("vista-tienda.fxml","Tienda!");
    }


}