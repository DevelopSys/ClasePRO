package model;

import lombok.*;

import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class Pizza {

    private Long id;
    private String nombre;
    private double precio;

    public Pizza(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public Pizza(Long id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String mostrarDatos(){
        return String.format("Nombre: %s, Precio: %.0f%n",nombre, precio);
    }
}
