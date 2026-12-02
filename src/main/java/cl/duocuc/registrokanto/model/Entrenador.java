package cl.duocuc.registrokanto.model;

public class Entrenador {
    private int id;
    private String nombre;
    private String pueblo;
    private String tipo;
    private int cantAtrapados;

    public Entrenador() {
    }

    public Entrenador(int id, String nombre, String pueblo, String tipo,int cantAtrapados) {
        this.id = id;
        this.nombre = nombre;
        this.pueblo = pueblo;
        this.tipo = tipo;
        this.cantAtrapados=cantAtrapados;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPueblo() {
        return pueblo;
    }

    public void setPueblo(String pueblo) {
        this.pueblo = pueblo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


}
