package cl.duocuc.registrokanto.model;

import java.util.HashMap;

public abstract class Entrenador {
    protected int id;
    protected String nombre;
    protected int cantAtrapados;
    protected HashMap<String, String> equipo;
    protected int cantPokeBalls;
    protected int cantSuperBalls;
    protected int saldoEntrenador;

    public Entrenador() {
    }

    public Entrenador(int id, String nombre,
                      int cantAtrapados, int cantPokeBalls,
                      int cantSuperBalls, int saldoEntrenador) {
        this.id = id;
        this.nombre = nombre;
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
