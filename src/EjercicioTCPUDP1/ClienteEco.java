package EjercicioTCPUDP1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteEco {
    public static void main(String[] args) {

        final String HOST = "localhost";
        final int PORT = 5000;

        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader teclado = new BufferedReader(
                     new InputStreamReader(System.in));
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(
                     socket.getOutputStream(),true)
             ){
            System.out.println("Ingrese un mensaje");
            String mensaje = teclado.readLine();

            salida.println(mensaje);

            if (!mensaje.equalsIgnoreCase("FIN")) {
                String respuesta = entrada.readLine();
                System.out.println("Respuesta servidor: " + respuesta);
            }
        } catch (IOException e){
            System.err.println(e.getMessage());
        }



    }
}
