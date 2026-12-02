package cl.duocuc.registrokanto.model;

public class PokemonComun extends Pokemon implements PorcentajeAparicion {
    private String horaActividad;
    private int rutaAparicion;

    public PokemonComun(String nPokedex, String nombre, String tipo, String horaActividad, int rutaAparicion) {
        super(nPokedex, nombre, tipo);
        this.horaActividad = horaActividad;
        this.rutaAparicion = rutaAparicion;
    }

    public String gethoraActividad() {
        return horaActividad;
    }

    public void setTipoActividad(String horaActividad) {
        this.horaActividad = horaActividad;
    }

    public int getRutaAparicion() {
        return rutaAparicion;
    }

    public void setRutaAparicion(int rutaAparicion) {
        this.rutaAparicion = rutaAparicion;
    }

    @Override
    public double calcularProbabilidadAparicion() {
        double probabilidad = BASE_COMUN;
        if (horaActividad.equals("NOCHE")) {
            probabilidad -= DESC_NOCHE;
        }
        if (rutaAparicion >= 20) {
            probabilidad -= DESC_RUTA_ALTA;

        }
        return probabilidad;
    }

}