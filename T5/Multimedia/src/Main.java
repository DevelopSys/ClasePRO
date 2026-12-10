import model.Elemento;

public class Main {

    public static void main(String[] args) {
        Elemento.peso = 5.5;

        Elemento elemento1 = new Elemento("Elemento 1", true);
        // nombre = Elemento1 disponible = true id = 1234 version = 0
        elemento1.mostrarDatos();
        // Elemento.setVersion(5);

        Elemento elemento2 = new Elemento("Elemento 2", false);
        // nombre = Elemento2 disponible = false id = 2345 version = 10
        elemento2.mostrarDatos();

        Elemento elemento3 = Elemento.createElemento("Elemento 3");
        elemento3.mostrarDatos();


        // 5
    }
}
