package model;

public enum Posicion {

    // TIPOS elementos cerrados
    defensa("defensa", 70),
    medio("mediocampista", 50),
    delantero("delantero", 60),
    portero("portero", 80);

    // atributos
    private String definicion;
    private int nivelIncidencia;

    // constructores -> public Posicion(){}
    Posicion() {
    }

    Posicion(String definicion, int nivelIncidencia) {
        this.definicion = definicion;
        this.nivelIncidencia = nivelIncidencia;
    }

    // metodos
    // getter
    public String getDefinicion() {
        return definicion;
    }

    public int getNivelIncidencia() {
        return nivelIncidencia;
    }
}
