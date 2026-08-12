package dao;

import java.util.List;
import modelo.Cliente;

public interface DAOCliente {

    public int inserir(Cliente cliente);

    public int editar(Cliente cliente);

    public int apagar(int id);

    public List<Cliente> listar();
}