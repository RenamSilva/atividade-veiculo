package model;

public abstract class Veiculo {
    protected String placa;
    protected String modelo;
    protected String marca;
    protected int ano;

    public Veiculo(String placa, String modelo, String marca, int ano) {
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public int getAno() { return ano; }

    public abstract String detalhes();
}
