package chatAsincrono;

import java.io.*;
import java.net.*;

/**
 * Clase principal del Servidor para el Chat Asíncrono.
 * Se encarga de esperar una conexión entrante de un cliente TCP y 
 * lanzar los hilos necesarios para la comunicación bidireccional.
 * * @author María
 * @version 1.0
 */
public class ChatServidor {
    /**
     * Puerto por el que el servidor escuchará las conexiones.
     */
    private static final int PUERTO = 55555;

    /**
     * Método principal que inicia el ServerSocket y gestiona la conexión del cliente.
     */
    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor a la espera en el puerto " + PUERTO + "...");
            
            Socket socket = servidor.accept();
            System.out.println("¡Cliente conectado al chat desde " + socket.getInetAddress() + "!");

            DataInputStream recibir = new DataInputStream(socket.getInputStream());
            DataOutputStream enviar = new DataOutputStream(socket.getOutputStream());

            // Inicio de los hilos de ejecución asíncrona
            new HiloEnvio(enviar).start();
            new HiloRecepcion(recibir).start();

        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}