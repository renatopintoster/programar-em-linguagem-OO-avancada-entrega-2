package application;

import java.util.List;
import java.util.Scanner;

import dao.JogoDAO;
import dao.PlataformaDAO;
import db.DatabaseConnection;
import db.DbException;
import entities.Jogo;
import entities.Plataforma;

public class BibliotecaJogos {

    private static final Scanner teclado = new Scanner(System.in);
    private static final PlataformaDAO plataformaDAO = new PlataformaDAO();
    private static final JogoDAO jogoDAO = new JogoDAO();

    public static void main(String[] args) {
        try {
            DatabaseConnection.testarConexao();
            System.out.println("Conexao com o banco de dados estabelecida com sucesso!");
        } catch (DbException e) {
            System.out.println("Falha ao conectar ao banco de dados: " + e.getMessage());
            System.out.println("Verifique o arquivo db.properties e se o servidor MySQL esta ativo.");
            teclado.close();
            return;
        }

        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");
            System.out.println();

            try {
                switch (opcao) {
                    case 1:
                        listarJogos();
                        break;
                    case 2:
                        buscarJogoPorId();
                        break;
                    case 3:
                        adicionarJogo();
                        break;
                    case 4:
                        editarJogo();
                        break;
                    case 5:
                        removerJogo();
                        break;
                    case 0:
                        System.out.println("Obrigado por usar nosso sistema. Ate logo!");
                        break;
                    default:
                        System.out.println("Opcao invalida!");
                }
            } catch (DbException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            }
        } while (opcao != 0);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("====== BIBLIOTECA DE JOGOS ======");
        System.out.println("1  - Listar todos os jogos");
        System.out.println("2  - Buscar jogo por ID");
        System.out.println("3  - Adicionar jogo");
        System.out.println("4  - Editar jogo");
        System.out.println("5  - Remover jogo por ID");
        System.out.println("0  - Sair");
    }

    private static void listarJogos() {
        List<Jogo> jogos = jogoDAO.listarTodos();
        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo cadastrado.");
            return;
        }
        System.out.println("=== Jogos cadastrados (" + jogos.size() + ") ===");
        for (Jogo jogo : jogos) {
            System.out.println(jogo);
        }
    }

    private static void buscarJogoPorId() {
        int id = lerInteiro("ID do jogo: ");
        Jogo jogo = jogoDAO.buscarPorId(id);
        if (jogo == null) {
            System.out.println("Jogo com ID " + id + " nao encontrado.");
        } else {
            System.out.println(jogo);
        }
    }

    private static void adicionarJogo() {
        List<Plataforma> plataformas = plataformaDAO.listarTodos();
        if (plataformas.isEmpty()) {
            System.out.println("Cadastre pelo menos uma plataforma antes de adicionar um jogo.");
            return;
        }

        String nome = lerTexto("Nome: ");
        String genero = lerTexto("Genero: ");
        int ano = lerInteiro("Ano de lancamento: ");
        double horas = lerDouble("Horas jogadas: ");

        System.out.println("Plataformas disponiveis:");
        for (Plataforma p : plataformas) {
            System.out.println("  " + p);
        }
        Plataforma plataforma = selecionarPlataforma();
        if (plataforma == null) {
            return;
        }

        Jogo novo = jogoDAO.inserir(new Jogo(nome, genero, ano, horas, plataforma));
        System.out.println("Jogo adicionado com sucesso: " + novo);
    }

    private static void editarJogo() {
        int id = lerInteiro("ID do jogo a editar: ");
        Jogo existente = jogoDAO.buscarPorId(id);
        if (existente == null) {
            System.out.println("Jogo com ID " + id + " nao encontrado.");
            return;
        }

        System.out.println("Atual: " + existente);
        System.out.println("(Pressione Enter para manter o valor atual)");

        String nome = lerTextoOpcional("Novo nome [" + existente.getNome() + "]: ", existente.getNome());
        String genero = lerTextoOpcional("Novo genero [" + existente.getGenero() + "]: ", existente.getGenero());
        int ano = lerInteiroOpcional(
                "Novo ano de lancamento [" + existente.getAnoLancamento() + "]: ",
                existente.getAnoLancamento());
        double horas = lerDoubleOpcional(
                "Novas horas jogadas [" + existente.getHorasJogadas() + "]: ",
                existente.getHorasJogadas());

        System.out.println("Plataformas disponiveis:");
        for (Plataforma p : plataformaDAO.listarTodos()) {
            System.out.println("  " + p);
        }
        int plataformaIdAtual = existente.getPlataforma().getId();
        int novoPlataformaId = lerInteiroOpcional(
                "Novo ID da plataforma [" + plataformaIdAtual + "]: ",
                plataformaIdAtual);

        Plataforma plataforma = plataformaDAO.buscarPorId(novoPlataformaId);
        if (plataforma == null) {
            System.out.println("Plataforma com ID " + novoPlataformaId + " nao encontrada. Edicao cancelada.");
            return;
        }

        existente.setNome(nome);
        existente.setGenero(genero);
        existente.setAnoLancamento(ano);
        existente.setHorasJogadas(horas);
        existente.setPlataforma(plataforma);

        if (jogoDAO.atualizar(existente)) {
            System.out.println("Jogo atualizado com sucesso: " + existente);
        } else {
            System.out.println("Nao foi possivel atualizar o jogo.");
        }
    }

    private static void removerJogo() {
        int id = lerInteiro("ID do jogo a remover: ");
        if (jogoDAO.deletar(id)) {
            System.out.println("Jogo com ID " + id + " removido com sucesso.");
        } else {
            System.out.println("Jogo com ID " + id + " nao encontrado.");
        }
    }

    private static Plataforma selecionarPlataforma() {
        int plataformaId = lerInteiro("ID da plataforma: ");
        Plataforma plataforma = plataformaDAO.buscarPorId(plataformaId);
        if (plataforma == null) {
            System.out.println("Plataforma com ID " + plataformaId + " nao encontrada.");
        }
        return plataforma;
    }

    private static String lerTexto(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = teclado.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    private static String lerTextoOpcional(String mensagem, String valorAtual) {
        System.out.print(mensagem);
        String texto = teclado.nextLine().trim();
        return texto.isEmpty() ? valorAtual : texto;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static int lerInteiroOpcional(String mensagem, int valorAtual) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine().trim();
            if (texto.isEmpty()) {
                return valorAtual;
            }
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private static double lerDoubleOpcional(String mensagem, double valorAtual) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine().trim();
            if (texto.isEmpty()) {
                return valorAtual;
            }
            try {
                return Double.parseDouble(texto.replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }
}
