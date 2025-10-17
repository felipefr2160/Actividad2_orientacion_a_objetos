public abstract class Envio {
    private String codigo;
    private String cliente;
    private double peso;      // en kg
    private double distancia; // en km

    public Envio(String codigo, String cliente, double peso, double distancia) {
        this.codigo    = codigo;
        this.cliente   = cliente;
        this.peso      = peso;
        this.distancia = distancia;
    }

    public String getCodigo()    { return codigo; }
    public String getCliente()   { return cliente; }
    public double getPeso()      { return peso; }
    public double getDistancia() { return distancia; }

    /** Cada subtipo calculará su propia tarifa. */
    public abstract double calcularTarifa();

    @Override
    public String toString() {
        return String.format("%-8s | %-15s | %8.2f kg | %7.2f km | Costo: %.2f",
                getCodigo(), getCliente(), getPeso(), getDistancia(), calcularTarifa());
    }
}

