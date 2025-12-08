import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    
    public void incluir(Paciente paciente) throws SQLException {
        String sql = "INSERT INTO Paciente (Nome, Idade, Peso, Altura) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, paciente.getNome());
            pstmt.setInt(2, paciente.getIdade());
            pstmt.setFloat(3, paciente.getPeso());
            pstmt.setFloat(4, paciente.getAltura());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Falha ao incluir paciente, nenhuma linha afetada.");
            }

            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    paciente.setId(generatedKeys.getInt(1));
                }
            }

        } catch (SQLException e) {
            
            throw e;
        }
    }

    
    public List<Paciente> pesquisarPorNome(String nome) throws SQLException {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT ID, Nome, Idade, Peso, Altura FROM Paciente WHERE Nome LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + nome + "%");
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("ID");
                    String nomeDB = rs.getString("Nome");
                    int idade = rs.getInt("Idade");
                    float peso = rs.getFloat("Peso");
                    float altura = rs.getFloat("Altura");
                    
                    pacientes.add(new Paciente(id, nomeDB, idade, peso, altura));
                }
            }

        } catch (SQLException e) {
            
            throw e;
        }
        return pacientes;
    }
}

