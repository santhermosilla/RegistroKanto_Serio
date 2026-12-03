package cl.duocuc.registrokanto;

import cl.duocuc.registrokanto.dao.PersistenciaException;
import cl.duocuc.registrokanto.dao.PokemonDAOJdbc;
import cl.duocuc.registrokanto.model.Pokemon;
import cl.duocuc.registrokanto.service.GeneradorAparicion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        PokemonDAOJdbc dao = new PokemonDAOJdbc();
        GeneradorAparicion random = new GeneradorAparicion(dao.obtenerPokemon());
        try{
            List<Pokemon> pokemon = new ArrayList<>(dao.obtenerPokemon());
            for(Pokemon pokemon1 : pokemon){
                System.out.println(pokemon1.toString());
            }
            System.out.println(pokemon.size());
        } catch (PersistenciaException e){
            System.err.println(e);
        }

        for (int i = 0; i < 152; i++) {
            System.out.println(random.generar());
        }

    }
}
