package cl.duocuc.registrokanto.dao;

import cl.duocuc.registrokanto.model.Pokemon;
import cl.duocuc.registrokanto.model.PokemonComun;
import cl.duocuc.registrokanto.model.PokemonLegendario;
import cl.duocuc.registrokanto.model.PokemonRaro;
import cl.duocuc.registrokanto.util.DbConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PokemonDAOJdbc {

    //Sentencia para recuperar los pokemon de la base de datos, se utiliza LEFT JOIN para que al ejecutar la sentencia, se recuperen los datos incluso
    //cuando el ON no se cumpla o haya retorno de un null.
    private static final String SQLLISTARPOKEMON = "SELECT p.npokedex, p.nombre_pokemon, p.tipo_pokemon, c.hora_actividad, c.ruta_aparicion," +
            "r.zona_especial, r.amistoso, l.nivel_legendario, l.origen_legendario " +
            "FROM pokemon p LEFT JOIN comun c ON p.npokedex = c.npokedex " +
            "LEFT JOIN raro r ON p.npokedex = r.npokedex " +
            "LEFT JOIN legendario l ON p.npokedex = l.npokedex " +
            "ORDER BY p.npokedex";

    public List<Pokemon> obtenerPokemon(){
        List<Pokemon> pokemons = new ArrayList<>();
        try(Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLLISTARPOKEMON);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                String npokedex = rs.getString("npokedex");
                String nombre = rs.getString("nombre_pokemon");
                String tipo = rs.getString("tipo_pokemon");

                String horaActividad = rs.getString("hora_actividad");
                String zona_especial = rs.getString("zona_especial");
                String nivelLegendario = rs.getString("nivel_legendario");

                if (horaActividad != null){
                    pokemons.add(new PokemonComun(
                            npokedex, nombre, tipo, horaActividad, rs.getInt("ruta_aparicion")
                    ));
                } else if (zona_especial != null) {
                    pokemons.add(new PokemonRaro(
                            npokedex, nombre, tipo, zona_especial, rs.getBoolean("amistoso")
                    ));
                } else if (nivelLegendario != null){
                    pokemons.add(new PokemonLegendario(
                            npokedex, nombre, tipo, nivelLegendario, rs.getString("origen_legendario")
                    ));
                }
            }
            return pokemons;
        } catch (SQLException e){
            throw new PersistenciaException("Error al cargar pokemon", e);
        }
    }

}
