package models;

public record PaginaWeb(String url, String titulo) {

    @Override
    public String toString() {
        return "PaginaWeb{" + "url='" + url + '\'' + ", titulo='" + titulo + '\'' + '}';
    }

}
