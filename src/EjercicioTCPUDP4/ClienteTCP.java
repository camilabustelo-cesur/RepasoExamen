package EjercicioTCPUDP4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCP {

    private static final String HOST = "localhost";
    private static final int PUERTO = 5100;

    public static void main(String[] args) {

        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)) {

            System.out.println("Conectado al servidor " + HOST + ":" + PUERTO);

            boolean salir = false;
            while (!salir) {
                System.out.println();
                System.out.println("===== MENÚ CONTRASEÑAS =====");
                System.out.println("1. Evaluar contraseña");
                System.out.println("2. Generar contraseña");
                System.out.println("3. Salir");
                System.out.print("Elige una opción: ");
                String opcion = teclado.nextLine().trim();

                String peticion;
                switch (opcion) {
                    case "1":
                        System.out.print("Introduce la contraseña: ");
                        peticion = "EVALUAR " + teclado.nextLine();
                        break;
                    case "2":
                        System.out.print("Introduce la longitud (8-32): ");
                        peticion = "GENERAR " + teclado.nextLine().trim();
                        break;
                    case "3":
                        peticion = "FIN";
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        continue;
                }

                salida.println(peticion);
                String respuesta = entrada.readLine();

                if (respuesta == null) {
                    System.out.println("El servidor ha cerrado la conexión.");
                    break;
                }
                System.out.println("Respuesta del servidor: " + respuesta);
            }

        } catch (ConnectException e) {
            System.err.println("No se pudo conectar. ¿Está arrancado el servidor?");
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }
}
