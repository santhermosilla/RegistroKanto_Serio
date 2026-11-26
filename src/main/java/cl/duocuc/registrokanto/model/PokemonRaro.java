package cl.duocuc.registrokanto.model;

public class PokemonRaro extends Pokemon {
    private String zonaEspecial;
    private Boolean esAmistoso;

    public PokemonRaro(String nPokedex, String nombre, String tipo, String mote, String zonaEspecial, Boolean esAmistoso) {
        super(nPokedex, nombre, tipo, mote);
        this.zonaEspecial = zonaEspecial;
        this.esAmistoso = esAmistoso;
    }

    public String getZonaEspecial() {
        return zonaEspecial;
    }

    public void setZonaEspecial(String zonaEspecial) {
        this.zonaEspecial = zonaEspecial;
    }

    public Boolean getEsAmistoso() {
        return esAmistoso;
    }

    public void setEsAmistoso(Boolean esAmistoso) {
        this.esAmistoso = esAmistoso;
    }
}
