package cl.duocuc.registrokanto.dao;

import cl.duocuc.registrokanto.model.Entrenador;
import cl.duocuc.registrokanto.util.DbConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EntrenadorDAOJdbc {
    //Clase de implementación para entrenador, el cual realizará los métodos de CRUD

    private static final String SQLLISTAR = "SELECT id_entrenador, id_tipo, nombre_entrenador," +
            "pueblo_entrenador, cant_pokeballs, cant_superballs, saldo_entrenador, " +
            "cant_atrapados FROM entrenador ORDER BY id_entrenador";
    private static final String SQLNOMBRE = "SELECT id_entrenador, id_tipo, nombre_entrenador," +
            "pueblo_entrenador, cant_pokeballs, cant_superballs, saldo_entrenador, " +
            "cant_atrapados FROM entrenador WHERE nombre_entrenador = ?";
    private static final String SQLINSERTAR = "INSERT INTO entrenador (nombre_entrenador," +
            "pueblo_entrenador, cant_pokeballs, cant_superballs, saldo_entrenador, cant_atrapados,id_entrenador, id_tipo) " +
            "VALUES (?,?,?,?,?,?,?,?)";
    private static final String SQLACTUALIZAR = "UPDATE entrenador SET nombre_entrenador = ?, pueblo_entrenador = ?," +
            "cant_pokeballs = ?, cant_superballs = ?, saldo_entrenador = ?, cant_atrapados = ? WHERE id_entrenador = ?";
    private static final String SQLELIMINAR = "DELETE FROM entrenador WHERE id_entrenador = ?";

    //Método para listar los entrenadores registrados en la base de datos.
    public List<Entrenador> obtenerEntrenadores() {
        List<Entrenador> entrenadores = new ArrayList<>();
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLLISTAR);
             ResultSet rs = ps.executeQuery()) {
            String tipo;
            while (rs.next()) {
                int id_tipo = rs.getInt("id_tipo");
                if (id_tipo == 1) {
                    tipo = "Errante";
                } else if (id_tipo == 2) {
                    tipo = "Gimnasio";
                } else {
                    tipo = "Liga";
                }

                Entrenador entrenador = new Entrenador(
                        rs.getInt("id_entrenador"),
                        rs.getString("nombre_entrenador"),
                        rs.getString("pueblo_entrenador"),
                        tipo,
                        rs.getInt("cant_atrapados"),
                        rs.getInt("cant_pokeballs"),
                        rs.getInt("cant_superballs"),
                        rs.getInt("saldo_entrenador")
                );

                entrenadores.add(entrenador);
            }
            return entrenadores;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al cargar entrenadores", e);
        }
    }

    public Entrenador entrenadorNombre(String nombre){
        try (Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLNOMBRE)){
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()){
                String tipo;
                int id_tipo = rs.getInt("id_tipo");
                if (id_tipo == 1) {
                    tipo = "Errante";
                } else if (id_tipo == 2) {
                    tipo = "Gimnasio";
                } else {
                    tipo = "Liga";
                }
                return new Entrenador(
                        rs.getInt("id_entrenador"),
                        rs.getString("nombre_entrenador"),
                        rs.getString("pueblo_entrenador"),
                        tipo,
                        rs.getInt("cant_atrapados"),
                        rs.getInt("cant_pokeballs"),
                        rs.getInt("cant_superballs"),
                        rs.getInt("saldo_entrenador")
                );
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se encontro el entrenador", e);
        }
    }

    public void insertarEntrenador(Entrenador ent) {
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLINSERTAR)) {
            ps.setInt(7, ent.getId());
            if (ent.getTipo().equalsIgnoreCase("Errante")) {
                ps.setInt(8, 1);
            } else if (ent.getTipo().equalsIgnoreCase("Gimnasio")) {
                ps.setInt(8, 2);
            } else {
                ps.setInt(8, 3);
            }
            datosEntrenador(ps, ent);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al ingresar entrenador", e);
        }
    }

    public void actualizarEntrenador(Entrenador ent) {
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLACTUALIZAR)) {
            datosEntrenador(ps, ent);
            ps.setInt(7, ent.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar entrenador", e);
        }
    }

    public void eliminarEntrenador(int id) {
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLELIMINAR)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar entrenador", e);
        }
    }


    private void datosEntrenador(PreparedStatement ps, Entrenador ent) throws SQLException {
        ps.setString(1, ent.getNombre());
        ps.setString(2, ent.getPueblo());
        ps.setInt(3, ent.getCantPokeBalls());
        ps.setInt(4, ent.getCantSuperBalls());
        ps.setInt(5, ent.getSaldo_entrenador());
        ps.setInt(6, ent.getCantAtrapados());
    }
}
