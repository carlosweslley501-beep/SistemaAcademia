
package br.edu.poo.m0032;

import br.edu.poo.m0032.dao.AlunoDAO;
import br.edu.poo.m0032.dao.AvaliacaoFisicaDAO;
import br.edu.poo.m0032.model.Aluno;
import br.edu.poo.m0032.model.AvaliacaoFisica;
import br.edu.poo.m0032.service.ViaCepservice;

import com.google.gson.JsonObject;

import java.time.LocalDate;
import java.util.Scanner;

public class MenuPrincipal {

    private static final Scanner scanner = new Scanner(System.in);

    private static final AlunoDAO alunoDAO = new AlunoDAO();
    private static final AvaliacaoFisicaDAO avaliacaoDAO =
            new AvaliacaoFisicaDAO();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n================================");
            System.out.println(" SISTEMA DE GERENCIAMENTO");
            System.out.println("          DE ACADEMIA");
            System.out.println("================================");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Buscar aluno por ID");
            System.out.println("4 - Atualizar aluno");
            System.out.println("5 - Excluir aluno");
            System.out.println("6 - Cadastrar avaliação física");
            System.out.println("7 - Listar avaliações físicas");
            System.out.println("8 - Buscar avaliação por ID");
            System.out.println("9 - Atualizar avaliação");
            System.out.println("10 - Excluir avaliação");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1 -> cadastrarAluno();
                    case 2 -> listarAlunos();
                    case 3 -> buscarAluno();
                    case 4 -> atualizarAluno();
                    case 5 -> excluirAluno();
                    case 6 -> cadastrarAvaliacao();
                    case 7 -> listarAvaliacoes();
                    case 8 -> buscarAvaliacao();
                    case 9 -> atualizarAvaliacao();
                    case 10 -> excluirAvaliacao();
                    case 0 -> System.out.println("Sistema encerrado!");
                    default -> System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                opcao = -1;
                System.out.println("Digite uma opção numérica válida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarAluno() {

        System.out.println("\n--- CADASTRO DE ALUNO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("Erro: o nome não pode ficar vazio!");
            return;
        }

        System.out.print("CPF: ");
        String cpf = scanner.nextLine().replaceAll("[^0-9]", "");

        if (!cpf.matches("\\d{11}") || cpf.matches("(\\d)\\1{10}")) {
            System.out.println("Erro: informe um CPF válido com 11 números!");
            return;
        }

        System.out.print("E-mail: ");
        String email = scanner.nextLine().trim();

        if (!email.matches("^[\\w.+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            System.out.println("Erro: informe um e-mail válido!");
            return;
        }

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine().trim();

        if (telefone.isEmpty()) {
            System.out.println("Erro: o telefone não pode ficar vazio!");
            return;
        }

        System.out.print("CEP: ");
        String cep = scanner.nextLine().replaceAll("[^0-9]", "");

        if (!cep.matches("\\d{8}")) {
            System.out.println("Erro: o CEP deve conter 8 números!");
            return;
        }

        JsonObject endereco = ViaCepservice.buscarEndereco(cep);

        if (endereco == null) {
            System.out.println("CEP não encontrado ou serviço indisponível!");
            return;
        }

        String rua = endereco.get("logradouro").getAsString();
        String bairro = endereco.get("bairro").getAsString();
        String cidade = endereco.get("localidade").getAsString();
        String estado = endereco.get("uf").getAsString();

        Aluno aluno = new Aluno(
                null, nome, cpf, email, telefone,
                cep, rua, bairro, cidade, estado
        );

        alunoDAO.cadastrar(aluno);

        System.out.println("Cadastro enviado!");
    }

    private static void listarAlunos() {

        System.out.println("\n--- LISTA DE ALUNOS ---");

        for (Aluno aluno : alunoDAO.listarTodos()) {
            mostrarAluno(aluno);
        }
    }

    private static void buscarAluno() {

        Long id = lerId("Digite o ID do aluno: ");

        if (id == null) return;

        Aluno aluno = alunoDAO.buscarPorId(id);

        if (aluno != null) {
            mostrarAluno(aluno);
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private static void atualizarAluno() {

        Long id = lerId("ID do aluno: ");

        if (id == null) return;

        Aluno aluno = alunoDAO.buscarPorId(id);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        System.out.print("Novo nome: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("Nome inválido!");
            return;
        }

        System.out.print("Novo CPF: ");
        String cpf = scanner.nextLine().replaceAll("[^0-9]", "");

        if (!cpf.matches("\\d{11}") || cpf.matches("(\\d)\\1{10}")) {
            System.out.println("CPF inválido!");
            return;
        }

        System.out.print("Novo e-mail: ");
        String email = scanner.nextLine().trim();

        if (!email.matches("^[\\w.+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            System.out.println("E-mail inválido!");
            return;
        }

        System.out.print("Novo telefone: ");
        String telefone = scanner.nextLine().trim();

        if (telefone.isEmpty()) {
            System.out.println("Telefone inválido!");
            return;
        }

        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setEmail(email);
        aluno.setTelefone(telefone);

        alunoDAO.atualizar(aluno);

        System.out.println("Atualização enviada!");
    }

    private static void excluirAluno() {

        Long id = lerId("ID do aluno que deseja excluir: ");

        if (id == null) return;

        Aluno aluno = alunoDAO.buscarPorId(id);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        System.out.print("Confirma a exclusão do aluno? (S/N): ");
        String confirmacao = scanner.nextLine();

        if (confirmacao.equalsIgnoreCase("S")) {
            alunoDAO.excluir(id);
            System.out.println("Solicitação de exclusão enviada!");
        } else {
            System.out.println("Exclusão cancelada!");
        }
    }

    private static void cadastrarAvaliacao() {

        System.out.println("\n--- CADASTRAR AVALIAÇÃO FÍSICA ---");

        Long alunoId = lerId("ID do aluno: ");

        if (alunoId == null) return;

        Aluno aluno = alunoDAO.buscarPorId(alunoId);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        Double peso = lerNumero("Peso em kg: ");

        if (peso == null || peso <= 0) {
            System.out.println("Peso deve ser maior que zero!");
            return;
        }

        Double altura = lerNumero("Altura em metros: ");

        if (altura == null || altura <= 0 || altura > 3) {
            System.out.println("Altura inválida!");
            return;
        }

        double imc = peso / (altura * altura);

        System.out.print("Observações: ");
        String observacoes = scanner.nextLine();

        AvaliacaoFisica avaliacao = new AvaliacaoFisica(
                null,
                peso,
                altura,
                imc,
                LocalDate.now(),
                observacoes,
                aluno
        );

        avaliacaoDAO.cadastrar(avaliacao);

        System.out.printf("IMC calculado: %.2f%n", imc);
        System.out.println("Avaliação enviada!");
    }

    private static void listarAvaliacoes() {

        System.out.println("\n--- AVALIAÇÕES FÍSICAS ---");

        for (AvaliacaoFisica avaliacao : avaliacaoDAO.listarTodas()) {
            mostrarAvaliacao(avaliacao);
        }
    }

    private static void buscarAvaliacao() {

        Long id = lerId("ID da avaliação: ");

        if (id == null) return;

        AvaliacaoFisica avaliacao = avaliacaoDAO.buscarPorId(id);

        if (avaliacao != null) {
            mostrarAvaliacao(avaliacao);
        } else {
            System.out.println("Avaliação não encontrada!");
        }
    }

    private static void atualizarAvaliacao() {

        Long id = lerId("ID da avaliação: ");

        if (id == null) return;

        AvaliacaoFisica avaliacao = avaliacaoDAO.buscarPorId(id);

        if (avaliacao == null) {
            System.out.println("Avaliação não encontrada!");
            return;
        }

        Double peso = lerNumero("Novo peso: ");

        if (peso == null || peso <= 0) {
            System.out.println("Peso inválido!");
            return;
        }

        Double altura = lerNumero("Nova altura: ");

        if (altura == null || altura <= 0 || altura > 3) {
            System.out.println("Altura inválida!");
            return;
        }

        double imc = peso / (altura * altura);

        System.out.print("Novas observações: ");
        String observacoes = scanner.nextLine();

        avaliacao.setPeso(peso);
        avaliacao.setAltura(altura);
        avaliacao.setImc(imc);
        avaliacao.setObservacoes(observacoes);

        avaliacaoDAO.atualizar(avaliacao);

        System.out.printf("Novo IMC: %.2f%n", imc);
        System.out.println("Atualização enviada!");
    }

    private static void excluirAvaliacao() {

        Long id = lerId("ID da avaliação: ");

        if (id == null) return;

        AvaliacaoFisica avaliacao = avaliacaoDAO.buscarPorId(id);

        if (avaliacao == null) {
            System.out.println("Avaliação não encontrada!");
            return;
        }

        System.out.print("Confirma a exclusão? (S/N): ");
        String confirmacao = scanner.nextLine();

        if (confirmacao.equalsIgnoreCase("S")) {
            avaliacaoDAO.excluir(id);
            System.out.println("Solicitação de exclusão enviada!");
        } else {
            System.out.println("Exclusão cancelada!");
        }
    }

    private static Long lerId(String mensagem) {

        System.out.print(mensagem);

        try {
            long id = Long.parseLong(scanner.nextLine());

            if (id <= 0) {
                System.out.println("O ID deve ser maior que zero!");
                return null;
            }

            return id;

        } catch (NumberFormatException e) {
            System.out.println("ID inválido!");
            return null;
        }
    }

    private static Double lerNumero(String mensagem) {

        System.out.print(mensagem);

        try {
            return Double.parseDouble(
                    scanner.nextLine().replace(",", ".")
            );
        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido!");
            return null;
        }
    }

    private static void mostrarAluno(Aluno aluno) {

        System.out.println("\n----------------------------");
        System.out.println("ID: " + aluno.getId());
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("CPF: " + aluno.getCpf());
        System.out.println("E-mail: " + aluno.getEmail());
        System.out.println("Telefone: " + aluno.getTelefone());
        System.out.println("CEP: " + aluno.getCep());
        System.out.println("Rua: " + aluno.getRua());
        System.out.println("Bairro: " + aluno.getBairro());
        System.out.println("Cidade: " + aluno.getCidade());
        System.out.println("Estado: " + aluno.getEstado());
        System.out.println("----------------------------");
    }

    private static void mostrarAvaliacao(AvaliacaoFisica avaliacao) {

        System.out.println("\n----------------------------");
        System.out.println("ID: " + avaliacao.getId());
        System.out.println("Aluno: " + avaliacao.getAluno().getNome());
        System.out.println("Peso: " + avaliacao.getPeso() + " kg");
        System.out.println("Altura: " + avaliacao.getAltura() + " m");
        System.out.printf("IMC: %.2f%n", avaliacao.getImc());
        System.out.println("Data: " + avaliacao.getDataAvaliacao());
        System.out.println("Observações: " + avaliacao.getObservacoes());
        System.out.println("----------------------------");
    }
}
