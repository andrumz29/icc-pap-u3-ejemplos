package sincronizacion;

public class Reserva {

    protected int disponibles;

    public Reserva(int disponibles) {
        this.disponibles = disponibles;
    }

    public boolean reservar() {
        String nombre = Thread.currentThread().getName();

        System.out.println(nombre + " -> solicita una reserva");

        if (disponibles > 0) {
            System.out.println(nombre + " -> encuentra " + disponibles + " plazas");

            // Tiempo de simulación de espera de la reserva
            simularProceso();

            disponibles--;
            System.out.println(nombre + " -> realizó la reserva");

            return true;
        }

        return false;
    }

    public int getDisponibles() {
        return disponibles;
    }

    protected void simularProceso() {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}