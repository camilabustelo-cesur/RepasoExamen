package Ejercicio3;
/*

Utilizando la clase VariableCompartida de la práctica anterior y una
instancia compartida de dicha clase, realizar un programa en Java donde
disponemos de una hebra que modifica los valores de la instancia de
VariableCompartida desde 0 a 99 utilizando el método set.
Disponemos también de otra hebra, que utilizando el método get debe
mostrar por pantalla todos los cambios que se van produciendo en la
instancia de VariableCompartida (sabiendo que se van a generar 100
valores).
¿Se recogen todos los valores?¿Qué ocurre?
Intenta solucionar los problemas detectados.
 */
class VariableCompartida {
    public int v;
    public boolean disponible = false;

    public VariableCompartida(int v) {
        this.v = v;
    }

    public synchronized void establecer(int v) {
        try {
            while(disponible) {
                wait();
            }
            this.v = v;
            disponible = true;
            notifyAll();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public synchronized int obtener(){

        try {
            while(!disponible) {
                wait();
            }
            disponible = false;
            notifyAll();
            return v;

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void incrementar(){
        this.v++;
    }
}

class HiloSetter extends Thread {
    private VariableCompartida variableCompartida;

    public HiloSetter(VariableCompartida variableCompartida) {
        this.variableCompartida = variableCompartida;
    }

    public void run() {
        for (int i = 0; i < 100; i++) {
            variableCompartida.establecer(i);
        }

    }


}

class HiloGetter extends Thread {
    private VariableCompartida variableCompartida;
    public HiloGetter(VariableCompartida variableCompartida) {
        this.variableCompartida = variableCompartida;
    }
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(variableCompartida.obtener());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        VariableCompartida c1 = new VariableCompartida(0);
        HiloSetter hiloSetter = new HiloSetter(c1);
        HiloGetter hiloGetter = new HiloGetter(c1);

        hiloGetter.start();
        hiloSetter.start();

    }
}
