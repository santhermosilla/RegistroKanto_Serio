package cl.duocuc.registrokanto.app;

import cl.duocuc.registrokanto.model.Entrenador;

import java.util.HashMap;

public class Sesion {
    //Esta clase funciona para cargar la sesion del entrenador actual y
    //de esta forma acceder a el desde cualquier controller.

    private static Entrenador entrenadorActual;

    public static Entrenador getEntrenadorActual(){ return entrenadorActual;}
    public static void setEntrenadorActual(Entrenador entrenador) {entrenadorActual = entrenador;}

    public static HashMap<String, String> getEquipo() {
        return entrenadorActual.getEquipo();
    }

    public static void setEquipo(HashMap<String, String> equipo) {
        entrenadorActual.setEquipo(equipo);
    }
}
