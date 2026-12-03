package cl.duocuc.registrokanto.model;

public interface PorcentajeAparicion {
    // Bases por rareza
    double BASE_COMUN = 55.0;
    double BASE_RARO = 35.0;
    double BASE_LEGENDARIO = 10.0;

    // Descuentos
    double DESC_NOCHE = 5.0;
    double DESC_RUTA_ALTA = 10.0;
    double DESC_ZONA_DIFICIL = 5.0;
    double DESC_NO_AMISTOSO = 5.0;
    double DESC_NIVEL_LEGENDARIO = 5.0;



    double calcularProbabilidadAparicion();
}
