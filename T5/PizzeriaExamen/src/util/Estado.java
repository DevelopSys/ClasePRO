package util;

public enum Estado {

    PENDIENTE("Pendiente"), CANCELADO("Cancelado"), ENTREGADO("Entregado");

    private String descripcion;

    Estado(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
