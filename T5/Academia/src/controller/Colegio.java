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
        this.profesores = new ArrayList<>();
    }

}
