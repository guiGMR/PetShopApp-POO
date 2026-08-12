package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Raca;
import modelo.TipoPet;

public class DAORacaJDBC implements DAORaca {

    @Override
    public int inserir(Raca raca) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO raca(nome, id_tipo) ")
                .append("VALUES (?, ?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    raca.getNome(),
                    raca.getTipoPet().getId()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Raca raca) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE raca SET ")
                .append("nome = ?, ")
                .append("id_tipo = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    raca.getNome(),
                    raca.getTipoPet().getId(),
                    raca.getId()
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
                .append("DELETE FROM raca ")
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
    public List<Raca> listar() {

        String select = "SELECT * FROM raca";

        List<Raca> racas = new ArrayList<Raca>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Raca raca = new Raca();

                raca.setId(rset.getInt("id"));
                raca.setNome(rset.getString("nome"));

                TipoPet tipoPet = new TipoPet();
                tipoPet.setId(rset.getInt("id_tipo"));

                raca.setTipoPet(tipoPet);

                racas.add(raca);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return racas;
    }
}