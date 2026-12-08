package cl.duocuc.registrokanto.model;

public class Ball {
    private int id;
    private String nombreBall;
    private double precioBall;
    private int probabilidadCaptura;

    public Ball(int id, String nombre_ball, double precio_ball, int probabilidadCaptura) {
        this.id = id;
        this.nombreBall = nombre_ball;
        this.precioBall = precio_ball;
        this.probabilidadCaptura = probabilidadCaptura;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre_ball() {
        return nombreBall;
    }

    public void setNombre_ball(String nombre_ball) {
        this.nombreBall = nombre_ball;
    }

    public double getPrecioBall() {
        return precioBall;
    }

    public void setPrecioBall(double precioBall) {
        this.precioBall = precioBall;
    }

    public String getNombreBall() {
        return nombreBall;
    }

    public void setNombreBall(String nombreBall) {
        this.nombreBall = nombreBall;
    }

    public int getProbabilidadCaptura() {
        return probabilidadCaptura;
    }

    public void setProbabilidadCaptura(int probabilidadCaptura) {
        this.probabilidadCaptura = probabilidadCaptura;
    }
}
