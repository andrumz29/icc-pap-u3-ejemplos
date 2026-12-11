public class HiloEstados extends Thread {
    
    public HiloEstados(String name){
        super(name);
    }
    @Override 
    public void run(){
        System.out.println("Ejecutando en: " + Thread.currentThread().getName());
        try {
            sleep(3000); //normalmente le hacemos Thread.sleep(), esta clase al ser hija es un thread
            //entonces no hace falta thread solo sleep
            Thread.sleep(3000);
        } catch (Exception e){

        }
    }
    
}