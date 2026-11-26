package cl.duocuc.registrokanto.model;

public class PokemonLegendario extends Pokemon{
    private String nivelLegendario;
    private String origen;

    public PokemonLegendario(String nPokedex, String nombre, String tipo, String mote, String nivelLegendario, String origen) {
        super(nPokedex, nombre, tipo, mote);
        this.nivelLegendario = nivelLegendario;
        this.origen = origen;
    }

    public String getNivelLegendario() {
        return nivelLegendario;
    }

    public void setNivelLegendario(String nivelLegendario) {
        this.nivelLegendario = nivelLegendario;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

}
