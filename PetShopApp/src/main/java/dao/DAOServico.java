package dao;

import java.util.List;
import modelo.Servico;

public interface DAOServico {

    public int inserir(Servico servico);

    public int editar(Servico servico);

    public int apagar(int id);

    public List<Servico> listar();
}