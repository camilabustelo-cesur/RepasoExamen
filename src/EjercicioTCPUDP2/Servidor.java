package EjercicioTCPUDP2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) {

        final int PUERTO = 5002;
        Random random = new Random();

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor 'Adivina el número' en puerto " + PUERTO);

            while (true) {
                try (Socket cliente = serverSocket.accept();
                     BufferedReader entrada = new BufferedReader(
                             new InputStreamReader(cliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(
                             cliente.getOutputStream(), true)) {

                    int secreto = random.nextInt(100) + 1;
                    int intentos = 0;
                    System.out.println("Nuevo cliente. Número secreto: " + secreto);

                    salida.println("He pensado un número entre 1 y 100. Adivínalo.");

                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        int intento;
                        try {
                            intento = Integer.parseInt(linea.trim());
                        } catch (NumberFormatException e) {
                            salida.println("ERROR");
                            continue;
                        }

                        intentos++;

                        if (secreto > intento) {
                            salida.println("MAYOR");
                        } else if (secreto < intento) {
                            salida.println("MENOR");
                        } else {
                            salida.println("CORRECTO " + intentos);
                            System.out.println("Cliente acertó en " + intentos + " intentos.");
                            break; // se cierra la conexión al salir del try
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Error con el cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
