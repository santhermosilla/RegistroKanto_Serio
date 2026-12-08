package cl.duocuc.registrokanto.model;

public class EntrenadorLiga extends Entrenador{
    private int puesto;
    private boolean campeon;


    public EntrenadorLiga(int id, String nombre, String pueblo, String tipo, int cantAtrapados, int cantPokeBalls, int cantSuperBalls, int saldo_entrenador, boolean campeon, int puesto) {
        super(id, nombre, pueblo, tipo, cantAtrapados, cantPokeBalls, cantSuperBalls, saldo_entrenador);
        this.campeon = campeon;
        this.puesto = puesto;
    }

    public boolean isCampeon() {
        return campeon;
    }

    public void setCampeon(boolean campeon) {
        this.campeon = campeon;
    }

    public int getPuesto() {
        return puesto;
    }

    public void setPuesto(int puesto) {
        this.puesto = puesto;
    }
}
