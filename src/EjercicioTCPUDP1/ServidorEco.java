package EjercicioTCPUDP1;

import org.w3c.dom.ls.LSOutput;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorEco {
    public static void main(String[] args)  {

        final int PUERTO = 5000;

        try(ServerSocket serverSocket = new ServerSocket(PUERTO)){
            System.out.println("Servidor Iniciado");
        try (
                Socket cliente = serverSocket.accept();
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(cliente.getInputStream())
                ); PrintWriter salida = new PrintWriter(
                        cliente.getOutputStream(), true)){
                    String mensaje;

                    while ((mensaje = entrada.readLine()) != null){
                        if (mensaje.equalsIgnoreCase("FIN")){
                            System.out.println("Servidor Terminado");
                            break;
                        }
                        salida.println(mensaje);
                    }
            }
        } catch (IOException ex){
                    System.err.println(ex.getMessage());

        }

        }

    }


