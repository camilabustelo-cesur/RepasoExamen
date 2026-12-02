package EjercicioTCPUDP3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.time.LocalDateTime;

public class ServidorMetricasUDP {

    public static void main(String[] args) {

        final int PUERTO = 7070;

        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {

            System.out.println("Iniciando servidor");

            while (true) {

                byte[] buffer = new byte[1024];

                DatagramPacket peticion =
                        new DatagramPacket(buffer, buffer.length);

                socket.receive(peticion);

                String comando = new String(
                        peticion.getData(),
                        0,
                        peticion.getLength()
                ).trim().toUpperCase();

                System.out.println("Petición recibida: " + comando);

                String respuesta;

                switch (comando) {

                    case "TIME":
                        respuesta = LocalDateTime.now().toString();
                        break;

                    case "PING":
                        respuesta = "PONG";
                        break;

                    case "RAM":
                        respuesta =
                                "Memoria libre: "
                                        + Runtime.getRuntime().freeMemory()
                                        + " bytes\n"
                                        + "Memoria instalada: "
                                        + Runtime.getRuntime().totalMemory()
                                        + " bytes";
                        break;

                    default:
                        respuesta = "ERROR: comando inválido";
                }

                byte[] respuestaBytes = respuesta.getBytes();

                DatagramPacket respuestaPacket =
                        new DatagramPacket(
                                respuestaBytes,
                                respuestaBytes.length,
                                peticion.getAddress(),
                                peticion.getPort()
                        );

                socket.send(respuestaPacket);

                System.out.println("Respuesta enviada: " + respuesta);
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}