package controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Alumno;
import model.Asignatura;
import model.Profesor;

import java.util.ArrayList;
import java.util.Optional;

@Setter
@Getter
public class Colegio {

    private ArrayList<Profesor> profesores;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Asignatura> asignaturas;

    public Colegio() {
        this.alumnos = new ArrayList<>();
        this.asignaturas = new ArrayList<>();
        this.asignaturas.add(new Asignatura(1, "FOL"));
        this.asignaturas.add(new Asignatura(2, "IPE"));
        this.profesores = new ArrayList<>();
    }


    public void calificarAlumno(String dniProfe, String dniAlumno) {
        Alumno alumnoEncontrado = estaAlumno(dniAlumno);
        Profesor profesorEncotrado = estaProfesor(dniProfe);

        if(alumnoEncontrado != null && profesorEncotrado != null){
            profesorEncotrado.calificar(alumnoEncontrado);
        }
    }

    public void mostrarAsignaturas() {
        asignaturas.forEach(Asignatura::mostrarDatos);
    }

    public void mostrarAlumnos() {
        if (alumnos.isEmpty()) {
            System.out.println("No cuentas con alumnos");
        } else {
            alumnos.forEach(Alumno::mostrarDatos);
            // System.out.println(alumnos);
            /*for (Alumno item: alumnos) {
                item.mostrarDatos();
            }*/
        }
    }

    public void mostrarProfesor() {
        if (profesores.isEmpty()) {
            System.out.println("No cuentas con profesores");
        } else {
            profesores.forEach(Profesor::mostrarDatos);
            // System.out.println(alumnos);
            /*for (Alumno item: alumnos) {
                item.mostrarDatos();
            }*/
        }
    }

    public void expulsarAlumno(String dni) {
        Alumno alumnoEncontrado = estaAlumno(dni);
        if (alumnoEncontrado != null) {
            // esta en la lista
            alumnos.remove(alumnoEncontrado);
            System.out.println("Alumno expulsado");
        } else {
            System.out.println("Alumno no encontrado");
        }
    }

    public void despedirProfesor(String dni) {
        Profesor profesorEncontrado = estaProfesor(dni);
        if (profesorEncontrado != null) {
            profesores.remove(profesorEncontrado);
            System.out.println("Profesor despedido");
        } else {
            System.out.println("El profesor no esta en el colegio");
        }
    }

    public void registrarAsignatura(Asignatura asignatura) {
        // restriccion de id
        this.asignaturas.add(asignatura);
    }

    public void inscribirAlumno(Alumno alumno) {
        // recorre la lista, a cada uno if por su dni

        if (estaAlumno(alumno.getDni()) == null) {
            System.out.println("Alumno agregado");
            alumno.getAsignaturas().add(new Asignatura(asignaturas.get(0).getId(), asignaturas.get(0).getNombre()));
            alumno.getAsignaturas().add(new Asignatura(asignaturas.get(1).getId(), asignaturas.get(1).getNombre()));

            this.alumnos.add(alumno);
        } else {
            System.out.println("DNI duplicado");
        }
    }

    private Asignatura estaAsignatura(int id) {
        for (Asignatura item : asignaturas) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    public void matricularAsignatura(String dni, int id) {
        Alumno alumno = estaAlumno(dni);
        Asignatura asignaturaEncontrada =  estaAsignatura(id);

        // has encontrado el alumno
        // has encontrado la asignatura
        // el alumno ya tiene esa asignatura
        // TODO buscamos
        if (alumno != null && asignaturaEncontrada != null) {

            Asignatura asignaturaAlumno = new Asignatura(asignaturaEncontrada.getId(), asignaturaEncontrada.getNombre());

            if (alumnoMatriculado(alumno, asignaturaAlumno)) {
                System.out.println("Ya se encuentra en esta asignatura");
            } else {
                alumno.getAsignaturas().add(asignaturaAlumno);
                System.out.println("Matriculado correctamente");
            }
        }
    }

    private boolean alumnoMatriculado(Alumno alumno, Asignatura asignaturaParam) {
        Optional<Asignatura> asignatura =
                alumno.getAsignaturas().stream().filter(item -> item.getId() == asignaturaParam.getId())
                        .findFirst();

        return asignatura.isPresent();
    }

    public void contratarProfesor(Profesor profesor) {
        // recorre la lista, a cada uno if por su dni

        if (estaProfesor(profesor.getDni()) == null) {
            System.out.println("Profesor agregao");
            this.profesores.add(profesor);
        } else {
            System.out.println("DNI duplicado");
        }
    }

    public void mostrarInfoAlumno(String dni) {
        Alumno alumnoEncontrado = estaAlumno(dni);
        if (alumnoEncontrado != null) {
            alumnoEncontrado.mostrarDatos();
        } else {
            System.out.println("no esta este dni en el colegio");
        }
    }

    private Alumno estaAlumno(String dni) {

        for (Alumno item : alumnos) {
            if (item.getDni().equalsIgnoreCase(dni)) {
                return item;
            }
        }

        return null;

    }

    private Profesor estaProfesor(String dni) {

        for (Profesor item : profesores) {
            if (item.getDni().equalsIgnoreCase(dni)) {
                return item;
            }
        }

        return null;

    }

}
