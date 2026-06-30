package fase2.libritech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fase2.libritech.entities.Livro;
import fase2.libritech.entities.enums.StatusLivro;

public class LivroDAO {
	private Connection connection;

    public LivroDAO(Connection connection) {
        this.connection = connection;
    }

    public void salvar(Livro livro) throws SQLException {

        String sql = "INSERT INTO livro (titulo, autor, isbn, preco_custo, estoque, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getIsbn());
            stmt.setDouble(4, livro.getPrecoCusto());
            stmt.setInt(5, livro.getEstoque());
            stmt.setString(6, StatusLivro.DISPONIVEL.name());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    livro.setId(rs.getInt(1));
                }
            }
        }
    }

    public Livro buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM livro WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return criarLivro(rs);
                }
            }
        }

        return null;
    }

    public Livro buscarPorIsbn(String isbn) throws SQLException {

        String sql = "SELECT * FROM livro WHERE isbn = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, isbn);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return criarLivro(rs);
                }
            }
        }

        return null;
    }

    public List<Livro> listarTodos() throws SQLException {

        List<Livro> livros = new ArrayList<>();

        String sql = "SELECT * FROM livro ORDER BY titulo";

        try (PreparedStatement stmt =
                     connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                livros.add(criarLivro(rs));
            }
        }

        return livros;
    }

    public List<Livro> listarDisponiveis() throws SQLException {

        List<Livro> livros = new ArrayList<>();

        String sql = " SELECT * FROM livro WHERE status = ? ORDER BY titulo";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, StatusLivro.DISPONIVEL.name());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    livros.add(criarLivro(rs));
                }
            }
        }

        return livros;
    }

    public void atualizar(Livro livro) throws SQLException {

        String sql = "UPDATE livro SET titulo = ?, autor = ?, isbn = ?, preco_custo = ?, estoque = ?, status = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getIsbn());
            stmt.setDouble(4, livro.getPrecoCusto());
            stmt.setInt(5, livro.getEstoque());
            stmt.setString(6, livro.getStatus());
            stmt.setInt(7, livro.getId());

            stmt.executeUpdate();
        }
    }

    public void atualizarStatus(int idLivro, StatusLivro status) throws SQLException {

        String sql ="UPDATE livro SET status = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, status.name());
            stmt.setInt(2, idLivro);

            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM livro WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }

    private Livro criarLivro(ResultSet rs) throws SQLException {

        Livro livro = new Livro();

        livro.setId(rs.getInt("id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setAutor(rs.getString("autor"));
        livro.setIsbn(rs.getString("isbn"));
        livro.setPrecoCusto(rs.getDouble("preco_custo"));
        livro.setEstoque(rs.getInt("estoque"));

        livro.setStatus(StatusLivro.valueOf(rs.getString("status").toUpperCase()));

        return livro;
    }

}
