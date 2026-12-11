
package sincronizacion;

public class ReservaMonitor extends Reserva {

    // capa de sincronizacion y de monitoreo
    // obj privado utilizado para monitoreo
    private final Object monitor;

    public ReservaMonitor(int disponibles) {
        super(disponibles);
        monitor = new Object();
    }

    @Override
    public boolean reservar() {
        // esta linea de codigo no necesita exclusion mutua
        String nombre = Thread.currentThread().getName();
        System.out.println(nombre + "-> solicita una reserva");

        // el primer hilo que llegue va intentar adquirir el monitor
        synchronized (monitor) {
            if (disponibles > 0) {
                System.out.println(nombre + " -> encuentra " + disponibles + " plazas");

                // Tiempo de simulación de espera de la reserva
                simularProceso();

                disponibles--;
                System.out.println(nombre + " -> realizó la reserva");

                return true;
            }

            // fin de la seccion critica
            System.out.println(nombre + " -> no encontro plazas");
            return false;
        }
    }

    @Override
    public int getDisponibles() {
        synchronized (monitor) {
            return disponibles;
        }
    }
}
