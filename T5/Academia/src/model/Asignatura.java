package model;


import lombok.*;

// @Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Asignatura {

    private int id;
    private String nombre;
    private double calificacion;

    public Asignatura(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void mostrarDatos(){
        // %s -> string
        // %d -> number
        // %n -> salto linea
        System.out.printf("ID: %d Nombre: %s Nota: %.2f %n",getId(),getNombre(),getCalificacion());
    }


}
