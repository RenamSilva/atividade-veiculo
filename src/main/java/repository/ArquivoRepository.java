package repository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import model.Condutor;
import model.Veiculo;
import model.Carro;
import model.Moto;

public class ArquivoRepository {

    private static final String NOME_ARQUIVO = "dados.txt";

    public static void salvar(List<Condutor> condutores) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Condutor c : condutores) {
                writer.println("C;" + c.getNome() + ";" + c.getCpf());
                for (Veiculo v : c.getVeiculos()) {
                    if (v instanceof Carro) {
                        Carro carro = (Carro) v;
                        writer.println("V;CARRO;" + carro.getPlaca() + ";" + carro.getModelo() + ";" +
                                carro.getMarca() + ";" + carro.getAno() + ";" + carro.getPortas());
                    } else if (v instanceof Moto) {
                        Moto moto = (Moto) v;
                        writer.println("V;MOTO;" + moto.getPlaca() + ";" + moto.getModelo() + ";" +
                                moto.getMarca() + ";" + moto.getAno() + ";" + moto.getCilindradas());
                    }
                }
                writer.println("---");
            }
            System.out.println("Dados salvos em " + NOME_ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public static List<Condutor> carregar() {
        List<Condutor> condutores = new ArrayList<>();
        File arquivo = new File(NOME_ARQUIVO);

        if (!arquivo.exists()) {
            System.out.println("Nenhum arquivo de dados encontrado. Um novo será criado ao salvar.");
            return condutores;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            Condutor atual = null;

            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) {
                    continue;
                }
                if (linha.equals("---")) {
                    atual = null;
                    continue;
                }

                String[] partes = linha.split(";");
                if (partes[0].equals("C")) {
                    String nome = partes[1];
                    String cpf = partes[2];
                    atual = new Condutor(nome, cpf);
                    condutores.add(atual);
                } else if (partes[0].equals("V") && atual != null) {
                    String tipo = partes[1];
                    String placa = partes[2];
                    String modelo = partes[3];
                    String marca = partes[4];
                    int ano = Integer.parseInt(partes[5]);
                    int extra = Integer.parseInt(partes[6]);
                    if ("CARRO".equalsIgnoreCase(tipo)) {
                        atual.adicionarVeiculo(new Carro(placa, modelo, marca, ano, extra));
                    } else if ("MOTO".equalsIgnoreCase(tipo)) {
                        atual.adicionarVeiculo(new Moto(placa, modelo, marca, ano, extra));
                    }
                }
            }

            System.out.println("Dados carregados de " + NOME_ARQUIVO + " (" + condutores.size() + " condutor(es)).");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro de formato numérico no arquivo: " + e.getMessage());
        }

        return condutores;
    }
}
