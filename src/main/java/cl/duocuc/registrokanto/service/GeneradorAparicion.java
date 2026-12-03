package cl.duocuc.registrokanto.service;

import cl.duocuc.registrokanto.model.Pokemon;
import cl.duocuc.registrokanto.model.PokemonComun;
import cl.duocuc.registrokanto.model.PokemonLegendario;
import cl.duocuc.registrokanto.model.PokemonRaro;
import cl.duocuc.registrokanto.model.PorcentajeAparicion;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Decide que Pokemon aparece. Funciona como tirar DOS DADOS:
 *
 * DADO 1 - la rareza: se tira un numero entre 0 y la suma de las bases (60 + 40 + 10 = 110).
 *      0 a 60    -> sale un comun        (BASE_COMUN = 60)
 *      60 a 100  -> sale un raro         (BASE_RARO = 40)
 *      100 a 110 -> sale un legendario   (BASE_LEGENDARIO = 10)
 *      Como las bases suman 110 y no 100, los porcentajes reales de cada rareza son
 *      60/110 = 54,5 %, 40/110 = 36,4 % y 10/110 = 9,1 %.
 *
 * DADO 2 - el Pokemon: dentro de la rareza que salio, cada Pokemon tiene un "puntaje"
 *      (lo que devuelve calcularProbabilidadAparicion()). Un Pokemon con mas puntaje
 *      ocupa mas espacio en el dado. Se tira un numero entre 0 y la suma de todos los
 *      puntajes y se le van restando los puntajes de a uno: el Pokemon con el que el
 *      numero se acaba (queda menor que 0) es el elegido.
 *
 *      Ejemplo con los legendarios, que tienen puntajes 10, 10, 10, 10 y 5 (suman 45):
 *      sale 23.7 -> 23.7 - 10 (Articuno) = 13.7 -> 13.7 - 10 (Zapdos) = 3.7
 *                -> 3.7 - 10 (Moltres) = -6.3 -> el elegido es Moltres.
 */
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

    /** Devuelve un Pokemon al azar respetando los porcentajes. */
    public Pokemon generar() {
        List<Pokemon> grupo;
        do {
            grupo = elegirRareza();
        } while (grupo.isEmpty()); // si esa rareza no tiene Pokemon (lista filtrada), se vuelve a tirar
        return elegirPokemon(grupo);
    }

    // DADO 1
    private List<Pokemon> elegirRareza() {
        double total = PorcentajeAparicion.BASE_COMUN + PorcentajeAparicion.BASE_RARO
                + PorcentajeAparicion.BASE_LEGENDARIO; // 110
        double tirada = random.nextDouble() * total;

        if (tirada < PorcentajeAparicion.BASE_COMUN) {
            return comunes;
        }
        if (tirada < PorcentajeAparicion.BASE_COMUN + PorcentajeAparicion.BASE_RARO) {
            return raros;
        }
        return legendarios;
    }

    // DADO 2
    private Pokemon elegirPokemon(List<Pokemon> grupo) {
        double tirada = random.nextDouble() * sumaPuntajes(grupo);
        for (Pokemon p : grupo) {
            tirada -= puntaje(p);
            if (tirada < 0) {
                return p;
            }
        }
        return grupo.get(grupo.size() - 1); // solo por redondeo de decimales
    }

    // Pokemon no implementa PorcentajeAparicion (lo hacen PokemonComun, PokemonRaro y PokemonLegendario),
    // por eso hay que convertirlo antes de pedirle su puntaje.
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
