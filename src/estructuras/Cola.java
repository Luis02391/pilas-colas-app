package estructuras;

import java.util.LinkedList;

public class Cola<T> {

    private final LinkedList<T> elementos;

    public Cola() {
        elementos = new LinkedList<>();
    }

    public void encolar(T elemento) {
        elementos.addLast(elemento);
    }

    public T desencolar() {
        if (estaVacia()) {
            return null;
        }
        return elementos.removeFirst();
    }
    // Ver el primer elemento (peek)
    public T frente() {
        if (estaVacia()) {
            return null;
        }
        return elementos.getFirst();
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("No hay clientes esperando.");
        } else {
            System.out.println("Clientes en espera:");
            for (T elemento : elementos) {
                System.out.println("  " + elemento);
            }
        }
    }

    public int tamano() {
        return elementos.size();
    }
}
