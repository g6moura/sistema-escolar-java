package DAO;

import model.Turma;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Turma_DAO {

    // Inserir nova turma
    public void inserir(Turma turma) {
        String sql = "INSERT INTO Turma (Nome_Turma, Carga_Horaria) VALUES (?, ?)";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, turma.getNomeTurma());
            stmt.setInt(2, turma.getCargaHoraria());

            stmt.executeUpdate();
            System.out.println("✅ Turma salva com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao salvar turma: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Listar todas as turmas
    public List<Turma> listar() {
        List<Turma> turmas = new ArrayList<>();
        String sql = "SELECT * FROM Turma";

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Turma turma = new Turma();
                turma.setIdTurma(rs.getInt("ID_Turma"));
                turma.setNomeTurma(rs.getString("Nome_Turma"));
                turma.setCargaHoraria(rs.getInt("Carga_Horaria"));
                turmas.add(turma);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar turmas: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt, rs);
        }

        return turmas;
    }

    // Atualizar turma
    public void atualizar(Turma turma) {
        String sql = "UPDATE Turma SET Nome_Turma=?, Carga_Horaria=? WHERE ID_Turma=?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, turma.getNomeTurma());
            stmt.setInt(2, turma.getCargaHoraria());
            stmt.setInt(3, turma.getIdTurma());

            stmt.executeUpdate();
            System.out.println("✅ Turma atualizada com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar turma: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Excluir turma
    public void excluir(int idTurma) {
        String sql = "DELETE FROM Turma WHERE ID_Turma=?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idTurma);

            stmt.executeUpdate();
            System.out.println("✅ Turma removida com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao remover turma: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }
}
