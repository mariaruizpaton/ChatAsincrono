package chatAsincrono;

import java.io.DataInputStream;
import java.io.IOException;

/**
 * Hilo encargado de la recepción de mensajes desde el socket.
 * Permanece en escucha activa y muestra los mensajes recibidos por pantalla.
 * @author María
 * @version 1.0
 */
public class HiloRecepcion extends Thread {
    /** Flujo de entrada de datos del socket. */
    private DataInputStream in;

    /**
     * Constructor del hilo de recepción.
     * @param in El flujo de entrada vinculado al socket abierto.
     */
    public HiloRecepcion(DataInputStream in) {
        this.in = in;
    }

    /**
     * Lógica principal del hilo. Espera paquetes de datos entrantes de forma indefinida.
     */
    @Override
    public void run() {
        try {
            while (true) {
                String mensaje = in.readUTF();
                System.out.println("\n[OTRO]: " + mensaje);
                System.out.print("Tú: "); // Mejora visual para la consola
            }
        } catch (IOException e) {
            System.out.println("\nEl otro usuario se ha desconectado. Finalizando recepción.");
        }
    }
}