import java.util.*;
import model.*;
import repository.ArquivoRepository;

public class App {

    static Scanner sc = new Scanner(System.in);
    static List<Condutor> condutores = new ArrayList<>();

    public static void main(String[] args) {

        // Carregar dados do arquivo, se existir
        condutores = ArquivoRepository.carregar();

        int opc;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 - Cadastrar Condutor");
            System.out.println("2 - Cadastrar Veículo");
            System.out.println("3 - Listar Condutores");
            System.out.println("4 - Salvar em arquivo");
            System.out.println("0 - Salvar e sair");
            System.out.print("Escolha: ");

            while (!sc.hasNextInt()) {
                System.out.println("Digite um número válido.");
                sc.next();
            }
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1 -> cadastrarCondutor();
                case 2 -> cadastrarVeiculo();
                case 3 -> listarCondutores();
                case 4 -> ArquivoRepository.salvar(condutores);
                case 0 -> {
                    ArquivoRepository.salvar(condutores);
                    System.out.println("Dados salvos. Finalizando...");
                }
                default -> System.out.println("Opção inválida!");
            }
        } while (opc != 0);
    }

    private static void cadastrarCondutor() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        Condutor existente = buscarCondutorPorCpf(cpf);
        if (existente != null) {
            System.out.println("Já existe um condutor com esse CPF. Operação cancelada.");
            return;
        }

        condutores.add(new Condutor(nome, cpf));
        System.out.println("Condutor cadastrado com sucesso.");
    }

    private static void cadastrarVeiculo() {
        if (condutores.isEmpty()) {
            System.out.println("Cadastre um condutor primeiro!");
            return;
        }

        System.out.print("CPF do condutor: ");
        String cpf = sc.nextLine();

        Condutor c = buscarCondutorPorCpf(cpf);

        if (c == null) {
            System.out.println("Condutor não encontrado!");
            return;
        }

        System.out.println("1 - Carro | 2 - Moto");
        int tipo;
        try {
            tipo = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Tipo inválido.");
            return;
        }

        System.out.print("Placa: ");
        String placa = sc.nextLine();

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Ano: ");
        int ano;
        try {
            ano = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Ano inválido.");
            return;
        }

        if (tipo == 1) {
            System.out.print("Portas: ");
            int portas;
            try {
                portas = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Número de portas inválido.");
                return;
            }

            c.adicionarVeiculo(new Carro(placa, modelo, marca, ano, portas));
            System.out.println("Carro cadastrado com sucesso.");

        } else if (tipo == 2) {
            System.out.print("Cilindradas: ");
            int cc;
            try {
                cc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Cilindradas inválidas.");
                return;
            }

            c.adicionarVeiculo(new Moto(placa, modelo, marca, ano, cc));
            System.out.println("Moto cadastrada com sucesso.");
        } else {
            System.out.println("Tipo inválido.");
        }
    }

    private static void listarCondutores() {
        if (condutores.isEmpty()) {
            System.out.println("Nenhum condutor cadastrado.");
            return;
        }

        for (Condutor c : condutores) {
            System.out.println("------------------------------");
            System.out.println(c.detalhes());
        }
    }

    private static Condutor buscarCondutorPorCpf(String cpf) {
        for (Condutor c : condutores) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }
}
