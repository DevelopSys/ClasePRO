package model;

public class Alumno {

    private Asignatura as1, as2, as3;

    public Alumno() {
    }

    public Alumno(Asignatura as1, Asignatura as2, Asignatura as3) {
        this.as1 = new Asignatura(as1.getId());
        this.as2 = new Asignatura(as2.getId());
        this.as3 = new Asignatura(as3.getId());
    }

    public Alumno(Long id1, Long id2, Long id3){
        this.as1 = new Asignatura(id1);
        this.as2 = new Asignatura(id2);
        this.as3 = new Asignatura(id3);
    }

    public void mostrarDatos(){
        System.out.printf("Asignatura: %d Nota: %d%n",as1.getId(), getAs1().getNota());
        System.out.printf("Asignatura: %d Nota: %d%n",as2.getId(), getAs2().getNota());
        System.out.printf("Asignatura: %d Nota: %d%n",as3.getId(), getAs3().getNota());
    }

    public Asignatura getAs1() {
        return as1;
    }

    public void setAs1(Asignatura as1) {
        this.as1 = as1;
    }

    public Asignatura getAs2() {
        return as2;
    }

    public void setAs2(Asignatura as2) {
        this.as2 = as2;
    }

    public Asignatura getAs3() {
        return as3;
    }

    public void setAs3(Asignatura as3) {
        this.as3 = as3;
    }
}
