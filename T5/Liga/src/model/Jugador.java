package model;

public class Jugador {

    private int licencia;
    private String nombre;
    private int calidad;
    private int precio;
    private boolean estrella;
    private Posicion posicion;

    public Jugador(int licencia, String nombre, int calidad, int precio, Posicion posicion ) {
        this.licencia = licencia;
        this.nombre = nombre;
        this.precio = precio;
        this.calidad = calidad;
        this.posicion = posicion;
        this.estrella = this.calidad > 90;
    }

    public void mostrarDatos(){
        System.out.println(nombre +" " +calidad +" "+posicion.getDefinicion());
    }

    public int getLicencia() {
        return licencia;
    }

    public void setLicencia(int licencia) {
        this.licencia = licencia;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public boolean isEstrella() {
        return estrella;
    }

    public void setEstrella(boolean estrella) {
        this.estrella = estrella;
    }
}
