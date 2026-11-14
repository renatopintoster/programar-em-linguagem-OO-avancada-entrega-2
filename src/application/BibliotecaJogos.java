package application;

import java.util.Scanner;

import entities.FilaCircular;
import entities.Jogo;

public class BibliotecaJogos {

    private static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        
        FilaCircular biblioteca = new FilaCircular(10);
        carregarJogosIniciais(biblioteca);

        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");
            System.out.println();

            switch (opcao) {
                case 1:
                    adicionarJogo(biblioteca);
                    break;
                case 2:
                    String nomeRemover = lerTexto("Nome do jogo a remover: ");
                    Jogo removidoNome = biblioteca.removerPorNome(nomeRemover);
                    if (removidoNome == null) {
                        System.out.println("Jogo nao encontrado.");
                    } else {
                        System.out.println("Removido: " + removidoNome);
                    }
                    break;
                case 3:
                    String nomeBusca = lerTexto("Nome do jogo a buscar: ");
                    Jogo encontrado = biblioteca.buscarPorNome(nomeBusca);
                    if (encontrado == null) {
                        System.out.println("Jogo nao encontrado.");
                    } else {
                        System.out.println(encontrado);
                    }
                    break;
                case 4:
                    System.out.println("=== Jogos da biblioteca ===");
                    biblioteca.listar();
                    break;
                case 5:
                    System.out.println("Total de jogos: " + biblioteca.contar()
                            + " (capacidade: " + biblioteca.getCapacidade() + ")");
                    break;
                case 6:
                    String nomePos = lerTexto("Nome do jogo: ");
                    biblioteca.mostrarPosicao(nomePos);
                    break;
                case 0:
                    System.out.println("Obrigado por usar nosso sistema. Ate logo!");
                    break;
                default:
                    System.out.println("Opçao invalida!");
            }
        } while (opcao != 0);

        teclado.close();
    }

    private static void carregarJogosIniciais(FilaCircular biblioteca) {
        biblioteca.adicionar(new Jogo("The Witcher 3", "RPG", "PC", 2015, 120.5));
        biblioteca.adicionar(new Jogo("Minecraft", "Sandbox", "PC", 2011, 300));
        biblioteca.adicionar(new Jogo("God of War", "Ação", "PS4", 2018, 45));
        biblioteca.adicionar(new Jogo("Hollow Knight", "Metroidvania", "Switch", 2017, 60));
        biblioteca.adicionar(new Jogo("Portal 2", "Puzzle", "PC", 2011, 80));
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("====== BIBLIOTECA DE JOGOS ======");
        System.out.println("1 - Adicionar jogo");
        System.out.println("2 - Remover jogo pelo nome");
        System.out.println("3 - Buscar jogo pelo nome");
        System.out.println("4 - Listar todos os jogos");
        System.out.println("5 - Contar jogos");
        System.out.println("6 - Posicao de um jogo (com anterior e proximo)");
        System.out.println("0 - Sair");
    }

    private static void adicionarJogo(FilaCircular biblioteca) {
        if (biblioteca.estaCheia()) {
            System.out.println("A biblioteca esta cheia! Remova um jogo antes.");
            return;
        }

        String nome = lerTexto("Nome: ");
        if (biblioteca.buscarPorNome(nome) != null) {
            System.out.println("Esse jogo ja esta na biblioteca.");
            return;
        }
        String genero = lerTexto("Genero: ");
        String plataforma = lerTexto("Plataforma: ");
        int ano = lerInteiro("Ano de lancamento: ");
        double horas = lerDouble("Horas jogadas: ");

        Jogo novo = new Jogo(nome, genero, plataforma, ano, horas);
        biblioteca.adicionar(novo);
        System.out.println("Adicionado: " + novo);
    }

    private static String lerTexto(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = teclado.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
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

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número valido.");
            }
        }
    }
}