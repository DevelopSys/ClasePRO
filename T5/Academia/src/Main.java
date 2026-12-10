import controller.Colegio;
import model.Alumno;
import model.Asignatura;
import model.Profesor;


public class Main {

    public static void main(String[] args) {
        Asignatura asignatura1 = new Asignatura(3, "Programacion");
        Asignatura asignatura2 = new Asignatura(4, "Sistemas");
        Asignatura asignatura3 = new Asignatura(5, "Lenguajes");
        // asignatura.mostrarDatos();
        // System.out.println(asignatura);
        Alumno alumno1 = new Alumno("Borja1", "borja1@gmail", "123A");
        Alumno alumno2 = new Alumno("Borja2", "borja2@gmail", "123B");
        // alumno.mostrarDatos();
        Profesor profesor1 = new Profesor("Borja1", "borja@gmail.com", "1234A");
        Profesor profesor2 = new Profesor("Borja2", "borja@gmail.com", "1234B");
        // profesor.mostrarDatos();
        Colegio colegio = new Colegio();
        colegio.inscribirAlumno(alumno1);
        colegio.inscribirAlumno(alumno2);
        colegio.contratarProfesor(profesor1);
        colegio.contratarProfesor(profesor2);
        colegio.registrarAsignatura(asignatura1);
        colegio.registrarAsignatura(asignatura2);
        colegio.registrarAsignatura(asignatura3);
        colegio.matricularAsignatura("123A", 3);
        colegio.matricularAsignatura("123A", 4);
        colegio.matricularAsignatura("123B", 3);
        colegio.matricularAsignatura("123B", 4);
        colegio.matricularAsignatura("123A", 5);

        colegio.calificarAlumno("1234A", "123A");
        colegio.calificarAlumno("1234A", "123B");
        System.out.println("Info del primer alumno");
        colegio.mostrarInfoAlumno("123A");
        System.out.println("Info del segundo alumno");
        colegio.mostrarInfoAlumno("123B");
        System.out.println("Info del primer alumno");
        colegio.mostrarInfoAlumno("123A");
        // colegio.mostrarAlumnos();


    }
}
