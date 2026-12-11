public class HiloProceso extends Thread { //al ponerle extends le hacemos como si fuese HiloProceso otro main
    //** este va a ser un nuevo proceso **
    //a este nuevo proceso le llamamos HILO
    //para ello debemos sobreescribir el metodo run()
    private String nombre;

    public HiloProceso(String nombre){
        //super(nombre);
        this.nombre = nombre;
    }

    @Override
    public void run() {
        //en este metodo ponemos todo el codigo de las tareas que queremos que hagan algo
        for(int i = 1; i <= 5; i++){
            System.out.println(nombre + " Mensaje: " + i + 
            "Ejecutando en " + Thread.currentThread().getName()); //currentThread es el hilo actual
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.err.println(e.getMessage()); //imprime rojo en CONSOLA
            } catch (Exception e){
            } finally {
            }
        }
        //super.run();
        //se aplican los 3 principios: atomicidad, visibilidad, orden

    }
}