import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class TemperatureControl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> temperaturas = new ArrayList<>();
        double tempMin, tempMax;

        System.out.print("Informe a temperatura mínima permitida: ");
        tempMin = sc.nextDouble();

        System.out.print("Informe a temperatura máxima permitida: ");
        tempMax = sc.nextDouble();

        System.out.println("\n--- Registro das Temperaturas por 24 horas ---");
        for (int i = 0; i < 24; i++) {
            System.out.print("Temperatura da hora " + (i + 1) + ": ");
            temperaturas.add(sc.nextDouble());
        }

        double soma = 0;
        int acimaMax = 0;
        double menor = Double.MAX_VALUE;
        double maior = -Double.MAX_VALUE;

        for (double t : temperaturas) {
            soma += t;
            if (t > tempMax) acimaMax++;
            if (t < tempMin || t > tempMax)
                System.out.println("⚠ ALERTA: Temperatura fora do padrão -> " + t);
            if (t < menor) menor = t;
            if (t > maior) maior = t;
        }

        double media = soma / temperaturas.size();

        System.out.println("\n===== RELATÓRIO FINAL =====");
        System.out.println("Média das temperaturas: " + media);
        System.out.println("Temperaturas acima do limite máximo: " + acimaMax);
        System.out.println("Menor temperatura: " + menor);
        System.out.println("Maior temperatura: " + maior);

        criarTabelaSeNaoExistir();
        TemperatureRepository repo = new TemperatureRepository();
        repo.salvarDados(media, acimaMax, menor, maior);

        sc.close();
    }

    private static void criarTabelaSeNaoExistir() {
        String sql = "CREATE TABLE IF NOT EXISTS relatorio (id INTEGER PRIMARY KEY AUTOINCREMENT, media REAL, acima_max INTEGER, menor REAL, maior REAL)";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
