package EjercicioTCPUDP4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorTCP {

   private String abecedarioMinus = "abcdefghijklmnopqrstuvwxyz";
    private String abecedarioMayus = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private String numeros = "0123456789";
    private String caracteresEspeciales = "!@#$%^&*()-_=+[]{}|;:',.<>?/`~";
    private int longitudGenerada = new Random().nextInt(25) + 8; // Longitud aleatoria entre 8 y 12

    public String evaluar(String password){

        int minusculas = 0;
        int mayusculas = 0;
        int digitos = 0;
        int especiales = 0;
        int longitud = password.length();

        for (char c : password.toCharArray()) {
            if (abecedarioMinus.indexOf(c) != -1) {
                minusculas++;
            } else if (abecedarioMayus.indexOf(c) != -1) {
                mayusculas++;
            } else if (numeros.indexOf(c) != -1) {
                digitos++;
            } else if (caracteresEspeciales.indexOf(c) != -1) {
                especiales++;
            }
        }

        if (minusculas > 0 && mayusculas > 0 && digitos > 0 && especiales > 0) {

            if (longitud > 8) {
                return ("FUERTE");
            } else {
                return ("MEDIA");
            }
                }
        else {
            return ("DEBIL");
        }
    }

    public String generar(int longitud) {
        String caracteres = abecedarioMinus + abecedarioMayus + numeros + caracteresEspeciales;
        String generada = "";
        StringBuilder password = new StringBuilder();
        boolean valida = false;

        while (valida == false) {
        for (int i = 0; i < longitud; i++) {
            int indice = new Random().nextInt(caracteres.length());
            password.append(caracteres.charAt(indice));
        }

        generada = password.toString();

        if (evaluar(generada).equals("FUERTE")) {
            valida = true;
        }


    }
        return generada;
}


    public static void main(String[] args) {

        final int PUERTO = 5100;


        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor TCP escuchando en el puerto " + PUERTO);

            try {
                Socket cliente = serverSocket.accept();
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(cliente.getInputStream())
                ); PrintWriter salida = new PrintWriter(
                        cliente.getOutputStream(), true)) {
                    String mensaje;

                    while (true) {}
            }




}

        }
    }
}