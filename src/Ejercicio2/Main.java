package Ejercicio2;
/*
Disponemos de una clase denominada VariableCompartida que encapsula
el valor de una variable v de tipo int. La clase VariableCompartida
contiene métodos para establecer(método set), obtener(método get)
o incrementar(método inc) el valor de v.
Realizar un programa en Java que cree 2 hebras compartiendo una
instancia de la clase VariableCompartida e incrementen cada una de
ella 10 veces el valor de v. Mostrar desde la hebra del programa principal
el valor final dev.
 */

class VariableCompartida {
    public int v;

    public VariableCompartida(int v) {
        this.v = v;
    }

    public void establecer(int v) {
        this.v = v;
    }

    public int obtener(){
        return this.v;
    }

    public synchronized void incrementar(){
        this.v++;
    }
}
class MiHilo extends Thread {
    private VariableCompartida variableCompartida;

    public MiHilo(VariableCompartida variableCompartida) {
        this.variableCompartida = variableCompartida;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            variableCompartida.incrementar();
            System.out.println("Hilo: "+getId()+" - "+variableCompartida.obtener());
        }
    }
}
public class Main {
    public static void main(String[] args) {
        VariableCompartida variableCompartida = new VariableCompartida(0);

        MiHilo miHilo1 = new MiHilo(variableCompartida);
        MiHilo miHilo2 = new MiHilo(variableCompartida);

        miHilo1.start();
        miHilo2.start();

        try {
            miHilo1.join();
            miHilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("valor final de v: "+variableCompartida.obtener());

    }
}
