package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;
import modelo.Usuario;

public class DAOClienteJDBC implements DAOCliente {

    @Override
    public int inserir(Cliente cliente) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO cliente(nome, telefone, id_usuario) ")
                .append("VALUES (?, ?, ?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    cliente.getNome(),
                    cliente.getTelefone(),
                    cliente.getUsuario().getId()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Cliente cliente) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE cliente SET ")
                .append("nome = ?, ")
                .append("telefone = ?, ")
                .append("id_usuario = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    cliente.getNome(),
                    cliente.getTelefone(),
                    cliente.getUsuario().getId(),
                    cliente.getId()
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
                .append("DELETE FROM cliente ")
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
    public List<Cliente> listar() {

        String select = "SELECT * FROM cliente";

        List<Cliente> clientes = new ArrayList<Cliente>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rset.getInt("id"));
                cliente.setNome(rset.getString("nome"));
                cliente.setTelefone(rset.getString("telefone"));

                Usuario usuario = new Usuario();
                usuario.setId(rset.getInt("id_usuario"));

                cliente.setUsuario(usuario);

                clientes.add(cliente);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return clientes;
    }
}