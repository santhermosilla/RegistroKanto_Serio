package cl.duocuc.registrokanto.dao;

import cl.duocuc.registrokanto.model.Ball;
import cl.duocuc.registrokanto.util.DbConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BallsDAOJdbc {
    //En esta clase se busca solamente obtener los tipos de ball existentes e
    //instanciarlos en la clase de balls. Solo se realiza un SELECT en la base de datos

    //Sentencia para listar tipos de balls.
    private static final String SQLLISTAR = "SELECT id_ball, nombre_ball, precio_ball, probabilidad_captura " +
            "FROM ball ORDER BY id_ball";
    private static final String SQLBUSCAR = "SELECT id_ball, nombre_ball, precio_ball, probabilidad_captura " +
            "FROM ball WHERE id_ball = ?";
    //Método para recuperar lista de balls
    public List<Ball> listarBalls() {
        List<Ball> lista = new ArrayList<>();
        try (Connection cn = DbConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQLLISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Ball ball = new Ball(
                        rs.getInt("id_ball"),
                        rs.getString("nombre_ball"),
                        rs.getInt("precio_ball"),
                        rs.getInt("probabilidad_captura")
                );
                lista.add(ball);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al cargar balls", e);
        }
    }
    public Ball conseguirBall(int id){
        try (Connection cn = DbConexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(SQLBUSCAR)){
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    return new Ball(
                            rs.getInt("id_ball"),
                            rs.getString("nombre_ball"),
                            rs.getInt("precio_ball"),
                            rs.getInt("probabilidad_captura")
                    );
                }
                return null;
            }
        } catch (SQLException e){
            throw new PersistenciaException("Error al cargar ball", e);
        }
    }
}



