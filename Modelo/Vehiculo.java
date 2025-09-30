package Modelo;

public class Vehiculo {
    private int id;
    private String marca;
    private String linea;
    private int modelo;
    private long valorComercial;

    public Vehiculo(int id, String marca, String linea, int modelo, long valorComercial) {
        this.id = id;
        this.marca = marca;
        this.linea = linea;
        this.modelo = modelo;
        this.valorComercial = valorComercial;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getLinea() { return linea; }
    public int getModelo() { return modelo; }
    public double getValorComercial() { return valorComercial; }

    @Override
    public String toString() {
        return "ID: " + id + " | Marca: " + marca +
                " | Línea: " + linea +
                " | Modelo: " + modelo +
                " | Valor: $" + valorComercial;
    }
}
