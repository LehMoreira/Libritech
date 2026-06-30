package fase2.libritech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

import fase2.libritech.entities.Multa;

public class MultaDAO {

    private Connection connection;

    public MultaDAO(Connection connection) {
        this.connection = connection;
    }

    public void salvar(Multa multa)
            throws SQLException {

        String sql = """
                INSERT INTO multas
                (id_emprestimo,valor,pago)
                VALUES (?,?,?)
                """;

        try (PreparedStatement stmt =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(
                    1,
                    multa.getEmprestimo().getId());

            stmt.setDouble(
                    2,
                    multa.getValor());

            stmt.setBoolean(
                    3,
                    multa.isPago());

            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {

                if(rs.next()) {
                    multa.setId(rs.getInt(1));
                }
            }
        }
    }

    public void marcarComoPaga(
            int idMulta)
            throws SQLException {

        String sql =
                "UPDATE multas SET pago = true WHERE id = ?";

        try(PreparedStatement stmt =
                    connection.prepareStatement(sql)) {

            stmt.setInt(1, idMulta);

            stmt.executeUpdate();
        }
    }
}