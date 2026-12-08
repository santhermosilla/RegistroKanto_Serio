package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.BallsDAOJdbc;
import cl.duocuc.registrokanto.dao.EntrenadorDAOJdbc;
import cl.duocuc.registrokanto.dao.EquipoDAOJdbc;
import cl.duocuc.registrokanto.dao.PokemonDAOJdbc;
import cl.duocuc.registrokanto.model.*;
import cl.duocuc.registrokanto.service.GeneradorAparicion;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CapturaController {
    //Declaracion de DAO s
    private final PokemonDAOJdbc pokemonDAO = new PokemonDAOJdbc();
    private final BallsDAOJdbc ballsDAO = new BallsDAOJdbc();
    private final EquipoDAOJdbc equipoDAO = new EquipoDAOJdbc();
    private final EntrenadorDAOJdbc entrenadorDAO = new EntrenadorDAOJdbc();

    List<Pokemon> pokemonList = pokemonDAO.obtenerPokemon();
    private Entrenador entrenadorActual;
    private GeneradorAparicion generadorAparicion;

    @FXML
    private Label lblInfo;
    @FXML
    private Label lblEstado;
    @FXML
    private ImageView imgPokemon;

    @FXML
    public void atrapar(){}
    @FXML
    public void huir(){
        try {
            AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
        } catch (Exception e) {
            lblEstado.setText("Error al volver a la vista principal");
        }
    }
    @FXML
    public void comprarPoke(){}
    @FXML
    public void comprarSuper(){}

    @FXML
    private void initialize(){
        entrenadorActual = Sesion.getEntrenadorActual();
        actualizarGenerador();
        Pokemon pokemonActual = generadorAparicion.generar();
        try {
            URL resource = getClass().getResource(
                    "/cl/duocuc/registrokanto/images/" + pokemonActual.getNombre().toLowerCase() + ".png"
            );
            if (resource == null){
                lblEstado.setText("Error al cargar imagen");
                return;
            }
            Image sprite = new Image(resource.openStream());
            imgPokemon.setImage(sprite);
        } catch (Exception e){
            lblEstado.setText("Error al cargar imagen");
        }
        lblEstado.setText(entrenadorActual.getNombre());
    }

    private void actualizarGenerador(){
        HashMap<String, String> equipo = equipoDAO.obtenerEquipo(entrenadorActual.getId());
        List<Pokemon> disponibles = new ArrayList<>();

        for (Pokemon p : pokemonList){
            String estado = equipo.get(p.getnPokedex());

            if ("AVISTADO".equalsIgnoreCase(estado) || estado == null){
                disponibles.add(p);
            }
        }
        if (disponibles.isEmpty()){
            lblEstado.setText("Los has atrapado a todos!");
            return;
        }
        this.generadorAparicion = new GeneradorAparicion(disponibles);
    }

}
