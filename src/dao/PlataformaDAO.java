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
import entities.Plataforma;

public class PlataformaDAO {

    public List<Plataforma> listarTodos() {
        String sql = "SELECT id, nome, fabricante FROM plataformas ORDER BY id";
        List<Plataforma> plataformas = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                plataformas.add(instanciarPlataforma(rs));
            }
            return plataformas;
        } catch (SQLException e) {
            throw new DbException("Erro ao listar plataformas: " + e.getMessage(), e);
        }
    }

    public Plataforma buscarPorId(int id) {
        String sql = "SELECT id, nome, fabricante FROM plataformas WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return instanciarPlataforma(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DbException("Erro ao buscar plataforma por ID: " + e.getMessage(), e);
        }
    }

    public Plataforma inserir(Plataforma plataforma) {
        String sql = "INSERT INTO plataformas (nome, fabricante) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, plataforma.getNome());
            ps.setString(2, plataforma.getFabricante());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    plataforma.setId(rs.getInt(1));
                }
            }
            return plataforma;
        } catch (SQLException e) {
            throw new DbException("Erro ao inserir plataforma: " + e.getMessage(), e);
        }
    }

    public boolean atualizar(Plataforma plataforma) {
        String sql = "UPDATE plataformas SET nome = ?, fabricante = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, plataforma.getNome());
            ps.setString(2, plataforma.getFabricante());
            ps.setInt(3, plataforma.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DbException("Erro ao atualizar plataforma: " + e.getMessage(), e);
        }
    }

    public boolean deletar(int id) {
        String sql = "DELETE FROM plataformas WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                throw new DbException(
                        "Nao e possivel remover esta plataforma porque existem jogos vinculados a ela.", e);
            }
            throw new DbException("Erro ao remover plataforma: " + e.getMessage(), e);
        }
    }

    private Plataforma instanciarPlataforma(ResultSet rs) throws SQLException {
        return new Plataforma(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("fabricante"));
    }
}
