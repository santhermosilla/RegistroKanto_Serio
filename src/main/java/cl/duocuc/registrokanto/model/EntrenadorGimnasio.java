package cl.duocuc.registrokanto.model;

public class EntrenadorGimnasio extends Entrenador {
    private String pueblo;
    private String tipoUsado;


    public EntrenadorGimnasio(int id, String nombre, String pueblo, String tipo, int cantAtrapados, int cantPokeBalls, int cantSuperBalls, int saldo_entrenador, String pueblo1, String tipoUsado) {
        super(id, nombre, pueblo, tipo, cantAtrapados, cantPokeBalls, cantSuperBalls, saldo_entrenador);
        this.pueblo = pueblo1;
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
