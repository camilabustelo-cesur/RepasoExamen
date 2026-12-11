package EjercicioTCPUDP2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args) {

        final String HOST = "localhost";
        final int PORT = 5002;

        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader teclado = new BufferedReader(
                     new InputStreamReader(System.in));
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     socket.getOutputStream(), true)) {

            System.out.println("Conectado al juego 'Adivina el número'.");
            System.out.println(entrada.readLine());

            String intento;
            while ((intento = teclado.readLine()) != null) {
                salida.println(intento);

                String respuesta = entrada.readLine();
                if (respuesta == null) {
                    System.out.println("El servidor ha cerrado la conexión.");
                    break;
                }
                System.out.println(respuesta);

                if (respuesta.startsWith("CORRECTO")) {
                    System.out.println("¡Enhorabuena!");
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
