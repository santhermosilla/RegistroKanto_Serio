package cl.duocuc.registrokanto.dao;

import cl.duocuc.registrokanto.model.Pokemon;
import cl.duocuc.registrokanto.model.PokemonComun;
import cl.duocuc.registrokanto.model.PokemonLegendario;
import cl.duocuc.registrokanto.model.PokemonRaro;
import cl.duocuc.registrokanto.service.DbConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PokemonDAOJdbc {

    private static final String SQLLISTARPOKEMON = "SELECT p.npokedex, p.nombre_pokemon, p.tipo_pokemon, c.horaActividad, c.rutaAparicion," +
            "r.zonaEspecial, r.esAmistoso, l.nivelLegendario, l.origen " +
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

                String horaActividad = rs.getString("horaActividad");
                String zonaEspecial = rs.getString("zonaEspecial");
                String nivelLegendario = rs.getString("nivelLegendario");

                if (horaActividad != null){
                    pokemons.add(new PokemonComun(
                            npokedex, nombre, tipo, horaActividad, rs.getInt("rutaAparicion")
                    ));
                } else if (zonaEspecial != null) {
                    pokemons.add(new PokemonRaro(
                            npokedex, nombre, tipo, zonaEspecial, rs.getBoolean("esAmistoso")
                    ));
                } else if (nivelLegendario != null){
                    pokemons.add(new PokemonLegendario(
                            npokedex, nombre, tipo, nivelLegendario, rs.getString("origen")
                    ));
                }
            }
            return pokemons;
        } catch (SQLException e){
            System.err.println(e);
            throw new PersistenciaException("Error al cargar pokemon", e);
        }
    }

}
