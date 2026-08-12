package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;

public class DAOUsuarioJDBC implements DAOUsuario {

    @Override
    public int inserir(Usuario usuario) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO usuario(login, senha, tipo) ")
                .append("VALUES (?, ?, ?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    usuario.getLogin(),
                    usuario.getSenha(),
                    usuario.getTipo()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Usuario usuario) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE usuario SET ")
                .append("login = ?, ")
                .append("senha = ?, ")
                .append("tipo = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    usuario.getLogin(),
                    usuario.getSenha(),
                    usuario.getTipo(),
                    usuario.getId()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int apagar(int id) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("DELETE FROM usuario ")
                .append("WHERE id = ?");

        String delete = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(delete, id);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public List<Usuario> listar() {

        String select = "SELECT * FROM usuario";

        List<Usuario> usuarios = new ArrayList<Usuario>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(rset.getInt("id"));
                usuario.setLogin(rset.getString("login"));
                usuario.setSenha(rset.getString("senha"));
                usuario.setTipo(rset.getString("tipo"));

                usuarios.add(usuario);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    @Override
    public Usuario buscarPorLoginESenha(String login, String senha) {

        String sql = "SELECT * FROM usuario WHERE login = ? AND senha = ?";

        Usuario usuario = null;

        try {

            ResultSet rset = DAOGenerico.executarConsulta(
                    sql,
                    login,
                    senha
            );

            if (rset.next()) {

                usuario = new Usuario();

                usuario.setId(rset.getInt("id"));
                usuario.setLogin(rset.getString("login"));
                usuario.setSenha(rset.getString("senha"));
                usuario.setTipo(rset.getString("tipo"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuario;
    }
}
