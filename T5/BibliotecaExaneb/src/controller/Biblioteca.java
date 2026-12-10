package controller;

import model.Libro;
import model.Prestamo;
import model.Socio;

import java.util.ArrayList;

public class Biblioteca {

    private String nombre;
    private ArrayList<Prestamo> prestamos;
    private int recaudacion;
    private ArrayList<Socio> socios;
    private ArrayList<Libro> libros;

    public Biblioteca() {
    }

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        // recaudacion = 0
        this.prestamos = new ArrayList<>();
        this.libros = new ArrayList<>();
        this.socios = new ArrayList<>();

        this.libros.add(new Libro(1, "Autor1", "Libro1"));
        this.libros.add(new Libro(2, "Autor2", "Libro2"));

        this.socios.add(new Socio("1234A", "Socio1", 123));
        this.socios.add(new Socio("1234B", "Socio2", 234));

    }

    public void mostrarPrestamos() {
        prestamos.forEach(Prestamo::mostrarDatos);
    }

    public void registrarPrestamo(String dni, int id){
        Socio socioEncontrado = estaSocio(dni);
        Libro libroEncontrado = estaLibro(id);
        if(socioEncontrado!=null && libroEncontrado!=null){
            boolean activoSocio = prestamoSocioActivo(dni);
            boolean activoLibro = prestamoLibroActivo(id);
            if(!activoLibro && !activoSocio){
                prestamos.add(new Prestamo(socioEncontrado, libroEncontrado,10,15));
            } else {
                System.out.println("No se puede dar el prestamo");
            }
        }
    }

    public void finalizarPrestamo(String dni){
        // Socio socioEncontrado = estaSocio(dni);
        /*this.prestamos.stream()
                .filter(item-> item.getSocio().getDni().equalsIgnoreCase(dni));*/
        for (Prestamo item: prestamos) {
            if(item.isActivo() && item.getSocio().getDni().equalsIgnoreCase(dni)){
                int multa = item.calcularMulta(10);
                System.out.println("La multa aplicada es "+multa);
                recaudacion += multa;
                item.setActivo(false);
            }
        }
    }

    private boolean prestamoLibroActivo(int id){
        return this.prestamos.stream().anyMatch(item -> item.isActivo() &&
                item.getLibro().getId() == id);
    }

    private boolean prestamoSocioActivo(String dni){
        // recorre prestamos
            // socio y dni ==  && esta activo

        return this.prestamos.stream().anyMatch(item->item.isActivo()
                && item.getSocio().getDni().equalsIgnoreCase(dni));
    }

    public void mostrarPrestamosActivos() {
        prestamos.stream().filter(Prestamo::isActivo).forEach(Prestamo::mostrarDatos);

        /*for (Prestamo item: prestamos) {
            if(item.isActivo()){
                item.mostrarDatos();
            }
        }

         */
    }

    public void registrarSocio(Socio socio) {
        Socio encontrado = estaSocio(socio.getDni());
        if (encontrado != null) {
            System.out.println("DNI utilizado");
        } else {
            socios.add(socio);
            System.out.println("Dado de alta correctamente");
        }
    }

    public void resgirarLibro(Libro libro) {
        Libro encontrado = estaLibro(libro.getId());
        if (encontrado != null) {
            System.out.println("ID ya en uso");
        } else {
            libros.add(libro);
            System.out.println("Libro dado de alta correctamente");
        }
    }

    private Libro estaLibro(int id) {

        return libros.stream()
                .filter(item -> item.getId() == id)
                .findFirst().orElse(null);

    }

    private Socio estaSocio(String dni) {
        return this.socios
                .stream()
                .filter(item -> item.getDni().equalsIgnoreCase(dni))
                .findAny().orElse(null);
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(ArrayList<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }

    public int getRecaudacion() {
        return recaudacion;
    }

    public void setRecaudacion(int recaudacion) {
        this.recaudacion = recaudacion;
    }

    public ArrayList<Socio> getSocios() {
        return socios;
    }

    public void setSocios(ArrayList<Socio> socios) {
        this.socios = socios;
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public void setLibros(ArrayList<Libro> libros) {
        this.libros = libros;
    }
}
