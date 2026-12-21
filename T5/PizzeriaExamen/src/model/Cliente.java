package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Cliente {

    private String nombre;
    private String direccion;
    private int telefono;

    public String mostrarDatos(){
        return String.format("Nombre: %s, Direccion: %s, Telefono: %d%n",nombre, direccion,telefono);
    }

}
