package entities;

public class Jogo {

    private String nome;
    private String genero;
    private String plataforma;
    private int anoLancamento;
    private double horasJogadas;

    public Jogo(String nome, String genero, String plataforma, int anoLancamento, double horasJogadas) {
        this.nome = nome;
        this.genero = genero;
        this.plataforma = plataforma;
        this.anoLancamento = anoLancamento;
        this.horasJogadas = horasJogadas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public double getHorasJogadas() {
        return horasJogadas;
    }

    public void setHorasJogadas(double horasJogadas) {
        this.horasJogadas = horasJogadas;
    }

    @Override
    public String toString() {
        return "{Jogo: " + nome
                + ", Genero: " + genero
                + ", Plataforma: " + plataforma
                + ", Ano: " + anoLancamento
                + ", Horas jogadas: " + horasJogadas + "}";
    }
}