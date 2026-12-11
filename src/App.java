
public class App {
    public static void main(String[] args) throws Exception {
        //toda esta linea crea un proceso y se reserva un espacio en la memoria
        //en un BLOQUE en ESPECIFICO se EJECUTARA cualquier cosa
        System.out.println("Inicio: " + Thread.currentThread().getName());
        //runEjemplo1();
        
        runEjemplo4();
    }
/**
 * crear dos hlos procesos paralelos que modifiqueen un recurso compartido 
 */
   /*
private static void runEjemplo3() {
    System.out.println("Ejemplo 3");

    ContadorCompartido contador = new ContadorCompartido();

    Thread hiloA = new HiloIncrementador("Inc A", contador);
    HiloIncrementador hiloB = new HiloIncrementador("Inc B", contador);

    hiloA.start();
    hiloB.start();
}
*/

/*
private static void runEjemplo2() {
    System.out.println("Ejemplo 2");

    HiloProceso procesoA = new HiloProceso("ProcesoA");
    HiloProceso procesoB = new HiloProceso("ProcesoB");

    // Ejecutar dos procesos:
    procesoA.start();
    procesoB.run();

    System.out.println("Continua el hilo principal");
}
*/

/*
private static void runEjemplo1() {
    System.out.println("Ejemplo 1");

    HiloProceso hiloProceso = new HiloProceso("ProcesoA");

    hiloProceso.start();

    System.out.println("Continua el hilo principal");
}
*/

    private static void runEjemplo4() throws InterruptedException {
        System.out.println("Ejemplo 4");
        Thread hilo = new HiloEstados("Hilo ejm");
        System.out.println("Estado del hilo: " + hilo.getState());
        hilo.start();
        System.out.println("Estado del hilo: " + hilo.getState());
        Thread.sleep(500);
        System.out.println("Estado: " + hilo.getState());
          Thread.sleep(5000);
        hilo.join(); //espera a que el hilo termine
        System.out.println("Estado: " + hilo.getState());
       

    }
}