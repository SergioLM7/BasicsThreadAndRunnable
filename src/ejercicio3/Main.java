package ejercicio3;

public class Main {
    public static void main(String[] args) {
        //Primero creamos una instancia de un Runnable (clase que implementa Runnable)
        MiHilo hilo1 = new MiHilo();
        //Asociamos el Runnable a un Thread (hilo)
        Thread hilo = new Thread(hilo1);
        //Ejecutamos el hilo
        hilo.start();
    }
}
