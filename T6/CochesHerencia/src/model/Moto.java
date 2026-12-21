package model;

public final class Moto extends Vehiculo{

    private boolean alforjas;
    private String escape;

    public Moto(){}
    public Moto(String marca, String modelo, boolean alforjas, String escape){
        super(marca,modelo);
        this.alforjas = alforjas;
        this.escape = escape;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("alforjas = " + alforjas);
        System.out.println("escape = " + escape);
    }

    public void realizarCaballito(){
        System.out.println(getCv() > 50 ? "Realizando un caballito": "No tienes potencia");
    }

    public boolean isAlforjas() {
        return alforjas;
    }

    public void setAlforjas(boolean alforjas) {
        this.alforjas = alforjas;
    }

    public String getEscape() {
        return escape;
    }

    public void setEscape(String escape) {
        this.escape = escape;
    }
}
