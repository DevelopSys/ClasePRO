import controller.Pizzeria;
import model.Cliente;
import model.Pedido;
import model.Pizza;

public class Main {

    public static void main(String[] args) {

        Long id = 1L;
        Pizza margarita = new Pizza(id, "Margarita", 8);
        id++;
        Pizza barbacoa = new Pizza(id, "Barbacoa", 11);
        id++;
        Pizza cuatroQuesos = new Pizza(id, "Quatro quesos", 10);
        Pizza vegetal = new Pizza(id, "Vegetal", 9);
        id++;
        Cliente cliente1 = new Cliente("Borja", "Alcorcon", 12313);
        Cliente cliente2 = new Cliente("Marta", "Madrid", 2345);
        Pedido pedido1 = new Pedido(cliente1, false);
        System.out.println(pedido1.agregarPizza(margarita) ? "Pedido add correcto" : "Fallos");

        Pedido pedido2 = new Pedido(cliente2,true);
        System.out.println(pedido2.agregarPizza(barbacoa) ? "Pedido add correcto" : "Fallos");
        System.out.println(pedido2.agregarPizza(cuatroQuesos) ? "Pedido add correcto" : "Fallos");
        System.out.println(pedido2.agregarPizza(vegetal) ? "Pedido add correcto" : "Fallos");

        Pedido pedido3 = new Pedido(cliente1,true);
        System.out.println(pedido3.agregarPizza(margarita) ? "Pedido add correcto" : "Fallos");
        System.out.println(pedido3.agregarPizza(margarita) ? "Pedido add correcto" : "Fallos");

        Pizzeria pizzeria = new Pizzeria("Ejemplo");
        pizzeria.registrarPedido(pedido1);
        pizzeria.registrarPedido(pedido2);
        pizzeria.registrarPedido(pedido3);

        pizzeria.mostrarPendientes();

        pizzeria.entregarPedido(2L);

        pedido2.agregarPizza(margarita);

        pizzeria.entregarPedido(2L);

        pizzeria.cancelarPedido(3L);

        pizzeria.entregarPedido(99L);

        pizzeria.mostrarPendientes();

        pizzeria.mostrarResumen();





    }
}
