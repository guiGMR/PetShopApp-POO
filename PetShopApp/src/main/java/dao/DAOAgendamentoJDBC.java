package dao;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import modelo.Agendamento;
import modelo.Pet;
import modelo.Servico;
import modelo.Funcionario;

public class DAOAgendamentoJDBC implements DAOAgendamento {

    @Override
    public int inserir(Agendamento agendamento) {

        String insert
                = "INSERT INTO agendamento(data, status, id_pet, id_servico, id_funcionario) "
                + "VALUES (?, ?, ?, ?, ?)";

        int linha = 0;

        try {

            Object idFuncionario = null;

            if (agendamento.getFuncionario() != null) {
                idFuncionario = agendamento.getFuncionario().getId();
            }

            linha = DAOGenerico.executarComando(
                    insert,
                    agendamento.getData(),
                    agendamento.getStatus(),
                    agendamento.getPet().getId(),
                    agendamento.getServico().getId(),
                    idFuncionario
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Agendamento agendamento) {

        String update
                = "UPDATE agendamento SET "
                + "data = ?, "
                + "status = ?, "
                + "id_pet = ?, "
                + "id_servico = ?, "
                + "id_funcionario = ? "
                + "WHERE id = ?";

        int linha = 0;

        try {

            Object idFuncionario = null;

            if (agendamento.getFuncionario() != null) {
                idFuncionario = agendamento.getFuncionario().getId();
            }

            linha = DAOGenerico.executarComando(
                    update,
                    agendamento.getData(),
                    agendamento.getStatus(),
                    agendamento.getPet().getId(),
                    agendamento.getServico().getId(),
                    idFuncionario,
                    agendamento.getId()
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
                .append("DELETE FROM agendamento ")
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
    public List<Agendamento> listar() {

        String select = "SELECT * FROM agendamento";

        List<Agendamento> agendamentos = new ArrayList<Agendamento>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Agendamento agendamento = new Agendamento();

                agendamento.setId(rset.getInt("id"));

                LocalDateTime data = rset.getTimestamp("data").toLocalDateTime();
                agendamento.setData(data);

                agendamento.setStatus(rset.getString("status"));

                Pet pet = new Pet();
                pet.setId(rset.getInt("id_pet"));
                agendamento.setPet(pet);

                Servico servico = new Servico();
                servico.setId(rset.getInt("id_servico"));
                agendamento.setServico(servico);

                int idFuncionario = rset.getInt("id_funcionario");

                if (!rset.wasNull()) {
                    Funcionario funcionario = new Funcionario();
                    funcionario.setId(idFuncionario);
                    agendamento.setFuncionario(funcionario);
                }

                agendamentos.add(agendamento);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return agendamentos;
    }
}
