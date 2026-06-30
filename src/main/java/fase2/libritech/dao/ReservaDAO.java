package fase2.libritech.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fase2.libritech.entities.Reserva;
import fase2.libritech.entities.enums.StatusReserva;

public class ReservaDAO {

    private Connection connection;

    public ReservaDAO(Connection connection) {
        this.connection = connection;
    }

    public void salvar(Reserva reserva) throws SQLException {

        String sql = """
                INSERT INTO reserva
                (id_usuario,id_livro,data_retirada_prevista,status)
                VALUES (?,?,?,?)
                """;

        try (PreparedStatement stmt =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, reserva.getUsuario().getId());
            stmt.setInt(2, reserva.getLivro().getId());
            stmt.setDate(3, Date.valueOf(reserva.getDataRetiradaPrevista()));

            stmt.setString(4, reserva.getStatus());

            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {

                if(rs.next()) {
                    reserva.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Reserva> listarTodas() throws SQLException {

        List<Reserva> reservas = new ArrayList<>();

        String sql = "SELECT * FROM reserva";

        try(PreparedStatement stmt =
                    connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {

                Reserva reserva = new Reserva();

                reserva.setId(rs.getInt("id"));
                
                reserva.setDataReserva(rs.getTimestamp("data_reserva").toLocalDateTime());

                reserva.setDataRetiradaPrevista(rs.getDate("data_retirada_prevista").toLocalDate());

                reserva.setStatus(rs.getString("status"));

                reservas.add(reserva);
            }
        }

        return reservas;
    }

    public void atualizarStatus(int idReserva, StatusReserva status) throws SQLException {

        String sql = "UPDATE reserva SET status = ? WHERE id = ?";

        try(PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, status.name());
            stmt.setInt(2, idReserva);

            stmt.executeUpdate();
        }
    }
}