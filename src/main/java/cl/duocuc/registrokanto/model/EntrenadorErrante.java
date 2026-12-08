package cl.duocuc.registrokanto.model;

public class EntrenadorErrante extends Entrenador{
    private int cantidadMedallas;
    private boolean botasActivas;


    public boolean isBotasActivas() {
        return botasActivas;
    }

    public void setBotasActivas(boolean botasActivas) {
        this.botasActivas = botasActivas;
    }

    public int getCantidadMedallas() {
        return cantidadMedallas;
    }

    public void setCantidadMedallas(int cantidadMedallas) {
        this.cantidadMedallas = cantidadMedallas;
    }

    public EntrenadorErrante(int id, String nombre, String pueblo, String tipo, int cantAtrapados, int cantPokeBalls, int cantSuperBalls, int saldo_entrenador, boolean botasActivas, int cantidadMedallas) {
        super(id, nombre, pueblo, tipo, cantAtrapados, cantPokeBalls, cantSuperBalls, saldo_entrenador);
        this.botasActivas = botasActivas;
        this.cantidadMedallas = cantidadMedallas;
    }

}
