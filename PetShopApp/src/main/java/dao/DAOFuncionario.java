package dao;

import java.util.List;
import modelo.Funcionario;

public interface DAOFuncionario {

    public int inserir(Funcionario funcionario);

    public int editar(Funcionario funcionario);

    public int apagar(int id);

    public List<Funcionario> listar();
}