package aplicaciones;

import estructuras.Cola;
import models.ClienteBanco;

public class GestorColaBanco {

    private final Cola<ClienteBanco> colaClientes;
    private ClienteBanco clienteActual;

    public GestorColaBanco() {
        colaClientes = new Cola<>();
        clienteActual = null;
    }

    public void agregarCliente(int id, String nombre) {
        final ClienteBanco cliente = new ClienteBanco(id, nombre);
        colaClientes.encolar(cliente);
        System.out.println("Cliente agregado: " + cliente);
    }

    public void atenderSiguienteCliente() {
        if (!colaClientes.estaVacia()) {
            clienteActual = colaClientes.desencolar();
            System.out.println("Atendiendo al cliente: " + clienteActual);
        } else {
            clienteActual = null;
            System.out.println("No hay clientes para atender.");
        }
    }

    public void mostrarClienteActual() {
        if (clienteActual != null) {
            System.out.println("Cliente en atención: " + clienteActual);
        } else {
            System.out.println("No se está atendiendo a ningún cliente.");
        }
    }

    public void mostrarColaClientes() {
        colaClientes.mostrarCola();
    }
}
