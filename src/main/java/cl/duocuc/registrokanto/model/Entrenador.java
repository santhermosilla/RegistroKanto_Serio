package cl.duocuc.registrokanto.model;

import java.util.HashMap;

public class Entrenador {
    private int id;
    private String nombre;
    private String pueblo;
    private String tipo;
    private int cantAtrapados;
    private HashMap<String, String> equipo;
    private int cantPokeBalls;
    private int cantSuperBalls;
    private int saldoEntrenador;

    public Entrenador() {
    }

    public Entrenador(int id, String nombre, String pueblo, String tipo,
                      int cantAtrapados, int cantPokeBalls,
                      int cantSuperBalls, int saldoEntrenador) {
        this.id = id;
        this.nombre = nombre;
        this.pueblo = pueblo;
        this.tipo = tipo;
        this.cantAtrapados = cantAtrapados;
        this.cantPokeBalls = cantPokeBalls;
        this.cantSuperBalls = cantSuperBalls;
        this.saldoEntrenador = saldoEntrenador;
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

    public HashMap<String, String> getEquipo() {
        return equipo;
    }

    public void setEquipo(HashMap<String, String> equipo) {
        this.equipo = equipo;
    }

    public int getCantPokeBalls() {
        return cantPokeBalls;
    }

    public void setCantPokeBalls(int cantPokeBalls) {
        this.cantPokeBalls = cantPokeBalls;
    }

    public int getCantSuperBalls() {
        return cantSuperBalls;
    }

    public void setCantSuperBalls(int cantSuperBalls) {
        this.cantSuperBalls = cantSuperBalls;
    }

    public int getSaldoEntrenador() {
        return saldoEntrenador;
    }

    public void setSaldoEntrenador(int saldoEntrenador) {
        this.saldoEntrenador = saldoEntrenador;
    }
}
