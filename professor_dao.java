package Conexão;
import DAO.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
 
public class Main {
 
    public static void main(String[] args) {
 
        Connection con = ConnectionFactory.getConnection();
        PreparedStatement stmt = null;
 
        // SQL de teste: insere um usuário na tabela "usuario"
        String sql = "INSERT INTO Aluno (Nome_Aluno, Serie,  Data_Nascimento,  ID_Endereco,   ID_Professor) VALUES ('Murilo', '1', '2010-03-24', 'Rua Engenheira Amalia 20')";
 
        try {
            stmt = con.prepareStatement(sql);
            stmt.executeUpdate();
            System.out.println("✅ Dados inseridos com sucesso!");
 
        } catch (SQLException ex) {
            System.out.println("❌ Erro ao salvar os dados: " + ex.toString());
 
        } finally {
            ConnectionFactory.closeConnection (con, stmt);
        }
    }
}

