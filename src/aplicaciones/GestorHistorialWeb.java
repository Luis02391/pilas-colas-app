package aplicaciones;

import estructuras.Pila;
import models.PaginaWeb;

public class GestorHistorialWeb {

    private final Pila<PaginaWeb> historial;

    public GestorHistorialWeb() {
        historial = new Pila<>();
    }

    public void visitarPagina(String url, String titulo) {
        final PaginaWeb pagina = new PaginaWeb(url, titulo);
        historial.apilar(pagina);
        System.out.println("Has visitado: " + pagina);
    }

    public void regresarPagina() {
        final PaginaWeb paginaAnterior = historial.desapilar();
        if (paginaAnterior != null) {
            System.out.println("Regresaste a la página anterior.");
            if (historial.cima() != null) {
                System.out.println("Ahora estás en: " + historial.cima());
            } else {
                System.out.println("El historial está vacío.");
            }
        } else {
            System.out.println("No hay páginas anteriores en el historial.");
        }
    }

    public void mostrarHistorial() {
        historial.mostrarPila();
    }
}
