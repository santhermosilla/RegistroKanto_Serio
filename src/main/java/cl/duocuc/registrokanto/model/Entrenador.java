package cl.duocuc.registrokanto.model;

import java.util.List;

public class Entrenador {
    private int id;
    private String nombre;
    private String pueblo;
    private String tipo;
    private int cantAtrapados;
    private List<Pokemon> pokemonEntrenador;

    public Entrenador() {
    }

    public Entrenador(int id, String nombre, String pueblo, String tipo,int cantAtrapados) {
        this.id = id;
        this.nombre = nombre;
        this.pueblo = pueblo;
        this.tipo = tipo;
        this.cantAtrapados=cantAtrapados;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPueblo() {
        return pueblo;
    }

    public void setPueblo(String pueblo) {
        this.pueblo = pueblo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCantAtrapados() {
        return cantAtrapados;
    }

    public void setCantAtrapados(int cantAtrapados) {
        this.cantAtrapados = cantAtrapados;
    }

    public List<Pokemon> getPokemonEntrenador() {
        return pokemonEntrenador;
    }

    public void setPokemonEntrenador(List<Pokemon> pokemonEntrenador) {
        this.pokemonEntrenador = pokemonEntrenador;
    }

}
