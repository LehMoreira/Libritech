package fase2.libritech.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.sql.ResultSet;

import fase2.libritech.entities.Emprestimo;
import fase2.libritech.entities.Usuario;

public class EmprestimoDAO {

    private Connection connection;

    public EmprestimoDAO(Connection connection) {
        this.connection = connection;
    }

    public void salvar(Emprestimo emprestimo) throws SQLException {

        String sql = "INSERT INTO emprestimo (id_usuario,id_livro,data_prevista) VALUES (?,?,?)";

        try (PreparedStatement stmt =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, emprestimo.getUsuario().getId());

            stmt.setInt(2, emprestimo.getLivro().getId());

            stmt.setDate(3, Date.valueOf(emprestimo.getDataPrevista()));

            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {

                if(rs.next()) {
                    emprestimo.setId(rs.getInt(1));
                }
            }
        }
    }
    
    public void realizarEmprestimo(Usuario usuario,int idLivro) throws SQLException {

        String sql = "{CALL sp_transacao_emprestimo(?, ?)}";
        
        LocalDate dataPrevista = LocalDate.now().plusDays( usuario.getDiasPrazoEmprestimo());

        try (CallableStatement stmt = connection.prepareCall(sql)) {

            stmt.setInt(1, usuario.getId());
            stmt.setInt(2, idLivro);
            stmt.setDate(3,Date.valueOf(dataPrevista));

            stmt.execute();
        }
    }
    
    public void renovarEmprestimo(int idEmprestimo) throws SQLException {

        String sql = "{CALL sp_renovar_emprestimo(?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {

            stmt.setInt(1, idEmprestimo);

            stmt.execute();
        }
    }
    public void realizarDevolucao(int idEmprestimo) throws SQLException {

        String sql = "{CALL sp_transacao_devolucao(?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {

            stmt.setInt(1, idEmprestimo);

            stmt.execute();
        }
    }
    
    public String listarEmprestimosUsuario(int idUsuario) throws SQLException {

        StringBuilder sb = new StringBuilder();

        String sql = """
                SELECT e.id,
                       l.titulo,
                       e.data_saida,
                       e.data_prevista,
                       e.data_devolucao
                FROM emprestimo e
                JOIN livro l
                    ON e.id_livro = l.id
                WHERE e.id_usuario = ?
                ORDER BY e.data_saida DESC
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    sb.append("Empréstimo: ")
                      .append(rs.getInt("id"))
                      .append("\n");

                    sb.append("Livro: ")
                      .append(rs.getString("titulo"))
                      .append("\n");

                    sb.append("Data Saída: ")
                      .append(rs.getTimestamp("data_saida")
                              .toLocalDateTime())
                      .append("\n");

                    sb.append("Data Prevista: ")
                      .append(rs.getDate("data_prevista")
                              .toLocalDate())
                      .append("\n");

                    if (rs.getTimestamp("data_devolucao") != null) {

                        sb.append("Data Devolução: ")
                          .append(rs.getTimestamp("data_devolucao")
                                  .toLocalDateTime());
                    } else {

                        sb.append("Status: EM ABERTO");
                    }

                    sb.append("\n");
                    sb.append("--------------------------------\n");
                }
            }
        }

        if (sb.isEmpty()) {
            return "Nenhum empréstimo encontrado.";
        }

        return sb.toString();
    }
}