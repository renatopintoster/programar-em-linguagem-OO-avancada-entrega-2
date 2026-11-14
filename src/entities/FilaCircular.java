package entities;


public class FilaCircular {

    private Jogo[] jogos;
    private int inicio;
    private int fim;
    private int quantidade;

    public FilaCircular(int capacidade) {
        jogos = new Jogo[capacidade];
        inicio = 0;
        fim = 0;
        quantidade = 0;
    }

    public boolean estaVazia() {
        return quantidade == 0;
    }

    public boolean estaCheia() {
        return quantidade == jogos.length;
    }

    public int getCapacidade() {
        return jogos.length;
    }

    private int indiceReal(int posicaoNaFila) {
        return (inicio + posicaoNaFila - 1) % jogos.length;
    }

    public boolean adicionar(Jogo jogo) {
        if (estaCheia()) {
            return false;
        }
        jogos[fim] = jogo;
        fim = (fim + 1) % jogos.length;
        quantidade++;
        return true;
    }

    public Jogo remover() {
        if (estaVazia()) {
            return null;
        }
        Jogo removido = jogos[inicio];
        jogos[inicio] = null;
        inicio = (inicio + 1) % jogos.length;
        quantidade--;
        return removido;
    }

    public Jogo removerPorNome(String nome) {
        Jogo removido = null;
        int total = quantidade;

        for (int i = 0; i < total; i++) {
            Jogo atual = remover();
            if (removido == null && atual.getNome().equalsIgnoreCase(nome)) {
                removido = atual;
            } else {
                adicionar(atual);
            }
        }
        return removido;
    }

    public Jogo buscarPorNome(String nome) {
        for (int pos = 1; pos <= quantidade; pos++) {
            Jogo jogo = jogos[indiceReal(pos)];
            if (jogo.getNome().equalsIgnoreCase(nome)) {
                return jogo;
            }
        }
        return null;
    }

    public int posicaoDe(String nome) {
        for (int pos = 1; pos <= quantidade; pos++) {
            if (jogos[indiceReal(pos)].getNome().equalsIgnoreCase(nome)) {
                return pos;
            }
        }
        return -1;
    }

    public Jogo jogoNaPosicao(int posicao) {
        if (posicao < 1 || posicao > quantidade) {
            return null;
        }
        return jogos[indiceReal(posicao)];
    }

    public void mostrarPosicao(String nome) {
        int pos = posicaoDe(nome);
        if (pos == -1) {
            System.out.println("Jogo \"" + nome + "\" nao encontrado na biblioteca.");
            return;
        }

        Jogo jogo = jogoNaPosicao(pos);
        Jogo aFrente = jogoNaPosicao(pos - 1);
        Jogo depois = jogoNaPosicao(pos + 1);

        System.out.println("Posicao na fila: " + pos + " de " + quantidade
                + " (indice no vetor: " + indiceReal(pos) + ")");
        System.out.println("Jogo encontrado: " + jogo);

        if (aFrente != null) {
            System.out.println("A frente dele : " + aFrente);
        } else {
            System.out.println("A frente dele : nenhum (ele eh o primeiro da fila)");
        }

        if (depois != null) {
            System.out.println("Depois dele   : " + depois);
        } else {
            System.out.println("Depois dele   : nenhum (ele eh o ultimo da fila)");
        }
    }

    public void listar() {
        if (estaVazia()) {
            System.out.println("A biblioteca esta vazia.");
            return;
        }
        for (int pos = 1; pos <= quantidade; pos++) {
            System.out.println(pos + "º - " + jogos[indiceReal(pos)]);
        }
    }

    public int contar() {
        return quantidade;
    }
}