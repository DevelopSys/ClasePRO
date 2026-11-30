package model;

public class Asignatura {

    private Long id;
    private int nota;

    public Asignatura() {
        // 0
        // 0
    }

    public Asignatura(Long id) {
        this.id = id;
        // 0
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }
}
