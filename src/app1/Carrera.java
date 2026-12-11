package app1;

public class Carrera {

    public static void main(String[] args) {

        Pista p = new Pista(20);

        // Creamos el corredor A
        Thread corredorA = new Corredor("A", p);

        // Creamos el corredor B
        Thread corredorB = new Corredor("B", p);

        System.out.println("Carrera de hilos");

        // Iniciamos los dos hilos
        corredorA.start();
        corredorB.start();
    }
}