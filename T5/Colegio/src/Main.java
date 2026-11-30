import model.Alumno;
import model.Asignatura;
import model.Profesor;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Asignatura programacion = new Asignatura(1L);
        Asignatura sistemas = new Asignatura(2L);
        Asignatura baseDatos = new Asignatura(3L);
        Asignatura lenguaje = new Asignatura(4L);
        Asignatura entornos = new Asignatura(5L);

        Alumno alumno1 = new Alumno(programacion,sistemas,baseDatos);
        Alumno alumno2 = new Alumno(baseDatos,lenguaje,entornos);
        Alumno alumno3 = new Alumno(entornos,programacion,sistemas);

        Profesor profesor = new Profesor();


        profesor.ponerNotas(alumno1);
        System.out.println("Las notas del alumno 1 son");
        alumno1.mostrarDatos();
        profesor.ponerNotas(alumno2);
        System.out.println("Las notas del alumno 2 son");
        alumno2.mostrarDatos();
        profesor.ponerNotas(alumno3);
        System.out.println("Las notas del alumno 3 son");
        alumno3.mostrarDatos();

        scanner.next();

        System.out.println("Las notas del alumno 1 son");
        alumno1.mostrarDatos();

        /*alumno1.getAs1().setNota(7);
        alumno1.getAs2().setNota(3);
        alumno1.getAs3().setNota(9);
        alumno1.mostrarDatos();*/


    }
}
