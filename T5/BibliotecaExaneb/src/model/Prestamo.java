package model;

public class Prestamo {

    private Socio socio;
    private Libro libro;
    private int diasPrestamo, diasRetorno;
    private boolean activo;


    public Prestamo() {
    }

    public Prestamo(Socio socio, Libro libro, int diasPrestamo, int diasRetorno) {
        this.socio = socio;
        this.libro = libro;
        this.diasPrestamo = diasPrestamo;
        this.diasRetorno = diasRetorno;
        // activo = false
    }
    public int calcularMulta(double precio){
        int retraso =diasRetorno-diasPrestamo;

        if(retraso <10 && retraso >0){
        // 15-10
            return (int) (precio * (retraso) * ((int)(Math.random()*6)+1));
        } else if(retraso >9) {
            // 15-2
            return (int) (precio * (retraso) * ((int)(Math.random()*10)+11));
        }
        // 5-10
        return 0;

    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public void setDiasPrestamo(int diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }

    public int getDiasRetorno() {
        return diasRetorno;
    }

    public void setDiasRetorno(int diasRetorno) {
        this.diasRetorno = diasRetorno;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }


    public String mostrarDatos() {
        return "Prestamo{" +
                "socio=" + socio.getDni() +
                ", libro=" + libro.getTitulo() +
                ", diasPrestamo=" + diasPrestamo +
                ", diasRetorno=" + diasRetorno +
                ", activo=" + activo +
                '}';
    }
}
