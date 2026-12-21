package controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Pedido;
import util.Estado;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Pizzeria {

    private List<Pedido> listaPedidos;
    private double caja;
    private String nombre;
    private Long id = 1L;

    public Pizzeria(String nombre) {
        this.nombre = nombre;
        listaPedidos = new ArrayList<>();
    }

    public void registrarPedido(Pedido pedido) {
        // no puede existir un pedido
        if (pedido.getEstado() == Estado.PENDIENTE && !pedido.getListaPizzas().isEmpty()) {
            pedido.setId(id);
            id++;
            listaPedidos.add(pedido);
            System.out.println("Pedido agregado correctamente");
        } else {
            System.out.println("El pedido no es valido");
        }
    }

    public void entregarPedido(Long id) {
        Pedido pedido = buscarPedido(id);
        if (pedido != null) {
            pedido.setEstado(Estado.ENTREGADO);
            caja += pedido.getPrecio();
            System.out.println("Pedido entregado");
        } else {
            System.out.println("No se ha podido entregar");
        }


    }

    public void cancelarPedido(Long id) {
        Pedido pedido = buscarPedido(id);
        if (pedido != null) {
            pedido.setEstado(Estado.CANCELADO);
            System.out.println("Pedido cancelado");
        } else {
            System.out.println("No se ha podido cancelar");
        }
    }

    public void mostrarResumen(){
        System.out.println("El total de caja es "+caja);
        listaPedidos.forEach(item -> System.out.println(item.mostrarDatos()));
    }

    public void mostrarPendientes(){

        // listaPedidos.forEach(item -> System.out.println(item.mostrarDatos()));
        listaPedidos.stream()
                .filter(item -> item.getEstado() == Estado.PENDIENTE)
                .forEach(data-> System.out.println(data.mostrarDatos()));
    }

    private Pedido buscarPedido(Long id) {
        return listaPedidos.stream()
                .filter(item -> item.getEstado() == Estado.PENDIENTE && item.getId() == id)
                .findAny().orElse(null);
    }
}
