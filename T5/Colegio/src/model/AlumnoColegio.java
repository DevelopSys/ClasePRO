package model;

import java.util.ArrayList;

public class AlumnoColegio {

    private String nombre;
    private String dni;
    private ArrayList<Asignatura> listaMatriculas;

    public AlumnoColegio(){
        this.listaMatriculas = new ArrayList<>();
    }

    public void matricularse(Asignatura asignatura){
        listaMatriculas.add(asignatura);
    }

    public void mostrarNotas(){
        for (Asignatura item: listaMatriculas) {
            System.out.println("Nota de la asignatura : "+item.getNota());
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public ArrayList<Asignatura> getListaMatriculas() {
        return listaMatriculas;
    }

    public void setListaMatriculas(ArrayList<Asignatura> listaMatriculas) {
        this.listaMatriculas = listaMatriculas;
    }
}
