package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DatabaseConnection;
import db.DbException;
import entities.Jogo;
import entities.Plataforma;

public class JogoDAO {

    private static final String SELECT_BASE =
            "SELECT j.id, j.nome, j.genero, j.ano_lancamento, j.horas_jogadas, "
                    + "p.id AS plataforma_id, p.nome AS plataforma_nome, p.fabricante AS plataforma_fabricante "
                    + "FROM jogos j "
                    + "INNER JOIN plataformas p ON j.plataforma_id = p.id ";

    public List<Jogo> listarTodos() {
        String sql = SELECT_BASE + "ORDER BY j.id";
        List<Jogo> jogos = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                jogos.add(instanciarJogo(rs));
            }
            return jogos;
        } catch (SQLException e) {
            throw new DbException("Erro ao listar jogos: " + e.getMessage(), e);
        }
    }

    public Jogo buscarPorId(int id) {
        String sql = SELECT_BASE + "WHERE j.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return instanciarJogo(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DbException("Erro ao buscar jogo por ID: " + e.getMessage(), e);
        }
    }

    public Jogo inserir(Jogo jogo) {
        String sql = "INSERT INTO jogos (nome, genero, ano_lancamento, horas_jogadas, plataforma_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, jogo.getNome());
            ps.setString(2, jogo.getGenero());
            ps.setInt(3, jogo.getAnoLancamento());
            ps.setDouble(4, jogo.getHorasJogadas());
            ps.setInt(5, jogo.getPlataforma().getId());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    jogo.setId(rs.getInt(1));
                }
            }
            return jogo;
        } catch (SQLException e) {
            throw new DbException("Erro ao inserir jogo: " + e.getMessage(), e);
        }
    }

    public boolean atualizar(Jogo jogo) {
        String sql = "UPDATE jogos SET nome = ?, genero = ?, ano_lancamento = ?, horas_jogadas = ?, plataforma_id = ? "
                + "WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, jogo.getNome());
            ps.setString(2, jogo.getGenero());
            ps.setInt(3, jogo.getAnoLancamento());
            ps.setDouble(4, jogo.getHorasJogadas());
            ps.setInt(5, jogo.getPlataforma().getId());
            ps.setInt(6, jogo.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DbException("Erro ao atualizar jogo: " + e.getMessage(), e);
        }
    }

    public boolean deletar(int id) {
        String sql = "DELETE FROM jogos WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DbException("Erro ao remover jogo: " + e.getMessage(), e);
        }
    }

    private Jogo instanciarJogo(ResultSet rs) throws SQLException {
        Plataforma plataforma = new Plataforma(
                rs.getInt("plataforma_id"),
                rs.getString("plataforma_nome"),
                rs.getString("plataforma_fabricante"));

        return new Jogo(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("genero"),
                rs.getInt("ano_lancamento"),
                rs.getDouble("horas_jogadas"),
                plataforma);
    }
}
