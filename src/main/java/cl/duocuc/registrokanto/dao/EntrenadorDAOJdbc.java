package cl.duocuc.registrokanto.dao;

import cl.duocuc.registrokanto.model.Entrenador;
import cl.duocuc.registrokanto.model.EntrenadorErrante;
import cl.duocuc.registrokanto.model.EntrenadorGimnasio;
import cl.duocuc.registrokanto.model.EntrenadorLiga;
import cl.duocuc.registrokanto.util.DbConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;

public class EntrenadorDAOJdbc {
    //Clase de implementación para entrenador, el cual realizará los métodos de CRUD
    private static final String SQLLISTAR = """
            SELECT e.id_entrenador, e.nombre_entrenador, \
            e.cant_pokeballs, e.cant_superballs, e.saldo_entrenador, e.cant_atrapados,
            er.nro_medallas, er.botas_activas, \
            g.pueblo_gimnasio, g.tipo_gimnasio, \
            l.puesto_liga, l.campeon_liga
            FROM entrenador e LEFT JOIN errante er\s
            ON e.id_entrenador = er.id_entrenador
            LEFT JOIN gimnasio g\s
            ON e.id_entrenador = g.id_entrenador
            LEFT JOIN liga l
            ON e.id_entrenador = l.id_entrenador
            ORDER BY e.id_entrenador;""";
    private static final String SQLINSERTARGENERAL =
            "INSERT INTO entrenador (nombre_entrenador, cant_pokeballs, cant_superballs, saldo_entrenador, cant_atrapados) VALUES (?,?,?,?,?)";
    private static final String SQLINSERTARERRANTE = "INSERT INTO errante VALUES " +
            "(?,?,?)";
    private static final String SQLINSERTARGIMNASIO = "INSERT INTO gimnasio VALUES " +
            "(?,?,?)";
    private static final String SQLINSERTARLIGA = "INSERT INTO liga VALUES " +
            "(?,?,?)";
    private static final String SQLACTUALIZARGENERAL = "UPDATE entrenador SET nombre_entrenador = ?, cant_pokeballs = ?, cant_superballs = ?," +
            "saldo_entrenador = ?, cant_atrapados = ? WHERE id_entrenador = ?";
    private static final String SQLACTUALIZARERRANTE = "UPDATE errante SET nro_medallas = ?," +
            "botas_activas = ? WHERE id_entrenador = ?";
    private static final String SQLACTUALIZARGIMNASIO = "UPDATE gimnasio SET pueblo_gimnasio = ?, " +
            "tipo_gimnasio = ? WHERE id_entrenador = ?";
    private static final String SQLACTUALIZARLIGA = "UPDATE liga SET puesto_liga = ?, campeon_liga = ? " +
            "WHERE id_entrenador = ?";

    private static final String SQLELIMINAR = "DELETE FROM entrenador WHERE id_entrenador = ?";


 /*   public List<Entrenador> obtenerEntrenadores(){
        List<Entrenador> entrenadores = new ArrayList<>();
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLLISTAR);
             ResultSet rs = ps.executeQuery()){
            if (!rs.next()) {
                return null; // no existe ese entrenador
            }
             while (rs.next()){
                 int id = rs.getInt("id_entrenador");
                 String nombre = rs.getString("nombre_entrenador");
                 int cantPoke = rs.getInt("cant_pokeballs");
                 int cantSuper = rs.getInt("cant_superballs");
                 int saldo = rs.getInt("saldo_entrenador");
                 int cantAtrapados = rs.getInt("cant_atrapados");

                 //Atributos para filtrar
                 Integer medallas = rs.getObject("nro_medallas", Integer.class);
                 String pueblo = rs.getString("pueblo_gimnasio");
                 Integer puesto = rs.getObject("puesto_liga", Integer.class);

                 if (medallas != null){
                     entrenadores.add(
                             new EntrenadorErrante(
                             id, nombre, cantAtrapados, cantPoke, cantSuper, saldo,
                             rs.getBoolean("botas_activas"), medallas
                     ));
                 } else if (pueblo != null) {
                     entrenadores.add(
                             new EntrenadorGimnasio(
                                     id, nombre, cantAtrapados, cantPoke, cantSuper, saldo,
                                     pueblo, rs.getString("tipo_gimnasio")
                             )
                     );
                 } else if (puesto != null) {
                    entrenadores.add(
                            new EntrenadorLiga(
                                    id, nombre, cantAtrapados, cantPoke, cantSuper, saldo,
                                    rs.getBoolean("campeon_liga"),puesto
                            )
                    );
                 }

             }
            return entrenadores;
        } catch (SQLException e){
            throw new PersistenciaException("Error al cargar entrenadores", e);
        }
    }
    */
 public List<Entrenador> obtenerEntrenadores() {
     List<Entrenador> entrenadores = new ArrayList<>();
     try (Connection cn = DbConexion.getConexion();
          PreparedStatement ps = cn.prepareStatement(SQLLISTAR);
          ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
             int id = rs.getInt("id_entrenador");
             String nombre = rs.getString("nombre_entrenador");
             int cantPoke = rs.getInt("cant_pokeballs");
             int cantSuper = rs.getInt("cant_superballs");
             int saldo = rs.getInt("saldo_entrenador");
             int cantAtrapados = rs.getInt("cant_atrapados");

             // Atributos para filtrar
             Integer medallas = rs.getObject("nro_medallas", Integer.class);
             String pueblo = rs.getString("pueblo_gimnasio");
             Integer puesto = rs.getObject("puesto_liga", Integer.class);

             if (medallas != null) {
                 entrenadores.add(new EntrenadorErrante(
                         id, nombre, cantAtrapados, cantPoke, cantSuper, saldo,
                         rs.getBoolean("botas_activas"), medallas
                 ));
             } else if (pueblo != null) {
                 entrenadores.add(new EntrenadorGimnasio(
                         id, nombre, cantAtrapados, cantPoke, cantSuper, saldo,
                         pueblo, rs.getString("tipo_gimnasio")
                 ));
             } else if (puesto != null) {
                 entrenadores.add(new EntrenadorLiga(
                         id, nombre, cantAtrapados, cantPoke, cantSuper, saldo,
                         rs.getBoolean("campeon_liga"), puesto
                 ));
             }
         }
         return entrenadores;
     } catch (SQLException e) {
         throw new PersistenciaException("Error al cargar entrenadores", e);
     }
 }

 /*
    public void insertarEntrenador(Entrenador en){
        try (Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLINSERTARGENERAL)){
            cn.setAutoCommit(false);
            ps.setString(1, en.getNombre());
            ps.setInt(2, en.getCantPokeBalls());
            ps.setInt(3, en.getCantSuperBalls());
            ps.setInt(4, en.getSaldoEntrenador());
            ps.setInt(5, en.getCantAtrapados());
            ps.executeUpdate();
            if (en.getClass() == EntrenadorErrante.class){
                try(PreparedStatement pser = cn.prepareStatement(SQLINSERTARERRANTE)){
                    pser.setInt(1, en.getId());
                    pser.setInt(2, ((EntrenadorErrante) en).getCantidadMedallas());
                    pser.setBoolean(3, ((EntrenadorErrante) en).isBotasActivas());
                    pser.executeUpdate();
                    cn.commit();
                } catch (SQLException e){
                    cn.rollback();
                    throw new RuntimeException(e);
                }
            } else if (en.getClass() == EntrenadorGimnasio.class) {
                try(PreparedStatement psgi = cn.prepareStatement(SQLINSERTARGIMNASIO)){
                    psgi.setInt(1, en.getId());
                    psgi.setString(2, ((EntrenadorGimnasio) en).getPueblo());
                    psgi.setString(3, ((EntrenadorGimnasio) en).getTipoUsado());
                    psgi.executeUpdate();
                    cn.commit();
                } catch (SQLException e){
                    cn.rollback();
                    throw new RuntimeException(e);
                }
            } else if (en.getClass() == EntrenadorLiga.class) {
                try(PreparedStatement psli = cn.prepareStatement(SQLINSERTARLIGA)){
                    psli.setInt(1, en.getId());
                    psli.setInt(2, ((EntrenadorLiga) en).getPuesto());
                    psli.setBoolean(3, ((EntrenadorLiga) en).isCampeon());
                    psli.executeUpdate();
                    cn.commit();
                } catch (SQLException e){
                    cn.rollback();
                    throw new RuntimeException(e);
                }
            } else {
                cn.rollback();
                throw new RuntimeException();
            }
            cn.commit();
        } catch (SQLException | RuntimeException e){
            throw new PersistenciaException("Error al ingresar entrenador", e);
        }
    }
    */
 public void insertarEntrenador(Entrenador en) {
     try (Connection cn = DbConexion.getConexion();
          PreparedStatement ps = cn.prepareStatement(SQLINSERTARGENERAL, Statement.RETURN_GENERATED_KEYS)) {
         cn.setAutoCommit(false);

         ps.setString(1, en.getNombre());
         ps.setInt(2, en.getCantPokeBalls());
         ps.setInt(3, en.getCantSuperBalls());
         ps.setInt(4, en.getSaldoEntrenador());
         ps.setInt(5, en.getCantAtrapados());
         ps.executeUpdate();

         // Obtenemos el id_entrenador que generó el AUTO_INCREMENT
         int idGenerado;
         try (ResultSet keys = ps.getGeneratedKeys()) {
             if (!keys.next()) {
                 cn.rollback();
                 throw new SQLException("No se pudo obtener el ID generado");
             }
             idGenerado = keys.getInt(1);
         }

         if (en instanceof EntrenadorErrante er) {
             try (PreparedStatement pser = cn.prepareStatement(SQLINSERTARERRANTE)) {
                 pser.setInt(1, idGenerado);
                 pser.setInt(2, er.getCantidadMedallas());
                 pser.setBoolean(3, er.isBotasActivas());
                 pser.executeUpdate();
             }
         } else if (en instanceof EntrenadorGimnasio gi) {
             try (PreparedStatement psgi = cn.prepareStatement(SQLINSERTARGIMNASIO)) {
                 psgi.setInt(1, idGenerado);
                 psgi.setString(2, gi.getPueblo());
                 psgi.setString(3, gi.getTipoUsado());
                 psgi.executeUpdate();
             }
         } else if (en instanceof EntrenadorLiga li) {
             try (PreparedStatement psli = cn.prepareStatement(SQLINSERTARLIGA)) {
                 psli.setInt(1, idGenerado);
                 psli.setInt(2, li.getPuesto());
                 psli.setBoolean(3, li.isCampeon());
                 psli.executeUpdate();
             }
         } else {
             cn.rollback();
             throw new RuntimeException("Tipo de entrenador no soportado");
         }

         cn.commit();
     } catch (SQLException | RuntimeException e) {
         throw new PersistenciaException("Error al ingresar entrenador", e);
     }
 }

    public void actualizarEntrenador(Entrenador en){
        try(Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLACTUALIZARGENERAL)){
            cn.setAutoCommit(false);
            ps.setString(1, en.getNombre());
            ps.setInt(2, en.getCantPokeBalls());
            ps.setInt(3, en.getCantSuperBalls());
            ps.setInt(4, en.getSaldoEntrenador());
            ps.setInt(5, en.getCantAtrapados());
            ps.setInt(6, en.getId());
            ps.executeUpdate();
            if (en.getClass() == EntrenadorErrante.class){
                try (PreparedStatement pser = cn.prepareStatement(SQLACTUALIZARERRANTE)){
                    pser.setInt(1, ((EntrenadorErrante) en).getCantidadMedallas());
                    pser.setBoolean(2, ((EntrenadorErrante) en).isBotasActivas());
                    pser.setInt(3, en.getId());
                    pser.executeUpdate();
                    cn.commit();
                } catch (SQLException e){
                    cn.rollback();
                    throw new RuntimeException(e);
                }
            } else if (en.getClass() == EntrenadorGimnasio.class) {
                try (PreparedStatement psgi = cn.prepareStatement(SQLACTUALIZARGIMNASIO)){
                    psgi.setString(1, ((EntrenadorGimnasio) en).getPueblo());
                    psgi.setString(2, ((EntrenadorGimnasio) en).getTipoUsado());
                    psgi.setInt(3, en.getId());
                    psgi.executeUpdate();
                    cn.commit();
                } catch (SQLException e){
                    cn.rollback();
                    throw new RuntimeException(e);
                }
            } else if (en.getClass() == EntrenadorLiga.class) {
                try (PreparedStatement psli = cn.prepareStatement(SQLACTUALIZARLIGA)){
                    psli.setInt(1, ((EntrenadorLiga) en).getPuesto());
                    psli.setBoolean(2, ((EntrenadorLiga) en).isCampeon());
                    psli.setInt(3, en.getId());
                    psli.executeUpdate();
                    cn.commit();
                } catch (SQLException e){
                    cn.rollback();
                    throw new RuntimeException(e);
                }
            } else {
                cn.rollback();
                throw new RuntimeException("Error al conseguir tipo de entrenador");
            }
            cn.commit();
        } catch (SQLException | RuntimeException e){
            throw new PersistenciaException("Error al actualizar entrenador", e);
        }
    }

    public void eliminarEntrenador(int id){
        try (Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLELIMINAR)){
            ps.setInt(1,id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar entrenador", e);
        }

    }
}
