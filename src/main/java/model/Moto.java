package model;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String placa, String modelo, String marca, int ano, int cilindradas) {
        super(placa, modelo, marca, ano);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    @Override
    public String detalhes() {
        return "MOTO - Placa: " + placa + ", Modelo: " + modelo +
               ", Marca: " + marca + ", Ano: " + ano +
               ", Cilindradas: " + cilindradas;
    }
}
