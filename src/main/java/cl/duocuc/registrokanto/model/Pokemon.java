package cl.duocuc.registrokanto.model;

public abstract class Pokemon {
    private String nPokedex;
    private String nombre;
    private String tipo;


    public Pokemon() {
    }

    public Pokemon(String nPokedex, String nombre, String tipo) {
        this.nPokedex = nPokedex;
        this.nombre = nombre;
        this.tipo = tipo;

    }

    public String getNPokedex() {
        return nPokedex;
    }

    public void setNPokedex(String nPokedex) {
        this.nPokedex = nPokedex;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "nPokedex='" + nPokedex + '\'' +
                ", nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
