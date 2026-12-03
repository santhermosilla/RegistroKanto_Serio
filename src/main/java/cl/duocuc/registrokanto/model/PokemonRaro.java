package cl.duocuc.registrokanto.model;

public class PokemonRaro extends Pokemon implements PorcentajeAparicion {
    private String zonaEspecial;
    private Boolean esAmistoso;

    public PokemonRaro(String nPokedex, String nombre, String tipo, String zonaEspecial, Boolean esAmistoso) {
        super(nPokedex, nombre, tipo);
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

    @Override
    public double calcularProbabilidadAparicion() {
        double probabilidad = BASE_RARO;
        if (zonaEspecial.equals("SAFARI")) {
            probabilidad -= DESC_ZONA_DIFICIL;
        }
        if (!esAmistoso) {
            probabilidad -= DESC_NO_AMISTOSO;
        }
        return probabilidad;

    }

}
