package chatAsincrono;

import java.io.*;
import java.net.*;

/**
 * Clase principal del Cliente para el Chat Asíncrono.
 * Se conecta a un servidor remoto mediante una IP y puerto específicos
 * para iniciar el intercambio de mensajes mediante hilos.
 * * @author María
 * @version 1.0
 * @see ChatServidor
 */
public class ChatCliente {
    /**
     * Punto de entrada del programa cliente.
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        String host = "192.168.1.16"; // IP del servidor
        int puerto = 55555;

        try {
            Socket socket = new Socket(host, puerto);
            System.out.println("Conectado con éxito al servidor de Chat.");

            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Lanza los hilos para enviar y recibir de forma simultánea
            new HiloEnvio(out).start();
            new HiloRecepcion(in).start();

        } catch (IOException e) {
            System.err.println("Error: No se pudo conectar al servidor en " + host);
        }
    }
}