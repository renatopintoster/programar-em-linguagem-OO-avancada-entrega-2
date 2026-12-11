package entities;

public class Plataforma {

    private Integer id;
    private String nome;
    private String fabricante;

    public Plataforma(Integer id, String nome, String fabricante) {
        this.id = id;
        this.nome = nome;
        this.fabricante = fabricante;
    }

    public Plataforma(String nome, String fabricante) {
        this(null, nome, fabricante);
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

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    @Override
    public String toString() {
        return "{ID: " + id
                + ", Plataforma: " + nome
                + ", Fabricante: " + fabricante + "}";
    }
}
