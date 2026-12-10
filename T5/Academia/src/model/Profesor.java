package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Profesor {

    private String nombre, correo, dni;
    private int salario;

    public Profesor(String nombre, String correo, String dni) {
        this.nombre = nombre;
        this.correo = correo;
        this.dni = dni;
        this.salario = 1000;
    }

    public void mostrarDatos() {
        System.out.println("nombre = " + nombre);
        System.out.println("correo = " + correo);
        System.out.println("dni = " + dni);
        System.out.println("salario = " + salario);
    }

    public void calificar(Alumno alumno) {
        alumno.getAsignaturas().forEach(item -> {
            double nota = (Math.random() * 9) + 1;
            item.setCalificacion(nota);
            salario = nota<5 ? salario+ 100 : salario;
        });
    }
}
