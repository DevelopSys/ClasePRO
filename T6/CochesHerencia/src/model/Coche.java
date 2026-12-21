package model;

public  class Coche extends Vehiculo{

    private int nPuertas;
    private int par;
    private int capacidadMaletero;

    public Coche(){}



    public Coche(String marca, String modelo, int nPuertas, int par, int capacidadMaletero) {
        super(marca, modelo);
        this.nPuertas = nPuertas;
        this.par = par;
        this.capacidadMaletero = capacidadMaletero;
    }

    public Coche(String  marca, String modelo, int cv,
                 int nPuertas, int par, int capacidadMaletero){
        super(marca, modelo, cv);
        this.capacidadMaletero = capacidadMaletero;
        this.par = par;
        this.nPuertas  = nPuertas;
    }

    public void acelerar(){
        System.out.println(par>100 ? "El coche acelera mucho": "Aceleracion normal");
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("nPuertas = " + nPuertas);
        System.out.println("par = " + par);
        System.out.println("capacidadMaletero = " + capacidadMaletero);
    }

    @Override
    public String toString() {

        return "Coche{" +
                "nPuertas=" + nPuertas +
                ", par=" + par +
                ", capacidadMaletero=" + capacidadMaletero +
                '}';
    }
}
