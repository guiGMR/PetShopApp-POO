package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Servico;

public class DAOServicoJDBC implements DAOServico {

    @Override
    public int inserir(Servico servico) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO servico(nome, descricao, valor) ")
                .append("VALUES (?, ?, ?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    servico.getNome(),
                    servico.getDescricao(),
                    servico.getValor()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Servico servico) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE servico SET ")
                .append("nome = ?, ")
                .append("descricao = ?, ")
                .append("valor = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    servico.getNome(),
                    servico.getDescricao(),
                    servico.getValor(),
                    servico.getId()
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
                .append("DELETE FROM servico ")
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
    public List<Servico> listar() {

        String select = "SELECT * FROM servico";

        List<Servico> servicos = new ArrayList<Servico>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Servico servico = new Servico();

                servico.setId(rset.getInt("id"));
                servico.setNome(rset.getString("nome"));
                servico.setDescricao(rset.getString("descricao"));
                servico.setValor(rset.getDouble("valor"));

                servicos.add(servico);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return servicos;
    }
}