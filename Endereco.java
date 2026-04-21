package DAO;

import model.Professor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class professor_dao {

    // Inserir novo professor
    public void inserir(Professor professor) {
        String sql = "INSERT INTO Professor (Nome_Professor, Email, Telefone_Movel) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, professor.getNomeProfessor());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getTelefoneMovel());

            stmt.executeUpdate();
            System.out.println("✅ Professor salvo com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao salvar o professor: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Listar todos os professores
    public List<Professor> listar() {
        List<Professor> professores = new ArrayList<>();
        String sql = "SELECT * FROM Professor";

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Professor professor = new Professor();
                professor.setIdProfessor(rs.getInt("ID_Professor"));
                professor.setNomeProfessor(rs.getString("Nome_Professor"));
                professor.setEmail(rs.getString("Email"));
                professor.setTelefoneMovel(rs.getString("Telefone_Movel"));
                professores.add(professor);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar professores: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt, rs);
        }

        return professores;
    }

    // Atualizar dados do professor
    public void atualizar(Professor professor) {
        String sql = "UPDATE Professor SET Nome_Professor=?, Email=?, Telefone_Movel=? WHERE ID_Professor=?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, professor.getNomeProfessor());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getTelefoneMovel());
            stmt.setInt(4, professor.getIdProfessor());

            stmt.executeUpdate();
            System.out.println("✅ Professor atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar o professor: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Excluir professor
    public void excluir(int idProfessor) {
        String sql = "DELETE FROM Professor WHERE ID_Professor=?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idProfessor);

            stmt.executeUpdate();
            System.out.println("✅ Professor removido com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao remover o professor: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }
}
