package models;

public record ClienteBanco(int id, String nombre) {

    @Override
    public String toString() {
        return "ClienteBanco{" + "nombre='" + nombre + '\'' + ", id=" + id + '}';
    }
}
