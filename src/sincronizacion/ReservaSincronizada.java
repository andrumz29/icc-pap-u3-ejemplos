package sincronizacion;

public class ReservaSincronizada extends Reserva {

    public ReservaSincronizada (int disponibilidad){
        super(disponibilidad);
    }

    @Override
    public  synchronized boolean reservar(){
        //El hilo adquiere automaticamente el monitor this 
        //Ningun ot puede adquirirlo mientras el primero lo usa
        //es decir mientras este metodo este ene ejcutcion
        // se logra adicionando syncronized al metdo
        return super.reservar();

    }

    
    
}
