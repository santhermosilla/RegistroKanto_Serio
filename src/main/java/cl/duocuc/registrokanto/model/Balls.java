package cl.duocuc.registrokanto.model;

public class Balls {
    private int id;
    private String nombre_ball;
    private double precio_ball;

    public Balls(int id, String nombre_ball, double precio_ball) {
        this.id = id;
        this.nombre_ball = nombre_ball;
        this.precio_ball = precio_ball;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre_ball() {
        return nombre_ball;
    }

    public void setNombre_ball(String nombre_ball) {
        this.nombre_ball = nombre_ball;
    }

    public double getPrecio_ball() {
        return precio_ball;
    }

    public void setPrecio_ball(double precio_ball) {
        this.precio_ball = precio_ball;
    }
}
