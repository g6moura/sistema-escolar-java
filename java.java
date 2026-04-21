package DAO;

import model.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    // Inserir novo aluno
    public void inserir(Aluno aluno) {
        String sql = "INSERT INTO Aluno (Nome_Aluno, Serie, Data_Nascimento, ID_Endereco, ID_Professor, ID_Turma) VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, aluno.getNomeAluno());
            stmt.setString(2, aluno.getSerie());
            stmt.setDate(3, new java.sql.Date(aluno.getDataNascimento().getTime()));
            stmt.setInt(4, aluno.getEndereco().getIdEndereco());
            stmt.setInt(5, aluno.getProfessor().getIdProfessor());
            stmt.setInt(6, aluno.getTurma().getIdTurma());

            stmt.executeUpdate();
            System.out.println("✅ Aluno salvo com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao salvar os dados: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Listar todos os alunos
    public List<Aluno> listar() {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM Aluno";

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setIdAluno(rs.getInt("ID_Aluno"));
                aluno.setNomeAluno(rs.getString("Nome_Aluno"));
                aluno.setSerie(rs.getString("Serie"));
                aluno.setDataNascimento(rs.getDate("Data_Nascimento"));
                alunos.add(aluno);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar alunos: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt, rs);
        }

        return alunos;
    }
}
