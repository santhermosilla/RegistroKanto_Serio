package cl.duocuc.registrokanto.model;

public interface PorcentajeAparicion {
    // Bases por rareza
    double BASE_COMUN = 60.0;
    double BASE_RARO = 25.0;
    double BASE_LEGENDARIO = 8.0;

    // Descuentos
    double DESC_NOCHE = 5.0;
    double DESC_RUTA_ALTA = 10.0;
    double DESC_ZONA_DIFICIL = 5.0;
    double DESC_NO_AMISTOSO = 5.0;
    double DESC_NIVEL_LEGENDARIO = 3.0;
    double DESC_NIVEL_SINGULAR = 5.0;
    double DESC_ORIGEN_ARTIFICIAL = 2.0;

    double calcularProbabilidadAparicion();
}
