import controller.Colegio;
import model.Alumno;
import model.Asignatura;
import model.Profesor;


public class Main {

    public static void main(String[] args) {
        Asignatura asignatura1 = new Asignatura(3,"Programacion");
        Asignatura asignatura2 = new Asignatura(4,"Sistemas");
        // asignatura.mostrarDatos();
        // System.out.println(asignatura);
        Alumno alumno1 = new Alumno("Borja1","borja1@gmail","123A");
        Alumno alumno2 = new Alumno("Borja2","borja2@gmail","123B");
        // alumno.mostrarDatos();
        Profesor profesor1 = new Profesor("Borja1","borja@gmail.com","1234A");
        Profesor profesor2 = new Profesor("Borja2","borja@gmail.com","1234B");
        // profesor.mostrarDatos();
        Colegio colegio = new Colegio();
        colegio.inscribirAlumno(alumno1);
        colegio.inscribirAlumno(alumno2);
        colegio.contratarProfesor(profesor1);
        colegio.contratarProfesor(profesor2);
        colegio.registrarAsignatura(asignatura1);
        colegio.registrarAsignatura(asignatura2);
        colegio.mostrarAsignaturas();
        // colegio.mostrarAlumnos();




    }
}
