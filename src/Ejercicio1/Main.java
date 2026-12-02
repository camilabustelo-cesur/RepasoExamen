package Ejercicio1;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
Realizar un programa en Java con 3 hebras, cada una de las cuales
escribe por pantalla varias veces (valor pasado como parámetro en el
constructor) el carácter que se le indique (también indicado como
parámetro). ¿Se mezclan las letras? Justifica el comportamiento observado.
 */

class MiHilo extends Thread {

    private int contador;
    private char caracter;

    public MiHilo(int contador, char caracter) {
        this.contador = contador;
        this.caracter = caracter;
    }

    public void run() {
        for (int i = 0; i < contador; i++) {
            System.out.println(caracter);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MiHilo h1  = new MiHilo(10, 'A');
        MiHilo h2  = new MiHilo(8, 'B');
        MiHilo h3  = new MiHilo(10, 'C');

        h1.start();
        h2.start();
        h3.start();
    }
}