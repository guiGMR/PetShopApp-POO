package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Funcionario;
import modelo.Usuario;

public class DAOFuncionarioJDBC implements DAOFuncionario {

    @Override
    public int inserir(Funcionario funcionario) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO funcionario(nome, id_usuario) ")
                .append("VALUES (?, ?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    funcionario.getNome(),
                    funcionario.getUsuario().getId()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Funcionario funcionario) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE funcionario SET ")
                .append("nome = ?, ")
                .append("id_usuario = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    funcionario.getNome(),
                    funcionario.getUsuario().getId(),
                    funcionario.getId()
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
                .append("DELETE FROM funcionario ")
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
    public List<Funcionario> listar() {

        String select = "SELECT * FROM funcionario";

        List<Funcionario> funcionarios = new ArrayList<Funcionario>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Funcionario funcionario = new Funcionario();

                funcionario.setId(rset.getInt("id"));
                funcionario.setNome(rset.getString("nome"));

                Usuario usuario = new Usuario();
                usuario.setId(rset.getInt("id_usuario"));

                funcionario.setUsuario(usuario);

                funcionarios.add(funcionario);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return funcionarios;
    }
}