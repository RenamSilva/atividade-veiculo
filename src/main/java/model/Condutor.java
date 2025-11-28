package model;

import java.util.ArrayList;
import java.util.List;

public class Condutor {
    private String nome;
    private String cpf;
    private List<Veiculo> veiculos = new ArrayList<>();

    public Condutor(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    public String detalhes() {
        StringBuilder sb = new StringBuilder();
        sb.append("Condutor: ").append(nome)
          .append(" | CPF: ").append(cpf)
          .append("\nVeículos:\n");

        for (Veiculo v : veiculos) {
            sb.append(" - ").append(v.detalhes()).append("\n");
        }
        return sb.toString();
    }
}
