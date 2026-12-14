package semaforos.services;

import semaforos.models.Pedido;

public class PasarelaPago {

    public boolean procesando(Pedido pedido) throws InterruptedException {

        System.out.println(pedido + " Procesando Pago");

        Thread.sleep(2000);

        System.out.println(pedido + " Pago Aprobado");

        return true;
    }

}