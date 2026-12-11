package sincronizacion;

public class HiloReserva extends Thread {
    private final Reserva reserva;

    // la dependencia del recurso compartido 
    public HiloReserva(String nombre, Reserva reserva){
        super(nombre);
        this.reserva = reserva;
    
    }
    @Override
    public void run(){
        boolean resultado = reserva.reservar();
        //? si se cumple lo de la iz sigue 
        System.out.println(getName() + " Resultado: " +
            (resultado ? "completado" : "sin completar"));
    }
}
