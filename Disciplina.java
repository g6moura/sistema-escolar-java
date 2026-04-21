package DAO;

import model.Endereco;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Endereco_DAO {

    // Inserir novo endereço
    public void inserir(Endereco endereco) {
        String sql = "INSERT INTO Endereco (Rua, Bairro, CEP) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, endereco.getRua());
            stmt.setString(2, endereco.getBairro());
            stmt.setString(3, endereco.getCep());

            stmt.executeUpdate();
            System.out.println("✅ Endereço salvo com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao salvar endereço: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Listar todos os endereços
    public List<Endereco> listar() {
        List<Endereco> enderecos = new ArrayList<>();
        String sql = "SELECT * FROM Endereco";

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Endereco endereco = new Endereco();
                endereco.setIdEndereco(rs.getInt("ID_Endereco"));
                endereco.setRua(rs.getString("Rua"));
                endereco.setBairro(rs.getString("Bairro"));
                endereco.setCep(rs.getString("CEP"));
                enderecos.add(endereco);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar endereços: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt, rs);
        }

        return enderecos;
    }

    // Atualizar endereço
    public void atualizar(Endereco endereco) {
        String sql = "UPDATE Endereco SET Rua=?, Bairro=?, CEP=? WHERE ID_Endereco=?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, endereco.getRua());
            stmt.setString(2, endereco.getBairro());
            stmt.setString(3, endereco.getCep());
            stmt.setInt(4, endereco.getIdEndereco());

            stmt.executeUpdate();
            System.out.println("✅ Endereço atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar endereço: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }

    // Excluir endereço
    public void excluir(int idEndereco) {
        String sql = "DELETE FROM Endereco WHERE ID_Endereco=?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idEndereco);

            stmt.executeUpdate();
            System.out.println("✅ Endereço removido com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao remover endereço: " + e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }
    }
}
