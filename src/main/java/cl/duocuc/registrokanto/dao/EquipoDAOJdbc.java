package cl.duocuc.registrokanto.dao;

import cl.duocuc.registrokanto.util.DbConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class EquipoDAOJdbc {
    //Se implementan métodos CRUD para manejar el equipo de cada entrenador, se
    //retornará un HashMap, para manejar el estado del pokemón en relación al entrenador.
    //Se recupera únicamente el número de pokedex del pókemon, luego a partir de este se obtendrá
    //los datos del respectivo pokemon y luego se armará el equipo del entrenador con las instancias
    //de cada pokemon en otro como parte del model.

    //Para este método de listar, se utiliza un select en el que se recupera el equipo según el id del entrenador
    private static final String SQLLISTAR = "SELECT npokedex, estado_pokemon FROM " +
            "equipo WHERE id_entrenador = ?";
    private static final String SQLINSERTAR = "INSERT INTO equipo (id_entrenador, npokedex,estado_pokemon)" +
            " VALUES (?,?,?)";
    private static final String SQLACTUALIZAR = "UPDATE equipo SET estado_pokemon = ? WHERE id_entrenador = ? AND npokedex = ?";
    private static final String SQLELIMINAR = "DELETE FROM equipo WHERE id_entrenador = ? AND npokedex = ?";
    private static final String SQLACTUALIZARSALDO = "UPDATE entrenador SET saldo_entrenador= ? WHERE id_entrenador = ? ";

    public HashMap<String, String> obtenerEquipo(int id) {
        HashMap<String, String> equipo = new HashMap<>();
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLLISTAR)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    equipo.put(rs.getString("npokedex"), rs.getString("estado_pokemon"));
                }
                return equipo;
            } catch (SQLException e) {
                throw new PersistenciaException("Error al cargar equipo", e);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error de conexión", e);
        }
    }

    public void insertarPokeEquipo(int entrenador, String pokemon, String estado){
        try(Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLINSERTAR)){
            ps.setInt(1,entrenador);
            ps.setString(2,pokemon);
            ps.setString(3,estado);
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("Error al ingresar pokemon al equipo", e);
        }
    }

    public void actualizarPokeEquipo(String estado, int entrenador, String pokemon){
        try(Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLACTUALIZAR)){
            ps.setString(1, estado);
            ps.setInt(2,entrenador);
            ps.setString(3,pokemon);
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("Error al actualizar pokemon" ,e);
        }
    }

    public void eliminarPokeEquipo(int entrenador, String pokemon){
        try(Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLELIMINAR)){
            ps.setInt(1,entrenador);
            ps.setString(2,pokemon);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar pokemon" ,e);
        }
    }
    public void venderPokemon(int entrenador, String pokemon, int saldoNuevo) {
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement psEquipo = cn.prepareStatement(SQLACTUALIZAR);
             PreparedStatement psSaldo = cn.prepareStatement(SQLACTUALIZARSALDO)) {

            cn.setAutoCommit(false);        // no guardes hasta que te avise

            try {
                psEquipo.setString(1, "AVISTADO");
                psEquipo.setInt(2, entrenador);
                psEquipo.setString(3, pokemon);
                psEquipo.executeUpdate();   // envía el cambio 1

                psSaldo.setInt(1, saldoNuevo);
                psSaldo.setInt(2, entrenador);
                psSaldo.executeUpdate();    // envía el cambio 2

                cn.commit();                // los 2 funcionaron: guardar

            } catch (SQLException e) {
                cn.rollback();              // algo falló: deshacer
                throw e;                    // avisar hacia afuera
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al vender pokemon", e);
        }
    }
}
