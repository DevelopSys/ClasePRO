package model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import util.Estado;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

public class Pedido {

    private Long id;
    private Cliente cliente;
    private boolean aDomicilio;
    private List<Pizza> listaPizzas;
    private Estado estado;
    private double precio;

    public Pedido(Cliente cliente, boolean aDomicilio) {
        this.cliente = cliente;
        this.aDomicilio = aDomicilio;
        listaPizzas = new ArrayList<>();
        estado = Estado.PENDIENTE;
    }

    public boolean agregarPizza(Pizza pizza){
        if(estado == Estado.PENDIENTE){
            listaPizzas.add(pizza);
            precio += pizza.getPrecio();
            return true;
        }
        return false;
    }

    public double calcularTotal(){
        // recorres las pizzas y las sumas el precio
        //listaPizzas.stream().mapToDouble(Pizza::getPrecio).sum();
        if(listaPizzas.size()>3){
            precio *=0.90;
        }
        if (aDomicilio){
            precio +=2.50;
        }
        return getPrecio();
    }

    public String mostrarDatos(){

        StringBuilder mensajePizzas = new StringBuilder();
        listaPizzas.forEach(item-> mensajePizzas.append(item.mostrarDatos()));
        /*for (Pizza item: listaPizzas) {
            mensajePizzas += item.mostrarDatos();
        }*/
        return String.format("Cliente: %s%n" +
                "A domicilio %b%n" +
                "Estado: %s%n" +
                "Precio: %.2f%n" +
                "Pizzas: %s%n",
                cliente.mostrarDatos(),estado.getDescripcion(),aDomicilio,precio,
                mensajePizzas.toString());
    }
}
