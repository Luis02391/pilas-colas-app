package estructuras;

import java.util.ArrayList;

public class Pila<T> {

    private final ArrayList<T> elementos;

    public Pila() {
        elementos = new ArrayList<>();
    }

    public void apilar(T elemento) {
        elementos.add(elemento);
    }

    public T desapilar() {
        if (estaVacia()) {
            return null;
        }
        return elementos.removeLast();
    }

    public T cima() {
        if (estaVacia()) {
            return null;
        }
        return elementos.getLast();
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    public void mostrarPila() {
        if (estaVacia()) {
            System.out.println("El historial está vacío.");
        } else {
            System.out.println("Historial de navegación:");
            for (int i = elementos.size() - 1; i >= 0; i--) {
                System.out.println("  " + elementos.get(i));
            }
        }
    }

    public int tamano() {
        return elementos.size();
    }
}
