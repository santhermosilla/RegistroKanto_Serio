package cl.duocuc.registrokanto.model;

public class EntrenadorGimnasio extends Entrenador {
    private String pueblo;
    private String tipoUsado;


    public EntrenadorGimnasio(int id, String nombre, int cantAtrapados, int cantPokeBalls, int cantSuperBalls, int saldoEntrenador, String pueblo, String tipoUsado) {
        super(id, nombre, cantAtrapados, cantPokeBalls, cantSuperBalls, saldoEntrenador);
        this.pueblo = pueblo;
        this.tipoUsado = tipoUsado;
    }

    public String getPueblo() {
        return pueblo;
    }

    public void setPueblo(String pueblo) {
        this.pueblo = pueblo;
    }

    public String getTipoUsado() {
        return tipoUsado;
    }

    public void setTipoUsado(String tipoUsado) {
        this.tipoUsado = tipoUsado;
    }
}
