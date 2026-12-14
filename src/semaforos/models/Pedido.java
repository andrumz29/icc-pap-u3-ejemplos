package semaforos.models;

public class Pedido {
    private int id;
    private String cliente;
    private double total;

    public Pedido(int id, String cliente, double total) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void validar() throws InterruptedException {
        System.out.println(this + " validar datos");
        Thread.sleep(id * 500L);
        System.out.println(this + " -> Validado");
    }
      public void facturar() throws InterruptedException {
        System.out.println(this + " generando factura");
        Thread.sleep(1000);
        System.out.println(this + " -> Factura generada");
    }
    @Override
    public String toString(){
                return " Pedido "+id+" cliente "+cliente;

    }
}
