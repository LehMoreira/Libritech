package fase2.libritech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fase2.libritech.entities.Aluno;
import fase2.libritech.entities.Funcionario;
import fase2.libritech.entities.Usuario;
import fase2.libritech.entities.enums.Role;

public class UsuarioDAO {

    private Connection connection;

    public UsuarioDAO(Connection connection) {
        this.connection = connection;
    }

    public void salvar(Usuario usuario) throws SQLException {

        String sql = "INSERT INTO usuario (nome, cpf, email, senha, tipo) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt =
                     connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getCpf());
            stmt.setString(3, usuario.getEmail());
            stmt.setString(4, usuario.getSenha());
            stmt.setString(5, usuario.getTipo());

            stmt.executeUpdate();
        }
    }

    public Usuario buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM usuario WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Usuario usuario = criarUsuario(rs);

                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setCpf(rs.getString("cpf"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));

                return usuario;
            }

            return null;
        }
    }


    public List<Usuario> listarTodos() throws SQLException {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = "SELECT * FROM usuario ORDER BY nome";

        try (PreparedStatement stmt = connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = criarUsuario(rs);

                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setCpf(rs.getString("cpf"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));

                usuarios.add(usuario);
            }
        }

        return usuarios;
    }

    public void atualizar(Usuario usuario) throws SQLException {

        String sql = "UPDATE usuario SET nome = ?, cpf = ?, email = ?, senha = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getCpf());
            stmt.setString(3, usuario.getEmail());
            stmt.setString(4, usuario.getSenha());
            stmt.setInt(5, usuario.getId());

            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM usuario WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }

    private Usuario criarUsuario(ResultSet rs) throws SQLException {

        String tipo = rs.getString("tipo").toUpperCase();

        if (Role.ALUNO.name().equals(tipo)) {
            return new Aluno();
        }

        if (Role.BIBLIOTECARIO.name().equals(tipo)
                || Role.GERENTE.name().equals(tipo)
                || Role.ESTAGIARIO.name().equals(tipo)) {

            return new Funcionario(Role.valueOf(tipo));
        }

        throw new IllegalArgumentException("Tipo de usuário inválido: " + tipo);
    }
}
