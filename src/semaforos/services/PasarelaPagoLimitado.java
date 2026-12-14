package semaforos.services;

import java.util.concurrent.Semaphore;
import semaforos.models.Pedido;

public class PasarelaPagoLimitado extends PasarelaPago {

    private final Semaphore semaforo;

    public PasarelaPagoLimitado(int capacidad) {
        semaforo = new Semaphore(capacidad);
    }

    @Override
    public boolean procesando(Pedido pedido) throws InterruptedException {

        System.out.println(pedido + " -> Solicita permiso");

        semaforo.acquire();

        try {
            System.out.println(pedido + " -> Permiso Adquirido");

            return super.procesando(pedido);

        } finally {
            // Devolver el recurso
            semaforo.release();

            System.out.println(" -> Permiso Devuelto");
        }
    }

    public int getPermisosDisponibles(){
        return semaforo.availablePermits();
    }
}