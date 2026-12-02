package EjercicioTCPUDP3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Scanner;

public class ClienteMetricasUDP {
    public static void main(String[] args) {
        final String HOST = "localhost";
        final int PORT = 7070;

        try (
                DatagramSocket socket = new DatagramSocket();
                Scanner teclado = new Scanner(System.in)
        ) {
            socket.setSoTimeout(3000);

            System.out.println("Comando (TIME, RAM, PING): ");
            String comando = teclado.nextLine().trim().toUpperCase();

            if (!comando.equals("TIME")
                    && !comando.equals("RAM")
                    && !comando.equals("PING")) {
                System.out.println("Comando no válido");
                return;
            }

            byte[] datos = comando.getBytes();

            DatagramPacket peticion = new DatagramPacket(
                    datos,
                    datos.length,
                    InetAddress.getByName(HOST),
                    PORT);

            socket.send(peticion);

            System.out.println("Petición enviada: " + comando);

            byte[] buffer = new byte[1024];

            DatagramPacket respuesta =
                    new DatagramPacket(buffer, buffer.length);

            try {
                socket.receive(respuesta);

                String mensaje = new String(
                        respuesta.getData(),
                        0,
                        respuesta.getLength());

                System.out.println("Respuesta recibida: " + mensaje);

            } catch (SocketTimeoutException e) {
                System.out.println(
                        "Error: Paquete UDP perdido o servidor inalcanzable");
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}