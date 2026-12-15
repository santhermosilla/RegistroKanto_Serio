package cl.duocuc.registrokanto.service;

import cl.duocuc.registrokanto.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeneradorAparicion {

    private final List<Pokemon> comunes = new ArrayList<>();
    private final List<Pokemon> raros = new ArrayList<>();
    private final List<Pokemon> legendarios = new ArrayList<>();
    private final Random random = new Random();

    // Separa la lista completa en tres listas, una por rareza.
    public GeneradorAparicion(List<Pokemon> todos) {
        for (Pokemon p : todos) {
            if (p instanceof PokemonComun) {
                comunes.add(p);
            } else if (p instanceof PokemonRaro) {
                raros.add(p);
            } else if (p instanceof PokemonLegendario) {
                legendarios.add(p);
            }
        }
        if (comunes.isEmpty() && raros.isEmpty() && legendarios.isEmpty()) {
            throw new IllegalArgumentException("No hay Pokemon para elegir");
        }
    }

    // Devuelve un Pokemon al azar respetando los porcentajes.
    public Pokemon generar() {
        List<Pokemon> grupo;
        do {
            grupo = elegirRareza();
        } while (grupo.isEmpty()); // si esa rareza no tiene Pokemon, se vuelve a tirar
        return elegirPokemon(grupo);
    }

    private List<Pokemon> elegirRareza() {
        double total = PorcentajeAparicion.BASE_COMUN + PorcentajeAparicion.BASE_RARO
                + PorcentajeAparicion.BASE_LEGENDARIO;
        double tirada = random.nextDouble() * total;

        if (tirada < PorcentajeAparicion.BASE_COMUN) {
            return comunes;
        }
        if (tirada < PorcentajeAparicion.BASE_COMUN + PorcentajeAparicion.BASE_RARO) {
            return raros;
        }
        return legendarios;
    }

    private Pokemon elegirPokemon(List<Pokemon> grupo) {
        double tirada = random.nextDouble() * sumaPuntajes(grupo);
        for (Pokemon p : grupo) {
            tirada -= puntaje(p);
            if (tirada < 0) {
                return p;
            }
        }
        return grupo.getLast(); // se redondea por decimales, solo en caso de error.
    }

    // Se consigue el puntaje del pokemon, de forma que lo consiga en base a la subclase, pues la clase abstracta no posee el método.
    private double puntaje(Pokemon p) {
        return ((PorcentajeAparicion) p).calcularProbabilidadAparicion();
    }

    private double sumaPuntajes(List<Pokemon> grupo) {
        double suma = 0;
        for (Pokemon p : grupo) {
            suma += puntaje(p);
        }
        return suma;
    }
}
