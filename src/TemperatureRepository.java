import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TemperatureRepository {
    public void salvarDados(double media, int acimaMax, double menor, double maior) {
        String sql = "INSERT INTO relatorio (media, acima_max, menor, maior) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, media);
            stmt.setInt(2, acimaMax);
            stmt.setDouble(3, menor);
            stmt.setDouble(4, maior);
            stmt.executeUpdate();
            System.out.println("Dados salvos no banco de dados com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
}
