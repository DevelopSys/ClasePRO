package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;


@Getter
@Setter
public class Alumno {

    private String nombre, correo, dni;
    private ArrayList<Asignatura> asignaturas;

    public Alumno(){}
    public Alumno(String nombre, String correo, String dni){
        this.nombre = nombre;
        this.correo = correo;
        this.dni = dni;
        this.asignaturas = new ArrayList<>();
    }

    public void mostrarDatos(){
        System.out.println("nombre = " + nombre);
        System.out.println("correo = " + correo);
        System.out.println("dni = " + dni);
        System.out.println("** Asignaturas matriculadas **");
        /*for ( Asignatura item : asignaturas ) {
            item.mostrarDatos();
        }*/
        asignaturas.forEach(Asignatura::mostrarDatos);
    }



}
