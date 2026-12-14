package semaforos;

public class HiloPedido extends Thread {
    private final Runnable tarea;
    //tarea seria como un generico porque podria ser una tarea sincrona o asincrona 
    public HiloPedido(String name, Runnable tarea){
        super(name);
        this.tarea = tarea;
    }

    @Override
    public void run(){
        tarea.run();
    }
    
}
