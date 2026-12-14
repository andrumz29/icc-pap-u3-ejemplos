package semaforos;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import semaforos.models.Pedido;
import semaforos.services.PasarelaPago;
import semaforos.services.PasarelaPagoLimitado;

public class AppSemaforos {

    /**
     * GARANTIZAR EL ACCESO ÚNICO PARA QUE un hilo pueda usar una sección crítica
     * en un momento determinado, limitando la cantidad de hilos que puedan
     * acceder a la sección crítica.
     *
     * Coordinar varios hilos para que comiencen de manera simultánea.
     * Sería con concurrencia y paralelismo al mismo tiempo.
     *
     * Actualizar componentes mediante operaciones atómicas
     * y combinar varios mecanismos de sincronización.
     *
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {

        Pedido[] pedidos = new Pedido[] {
                new Pedido(1, "Ana ", 120.00),
                new Pedido(2, "Carlos ", 85.50),
                new Pedido(3, "Maria ", 210.00),
                new Pedido(4, "Pedro ", 45.00)
        };

        //runEjemplo2(pedidos);
        runEjemplo3(pedidos);
    }
    // un negocio recibe cuatro pedidos simultaneamente todos intentan usar la misma
    // pasarela de pagos aunque el negocio tiene contratado la pasarela solo para
    // dos ventas
    // concurrentes

    public static void runEjemplo1(Pedido[] pedidos) throws InterruptedException {

        System.out.println("Ejemplo 1 - Sin restricciones");

        PasarelaPago pago = new PasarelaPago();
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {

            Pedido p = pedidos[i];

            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {
                    pago.procesando(p);
                } catch (Exception e) {
                    // Manejo de interrupciones
                    Thread.currentThread().interrupt();
                }
            });
        }

        initAll(hilos);
        joinAll(hilos);

        System.out.println("E1 Finalizado");
    }

    private static void initAll(Thread[] hilos) {

        for (Thread thread : hilos) {
            thread.start();
        }
    }

    private static void joinAll(Thread[] hilos) throws InterruptedException {

        for (Thread thread : hilos) {
            thread.join();
        }
    }

    public static void runEjemplo2(Pedido[] pedidos) throws InterruptedException {

        System.out.println("Ejemplo 2 - Con restricciones");

        PasarelaPagoLimitado pago = new PasarelaPagoLimitado(2);
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {

            Pedido p = pedidos[i];

            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {
                    pago.procesando(p);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        initAll(hilos);
        joinAll(hilos);

        System.out.println("E2 Finalizado");
    }

    public static void runEjemplo3(Pedido[] pedidos) throws InterruptedException {

        System.out.println("\n\n Ejemplo 3 - Con ciclos de barrera");

        PasarelaPago pasarela = new PasarelaPago();
        CyclicBarrier barrier = new CyclicBarrier(pedidos.length);
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {

            Pedido p = pedidos[i];

            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {

                    // Fase 1: Validar cada pedido
                    p.validar();

                    System.out.println(p + " -> Esperando lote");

                    // Esperar a que todos estén validados
                    barrier.await(1, TimeUnit.SECONDS);

                    // Fase 2: Procesar pago
                    pasarela.procesando(p);

                } catch (BrokenBarrierException | TimeoutException e) {
                    System.out.println(p + " -> Lote cancelado");

                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        initAll(hilos);
        joinAll(hilos);

        System.out.println("E3 Finalizado");
    }
}