package chatAsincrono;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;

/**
 * Hilo encargado de la lectura de datos desde la entrada estándar (teclado)
 * y su posterior envío a través del socket TCP.
 * @author María
 * @version 1.0
 */
public class HiloEnvio extends Thread {
    /** Flujo de salida de datos del socket. */
    private DataOutputStream out;
    /** Scanner para leer la consola del usuario. */
    private Scanner sc = new Scanner(System.in);

    /**
     * Constructor del hilo de envío.
     * @param out El flujo de salida vinculado al socket abierto.
     */
    public HiloEnvio(DataOutputStream out) {
        this.out = out;
    }

    /**
     * Lógica principal del hilo. Lee líneas de texto hasta que el usuario escribe 'salir'.
     */
    @Override
    public void run() {
        try {
            while (true) {
                String mensaje = sc.nextLine();
                out.writeUTF(mensaje);
                if (mensaje.equalsIgnoreCase("salir")) {
                    System.out.println("Cerrando hilo de envío...");
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error al enviar mensaje o conexión cerrada.");
        }
    }
}