package model;

public class Profesor {

    public void ponerNotas(Alumno alumno) {
        alumno.getAs1().setNota((int) (Math.random() * 10) + 1);
        alumno.getAs2().setNota((int) (Math.random() * 10) + 1);
        alumno.getAs3().setNota((int) (Math.random() * 10) + 1);
    }

    public double calcularMedia(Alumno alumno) {
        return (alumno.getAs1().getNota() +
                alumno.getAs2().getNota() +
                alumno.getAs3().getNota()) / (double)3;
    }
}
