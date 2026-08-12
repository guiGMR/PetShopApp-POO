package dao;

import java.util.List;
import modelo.Agendamento;

public interface DAOAgendamento {

    public int inserir(Agendamento agendamento);

    public int editar(Agendamento agendamento);

    public int apagar(int id);

    public List<Agendamento> listar();
}