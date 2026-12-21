import model.Coche;
import model.Moto;
import model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        //  Vehiculo vehiculo = new Vehiculo("asdasd","asdasd",123123);

        Coche coche1 = new Coche("Opel", "Corsa",123,4,100,2000);
        Coche coche2 = new Coche("Opel", "Corsa",5,200,2000);
        // marca = null modelo = null cv = 0 par = 0 nPuerto = 0 maletero =0

        Moto moto1 = new Moto("Moto 1", "Modelo 1",true,"Competicion");
        Moto moto2 = new Moto("Moto 2", "Modelo 2",false,"Normal");
        moto2.setCv(400);

        List<Vehiculo> lista = new ArrayList<>();
        lista.add(coche1);
        lista.add(coche2);
        lista.add(moto1);
        lista.add(moto2);

        for ( Vehiculo vehiculo : lista ) {
            vehiculo.mostrarDatos();

            if(vehiculo instanceof Coche){
                ((Coche) vehiculo).acelerar();
            } else if (vehiculo instanceof Moto) {
                ((Moto) vehiculo).realizarCaballito();
            }
        }









    }
}
