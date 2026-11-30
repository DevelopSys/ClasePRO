package controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Alumno;
import model.Asignatura;
import model.Profesor;

import java.util.ArrayList;

@Setter
@Getter
public class Colegio {

    private ArrayList<Profesor> profesores;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Asignatura> asignaturas;

    public Colegio() {
        this.alumnos = new ArrayList<>();
        this.asignaturas = new ArrayList<>();
        this.asignaturas.add(new Asignatura(1,"FOL"));
        this.asignaturas.add(new Asignatura(2,"IPE"));
        this.profesores = new ArrayList<>();
    }


    public void mostrarAsignaturas(){
        asignaturas.forEach(Asignatura::mostrarDatos);
    }
    public void mostrarAlumnos(){
        if(alumnos.isEmpty()){
            System.out.println("No cuentas con alumnos");
        } else {
            alumnos.forEach(Alumno::mostrarDatos);
            // System.out.println(alumnos);
            /*for (Alumno item: alumnos) {
                item.mostrarDatos();
            }*/
        }
    }

    public void mostrarProfesor(){
        if(profesores.isEmpty()){
            System.out.println("No cuentas con profesores");
        } else {
            profesores.forEach(Profesor::mostrarDatos);
            // System.out.println(alumnos);
            /*for (Alumno item: alumnos) {
                item.mostrarDatos();
            }*/
        }
    }

    public void registrarAsignatura(Asignatura asignatura){
        // restriccion de id
        this.asignaturas.add(asignatura);
    }
    public void inscribirAlumno(Alumno alumno){
        // recorre la lista, a cada uno if por su dni

        if(estaAlumno(alumno.getDni()) == null){
            System.out.println("Alumno agregado");
            alumno.getAsignaturas().add(asignaturas.get(0));
            alumno.getAsignaturas().add(asignaturas.get(1));
            this.alumnos.add(alumno);
        } else {
            System.out.println("DNI duplicado");
        }
    }

    private Asignatura estaAsignatura(int id){
        for ( Asignatura item: asignaturas ) {
            if(item.getId() == id){
                return item;
            }
        }

        return null;
    }

    public void matricularAsignatura(String dni, int id){
        Alumno alumno = estaAlumno(dni);
        Asignatura asignatura = estaAsignatura(id);

        // has encontrado el alumno
        // has encontrado la asignatura
        // el alumno ya tiene esa asignatura
        // TODO buscamos
        if(alumno != null && asignatura!= null );


    }

    public void contratarProfesor(Profesor profesor){
        // recorre la lista, a cada uno if por su dni

        if(estaProfesor(profesor.getDni()) == null){
            System.out.println("Profesor agregao");
            this.profesores.add(profesor);
        } else {
            System.out.println("DNI duplicado");
        }
    }

    private Alumno estaAlumno(String dni){

        for (Alumno item: alumnos) {
            if(item.getDni().equalsIgnoreCase(dni)){
                return item;
            }
        }

        return null;

    }

    private Profesor estaProfesor(String dni){

        for (Profesor item: profesores) {
            if(item.getDni().equalsIgnoreCase(dni)){
                return item;
            }
        }

        return null;

    }

}
