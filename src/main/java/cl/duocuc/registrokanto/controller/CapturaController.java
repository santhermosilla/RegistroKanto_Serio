package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.*;
import cl.duocuc.registrokanto.model.*;
import cl.duocuc.registrokanto.service.GeneradorAparicion;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.net.URL;
import java.util.*;


public class CapturaController {
    //Declaracion de DAO s
    private final PokemonDAOJdbc pokemonDAO = new PokemonDAOJdbc();
    private final BallsDAOJdbc ballsDAO = new BallsDAOJdbc();
    private final EquipoDAOJdbc equipoDAO = new EquipoDAOJdbc();
    private final EntrenadorDAOJdbc entrenadorDAO = new EntrenadorDAOJdbc();

    private final Random random = new Random();
    private Ball pokeBall;
    private Ball superBall;
    private List<Pokemon> pokemonList;
    private Entrenador entrenadorActual;
    private GeneradorAparicion generadorAparicion;
    private Pokemon pokemonActual;
    private boolean capturando = false;
    private HashMap<String, String> equipo;

    @FXML
    private Label lblInfo;
    @FXML
    private Label lblEstado;
    @FXML
    private ImageView imgPokemon;
    @FXML
    private CheckBox chkPoke;
    @FXML
    private CheckBox chkSuper;



    @FXML
    public void atrapar(){
        boolean pokeSelected = chkPoke.isSelected();
        boolean superSelected = chkSuper.isSelected();

        if (capturando || pokemonActual == null){
            return;
        }
        if (pokeSelected && superSelected){
            lblEstado.setText("Debe elegir solo un tipo de ball");
            return;
        }
        if (!pokeSelected && !superSelected) {
            lblEstado.setText("Debe elegir un tipo de ball");
            return;
        }
        if (pokeSelected && entrenadorActual.getCantPokeBalls() <= 0){
            lblEstado.setText("No te quedan PokeBalls");
            return;
        }
        if (superSelected && entrenadorActual.getCantSuperBalls() <= 0){
            lblEstado.setText("No te quedan SuperBalls");
            return;
        }

        capturando = true;
        Ball ball;
        if (pokeSelected){
            ball = pokeBall;
            entrenadorActual.setCantPokeBalls(entrenadorActual.getCantPokeBalls() - 1);
        } else {
            ball = superBall;
            entrenadorActual.setCantSuperBalls(entrenadorActual.getCantSuperBalls() - 1);
        }
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0), e -> lblEstado.setText("3")),
                new KeyFrame(Duration.seconds(1), e -> lblEstado.setText("2")),
                new KeyFrame(Duration.seconds(2), e -> lblEstado.setText("1")),
                new KeyFrame(Duration.seconds(3))
        );
        timeline.setOnFinished(e -> realizarCaptura(ball));
        timeline.play();
    }

    @FXML
    public void huir(){
        if (capturando) {
            lblEstado.setText("¡Espera, la ball va en camino!");
            return;
        }
        if (pokemonActual == null) {
            volverPrincipal();
            return;
        }
        try {
            String nPokedex = pokemonActual.getNPokedex();
            if (equipo.containsKey(nPokedex)){
                AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
            } else {
                equipoDAO.insertarPokeEquipo(entrenadorActual.getId(), pokemonActual.getNPokedex(), "AVISTADO");
                AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
            }
        } catch (Exception e) {
            lblEstado.setText("Error al volver a la vista principal");
        }
    }
    @FXML
    public void comprarPoke(){
        double precio = pokeBall.getPrecioBall() * 1.5;
        if (entrenadorActual.getSaldoEntrenador() < precio){
            lblEstado.setText("No te alcanza (pobreton)");
            return;
        }
        try {
            entrenadorActual.setCantPokeBalls(entrenadorActual.getCantPokeBalls() + 1);
            entrenadorActual.setSaldoEntrenador(entrenadorActual.getSaldoEntrenador() - (int) precio);
            entrenadorDAO.actualizarEntrenador(entrenadorActual);
            actualizarInfo();
            lblEstado.setText("Compra exitosa!");
        } catch (PersistenciaException e){
            lblEstado.setText("Error al realizar compra");
        }
    }

    @FXML
    public void comprarSuper(){
        double precio = superBall.getPrecioBall() * 1.5;
        if (entrenadorActual.getSaldoEntrenador() < precio){
            lblEstado.setText("No te alcanza (pobreton)");
            return;
        }
        try {
            entrenadorActual.setCantSuperBalls(entrenadorActual.getCantSuperBalls() + 1);
            entrenadorActual.setSaldoEntrenador(entrenadorActual.getSaldoEntrenador() - (int) precio);
            entrenadorDAO.actualizarEntrenador(entrenadorActual);
            actualizarInfo();
            lblEstado.setText("Compra exitosa!");
        } catch (PersistenciaException e){
            lblEstado.setText("Error al generar compra");
        }}

    @FXML
    private void initialize(){
        try{
            pokeBall = ballsDAO.conseguirBall(1);
            superBall = ballsDAO.conseguirBall(2);
            pokemonList = pokemonDAO.obtenerPokemon();
        } catch (PersistenciaException e){lblEstado.setText("Error al conseguir datos " + e.getMessage()); return;}
        entrenadorActual = Sesion.getEntrenadorActual();
        if (entrenadorActual == null){return;}
        actualizarInfo();
        actualizarGenerador();
        if (generadorAparicion == null) {return;}
        pokemonActual = generadorAparicion.generar();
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
    }

    private void actualizarGenerador(){
        try {
            this.equipo = entrenadorActual.getEquipo();
            List<Pokemon> disponibles = new ArrayList<>();

            for (Pokemon p : pokemonList) {
                String estado = equipo.get(p.getNPokedex());

                if ("AVISTADO".equalsIgnoreCase(estado) || estado == null) {
                    disponibles.add(p);
                }
            }
            if (disponibles.isEmpty()) {
                lblEstado.setText("Los has atrapado a todos!");
                return;
            }
            this.generadorAparicion = new GeneradorAparicion(disponibles);
        } catch (PersistenciaException e){
            lblEstado.setText("Error al cargar pokemon");
        }
    }

    private void actualizarInfo(){
        lblInfo.setText("PokeBalls: " + entrenadorActual.getCantPokeBalls() + "\nSuperBalls: " +
                entrenadorActual.getCantSuperBalls() + "\nSaldo: " + entrenadorActual.getSaldoEntrenador());
    }

    private void realizarCaptura(Ball ball){
        capturando = false;
        String nPokedex = pokemonActual.getNPokedex();
        double probabilidad;
            probabilidad = (random.nextDouble() * 100);

            if (probabilidad <= ball.getProbabilidadCaptura()){
                try {
                    if (equipo.containsKey(nPokedex) && equipo.get(nPokedex).equalsIgnoreCase("AVISTADO")){
                        equipoDAO.actualizarPokeEquipo("CAPTURADO", entrenadorActual.getId(), pokemonActual.getNPokedex());
                    } else {
                        equipoDAO.insertarPokeEquipo(
                                entrenadorActual.getId(),
                                pokemonActual.getNPokedex(),
                                "CAPTURADO");
                    }

                    entrenadorActual.setCantAtrapados(entrenadorActual.getCantAtrapados() + 1);
                    entrenadorDAO.actualizarEntrenador(entrenadorActual);
                    Alert atrapado = new Alert(Alert.AlertType.INFORMATION);
                    atrapado.setTitle("Atrapaste a " + pokemonActual.getNombre());
                    atrapado.setHeaderText(null);
                    atrapado.setContentText("Felicidades!, has atrapado a tu pokemon número " + entrenadorActual.getCantAtrapados() );
                    atrapado.setOnHidden(ev -> volverPrincipal());
                    atrapado.show();
                } catch (PersistenciaException e){
                    lblEstado.setText("Error al procesar pokemon " + e.getMessage());
                    actualizarInfo();
                }
            } else {
                lblEstado.setText("No lo lograste atrapar!");
                try{
                entrenadorDAO.actualizarEntrenador(entrenadorActual);
                } catch (PersistenciaException e){
                    lblEstado.setText("Error al actualizar entrenador");
                }
                actualizarInfo();
            }
    }

    private void volverPrincipal(){
        try {
            AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
        } catch (Exception e){
            lblEstado.setText("Error al cambiar de vista");
            chkPoke.setSelected(true);
            chkPoke.setDisable(true);
            chkSuper.setSelected(true);
            chkSuper.setDisable(true);
        }
    }
}
