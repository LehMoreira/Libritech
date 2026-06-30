package fase2.libritech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RelatorioDAO {

    private Connection connection;

    public RelatorioDAO(Connection connection) {
        this.connection = connection;
    }
    
    public String consultarAcervo() throws SQLException {

        StringBuilder sb = new StringBuilder();

        String sql = "SELECT * FROM vw_acervo_publico";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {

                sb.append("ID: ")
                        .append(rs.getInt("id"))
                        .append("\n");

                sb.append("Título: ")
                        .append(rs.getString("titulo"))
                        .append("\n");

                sb.append("Autor: ")
                        .append(rs.getString("autor"))
                        .append("\n");

                sb.append("----------------------\n");
            }
        }

        return sb.toString();
    }
    public String livrosAtrasados() throws SQLException {

        StringBuilder sb = new StringBuilder();

        String sql = "SELECT * FROM vw_livros_atrasados";

        try (PreparedStatement stmt = connection.prepareStatement(sql);

             ResultSet rs =stmt.executeQuery()) {

            while (rs.next()) {

                sb.append("Empréstimo: ")
                  .append(rs.getInt("id_emprestimo"))
                  .append("\n");

                sb.append("Livro: ")
                  .append(rs.getString("titulo"))
                  .append("\n");

                sb.append("Usuário: ")
                  .append(rs.getString("nome"))
                  .append("\n");

                sb.append("Dias atraso: ")
                  .append(rs.getInt("dias_atraso"))
                  .append("\n\n");
            }
        }

        return sb.toString();
    }
    public String rankingLeitura() throws SQLException {

        StringBuilder sb = new StringBuilder();

        String sql ="SELECT *  FROM vw_ranking_leitura";

        try (PreparedStatement stmt = connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                sb.append(rs.getString("titulo"))
                  .append(" - ")
                  .append(rs.getInt("total_emprestimos"))
                  .append(" empréstimos\n");
            }
        }

        return sb.toString();
    }
    public String dashboardFinanceiro() throws SQLException {

        String sql = "SELECT * FROM vw_dashboard_financeiro";

        try (PreparedStatement stmt = connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {

                return
                    "Multas pagas: "
                    + rs.getInt(
                        "quantidade_multas_pagas")
                    + "\n\nTotal arrecadado: R$ "
                    + rs.getDouble("total_arrecadado");
            }
        }

        return "Sem informações.";
    }
}