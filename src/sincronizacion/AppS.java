
package sincronizacion;

public class AppS {

    public static void main(String[] args) throws Exception {
        //runEjemplo1();
        //runEjemplo2();
        runEjemplo3();
    }

    private static void runEjemplo1() throws InterruptedException {
        System.out.println("E1 -> Sin sincronizacion");

        Reserva reserva = new Reserva(1);

        HiloReserva hiloReserva1 = new HiloReserva("Pepe", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Juan", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        // Join: vuelve al hilo principal después de terminar
        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles: " + reserva.getDisponibles());
    }

    private static void runEjemplo2() throws InterruptedException {
        System.out.println("E1 -> Con sincronizacion");
// uno despues del otro 
        Reserva reserva = new Reserva(1);

        HiloReserva hiloReserva1 = new HiloReserva("Pepe", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Juan", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        // Join: vuelve al hilo principal después de terminar
        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles: " + reserva.getDisponibles());
    }

   
private static void runEjemplo3() throws InterruptedException {

    System.out.println("E1 -> Con sincronizacion especifica");

    // uno despues del otro
    ReservaMonitor reserva = new ReservaMonitor(1);

    HiloReserva hiloReserva1 = new HiloReserva("Pepe", reserva);
    HiloReserva hiloReserva2 = new HiloReserva("Juan", reserva);

    hiloReserva1.start();
    hiloReserva2.start();

    // Join: vuelve al hilo principal despues de terminar
    hiloReserva1.join();
    hiloReserva2.join();

    System.out.println("Plazas disponibles: " + reserva.getDisponibles());

    //paralelismo y luego la concurrencia 
    
}



}
