package model;

public abstract class Vehiculo {

    private String marca, modelo;
    private int cv;

    public Vehiculo(){}
    public Vehiculo(String marca, String modelo, int cv) {
        this.marca = marca;
        this.modelo = modelo;
        this.cv = cv;
    }

    public  void metodoAbs(){}

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarDatos(){
        System.out.println("marca = " + marca);
        System.out.println("modelo = " + modelo);
        System.out.println("cv = " + cv);
    }

    public void reprogramarMotor(int cv){
        if (this.cv>200){
            System.out.println(" El motor no se puede reprogramar");
        } else {
            this.cv = cv;
            System.out.println("Motor reprogramado");
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCv() {
        return cv;
    }

    public void setCv(int cv) {
        this.cv = cv;
    }
}
