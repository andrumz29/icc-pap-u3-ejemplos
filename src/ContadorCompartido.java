public class ContadorCompartido {
    private int value;

    public ContadorCompartido(){
        value = 0;
    }
    
    public  void incrementar(){ //metodo que se ejecuta concurrentemente
        value++;
    }
    public  int getValue(){
        return value;
    }
}