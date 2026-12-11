package entities;

public class Jogo {

    private Integer id;
    private String nome;
    private String genero;
    private int anoLancamento;
    private double horasJogadas;
    private Plataforma plataforma;

    public Jogo(Integer id, String nome, String genero, int anoLancamento, double horasJogadas, Plataforma plataforma) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
        this.horasJogadas = horasJogadas;
        this.plataforma = plataforma;
    }

    public Jogo(String nome, String genero, int anoLancamento, double horasJogadas, Plataforma plataforma) {
        this(null, nome, genero, anoLancamento, horasJogadas, plataforma);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Plataforma getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(Plataforma plataforma) {
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        String nomePlataforma = (plataforma != null)
                ? plataforma.getNome() + " (ID " + plataforma.getId() + ")"
                : "N/A";
        return "{ID: " + id
                + ", Jogo: " + nome
                + ", Genero: " + genero
                + ", Plataforma: " + nomePlataforma
                + ", Ano: " + anoLancamento
                + ", Horas jogadas: " + horasJogadas + "}";
    }
}
