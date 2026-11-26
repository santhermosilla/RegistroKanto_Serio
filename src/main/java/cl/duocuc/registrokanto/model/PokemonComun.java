package cl.duocuc.registrokanto.model;

public class PokemonComun extends Pokemon implements PorcentajeAparicion{
    private String horaActividad;
    private int rutaAparicion;

    public PokemonComun(String nPokedex, String nombre, String tipo, String mote, String horaActividad, int rutaAparicion) {
        super(nPokedex, nombre, tipo, mote);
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
   public double PorcentajeAparicion() {
    double posibilidad = 35.0;
if (horaActividad.equals("Noche"){
        posibilidad-= 5;
    }
}
}

