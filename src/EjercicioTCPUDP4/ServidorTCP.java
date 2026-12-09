package EjercicioTCPUDP4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorTCP {

    private static final int PUERTO = 5100;
    private static final int LONGITUD_MIN = 8;
    private static final int LONGITUD_MAX = 32;

    private static final String ABECEDARIO_MINUS = "abcdefghijklmnopqrstuvwxyz";
    private static final String ABECEDARIO_MAYUS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMEROS = "0123456789";
    private static final String CARACTERES_ESPECIALES = "!@#$%^&*()-_=+[]{}|;:',.<>?/`~";

    private static final Random aleatorio = new Random();


    public static String evaluar(String password) {
        int minusculas = 0;
        int mayusculas = 0;
        int digitos = 0;
        int especiales = 0;
        int longitud = password.length();

        for (char c : password.toCharArray()) {
            if (ABECEDARIO_MINUS.indexOf(c) != -1) {
                minusculas++;
            } else if (ABECEDARIO_MAYUS.indexOf(c) != -1) {
                mayusculas++;
            } else if (NUMEROS.indexOf(c) != -1) {
                digitos++;
            } else if (CARACTERES_ESPECIALES.indexOf(c) != -1) {
                especiales++;
            }
        }

        boolean tieneTodo = minusculas > 0 && mayusculas > 0 && digitos > 0 && especiales > 0;

        if (longitud >= 8 && tieneTodo) {
            return "FUERTE";
        } else if (longitud >= 6) {
            return "MEDIA";
        } else {
            return "DEBIL";
        }
    }

    public static String generar(int longitud) {
        String caracteres = ABECEDARIO_MINUS + ABECEDARIO_MAYUS + NUMEROS + CARACTERES_ESPECIALES;
        String generada;

        do {
            // StringBuilder nuevo en cada intento: si no, se acumularían los caracteres
            StringBuilder password = new StringBuilder();
            for (int i = 0; i < longitud; i++) {
                int indice = aleatorio.nextInt(caracteres.length());
                password.append(caracteres.charAt(indice));
            }
            generada = password.toString();
        } while (!evaluar(generada).equals("FUERTE"));

        return generada;
    }

    private static String procesarComando(String linea) {
        String[] partes = linea.trim().split(" ", 2);
        String comando = partes[0].toUpperCase();
        String argumento = partes.length > 1 ? partes[1] : "";

        switch (comando) {
            case "EVALUAR":
                return evaluar(argumento);

            case "GENERAR":
                try {
                    int longitud = Integer.parseInt(argumento.trim());
                    if (longitud < LONGITUD_MIN || longitud > LONGITUD_MAX) {
                        return "ERROR_PARAMETRO";
                    }
                    return generar(longitud);
                } catch (NumberFormatException e) {
                    // No es numérico
                    return "ERROR_PARAMETRO";
                }

            default:
                return "ERROR_COMANDO";
        }
    }

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor TCP escuchando en el puerto " + PUERTO);

            while (true) {
                try (Socket cliente = serverSocket.accept();
                     BufferedReader entrada = new BufferedReader(
                             new InputStreamReader(cliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {

                    System.out.println("Cliente conectado: " + cliente.getInetAddress() + ":" + cliente.getPort());

                    String mensaje;
                    while ((mensaje = entrada.readLine()) != null) {
                        System.out.println("Recibido: " + mensaje);

                        if (mensaje.trim().equalsIgnoreCase("FIN")) {
                            salida.println("ADIOS");
                            break;
                        }

                        String respuesta = procesarComando(mensaje);
                        salida.println(respuesta);
                        System.out.println("Enviado: " + respuesta);
                    }

                    System.out.println("Cliente desconectado. Esperando al siguiente...");

                } catch (IOException e) {
                    // Un fallo con un cliente no debe tumbar el servidor
                    System.err.println("Error con el cliente: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}
