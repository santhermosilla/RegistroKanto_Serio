package cl.duocuc.registrokanto.model;

public class PokemonLegendario extends Pokemon implements PorcentajeAparicion {


    private String nivelLegendario;
    private String origen;

    public PokemonLegendario(String nPokedex, String nombre, String tipo, String nivelLegendario, String origen) {
        super(nPokedex, nombre, tipo);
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

    @Override
    public double calcularProbabilidadAparicion() {
        double probabilidad=BASE_LEGENDARIO;
        if(nivelLegendario.equals("SINGULAR")){
            probabilidad-=DESC_NIVEL_LEGENDARIO;
        }
        return probabilidad;
    }
}
