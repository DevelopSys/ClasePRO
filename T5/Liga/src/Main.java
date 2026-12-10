import model.Jugador;
import model.Posicion;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Jugador> jugadores = new ArrayList<>();

        String[] posiciones = new String[]{"delantero", "medio", "defensa", "portero"};
        Jugador jugador1 = new Jugador(123, "N1", 90, 20000, Posicion.defensa);
        Jugador jugador2 = new Jugador(123, "N2", 95, 20000, Posicion.medio);
        Jugador jugador3 = new Jugador(123, "N3", 78, 20000, Posicion.delantero);
        Jugador jugador4 = new Jugador(123, "N4", 91, 20000, Posicion.defensa);
        Jugador jugador5 = new Jugador(123, "N5", 85, 20000, Posicion.delantero);

        Posicion posicionEnum = null;
        String pos = scanner.next();
        switch (pos){
            case "delantero"-> posicionEnum = Posicion.delantero;
            case "medio"-> posicionEnum = Posicion.medio;
            case "defensa"-> posicionEnum = Posicion.defensa;
            case "portero"-> posicionEnum = Posicion.portero;
            default -> posicionEnum = Posicion.defensa;
        }


        jugadores.add(jugador1);
        jugadores.add(jugador2);
        jugadores.add(jugador3);
        jugadores.add(jugador4);
        jugadores.add(jugador5);

        /*
        jugadores.stream()
                .filter(item -> item.getPosicion().equalsIgnoreCase(posiciones[3]))
                .toList().isEmpty();

        jugadores.stream()
                .filter(item -> item.getPosicion().equalsIgnoreCase(posiciones[3]))
                .findAny();

        jugadores.stream().anyMatch(item -> item.getPosicion().equalsIgnoreCase(posiciones[3]));

                // .forEach(Jugador::mostrarDatos);*/

        /*
        jugadores.stream().filter(item-> !item.isEstrella()).forEach(Jugador::mostrarDatos);
        System.out.println(jugadores.stream().mapToInt(Jugador::getCalidad).average().orElse(0));
        System.out.println(jugadores.stream().mapToInt(Jugador::getCalidad).min().orElse(0));
        /*jugadores.sort(new Comparator<Jugador>() {
            @Override
            public int compare(Jugador o1, Jugador o2) {
                if(o1.getCalidad()>o2.getCalidad()){

                }
                return 0;
            }
        });
        jugadores.stream()
                .sorted(Comparator.comparingInt(Jugador::getCalidad))
                .toList().get(jugadores.size()-1).mostrarDatos();
        */

    }
}
