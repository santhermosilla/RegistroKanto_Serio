package cl.duocuc.registrokanto.model;

public abstract class Pokemon {
    private String nPokedex;
    private String nombre;
    private String tipo;
    private String mote;

    public Pokemon() {
    }

    public Pokemon(String nPokedex, String nombre, String tipo, String mote) {
        this.nPokedex = nPokedex;
        this.nombre = nombre;
        this.tipo = tipo;
        this.mote = mote;
    }

    public String getnPokedex() {
        return nPokedex;
    }

    public void setnPokedex(String nPokedex) {
        this.nPokedex = nPokedex;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMote() {
        return mote;
    }

    public void setMote(String mote) {
        this.mote = mote;
    }
}
