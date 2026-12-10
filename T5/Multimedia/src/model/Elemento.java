package model;

public class Elemento {

    private String nombre;
    private boolean disponible;
    private int id;
    private static int version;
    static {
        version = 1;
    }
    public static double peso;
    public static boolean esta;

    public Elemento(String nombre, boolean disponible) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.id = Elemento.getVersion();
        Elemento.setVersion(Elemento.getVersion()+1);
    }

    public Elemento(String nombre) {
        this.nombre = nombre;
        this.disponible = Elemento.esta;
        this.id = Elemento.getVersion();
        Elemento.setVersion(Elemento.getVersion()+1);
    }

    public Elemento(String nombre, boolean disponible, int id) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.id = id;

    }

    public static Elemento createElemento(String nombre){
        // quieres aplicar una logica potente
        // metodo de factoria estatica
        return new Elemento(nombre,false);
    }

    public void mostrarDatos(){
        System.out.println("nombre = " + nombre);
        System.out.println("disponible = " + disponible);
        System.out.println("id = " + id);
        System.out.println("version = " + version);
    }

    public static int getVersion() {
        return version;
    }

    public static void setVersion(int version) {
        Elemento.version = version;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
