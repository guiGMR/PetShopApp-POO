package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.TipoPet;

public class DAOTipoPetJDBC implements DAOTipoPet {

    @Override
    public int inserir(TipoPet tipoPet) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO tipo_pet(nome) ")
                .append("VALUES (?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    tipoPet.getNome()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(TipoPet tipoPet) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE tipo_pet SET ")
                .append("nome = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    tipoPet.getNome(),
                    tipoPet.getId()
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
                .append("DELETE FROM tipo_pet ")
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
    public List<TipoPet> listar() {

        String select = "SELECT * FROM tipo_pet";

        List<TipoPet> tipos = new ArrayList<TipoPet>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                TipoPet tipoPet = new TipoPet();

                tipoPet.setId(rset.getInt("id"));
                tipoPet.setNome(rset.getString("nome"));

                tipos.add(tipoPet);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tipos;
    }
}