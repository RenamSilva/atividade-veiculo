package model;

public class Carro extends Veiculo {
    private int portas;

    public Carro(String placa, String modelo, String marca, int ano, int portas) {
        super(placa, modelo, marca, ano);
        this.portas = portas;
    }

    public int getPortas() {
        return portas;
    }

    @Override
    public String detalhes() {
        return "CARRO - Placa: " + placa + ", Modelo: " + modelo +
               ", Marca: " + marca + ", Ano: " + ano +
               ", Portas: " + portas;
    }
}
