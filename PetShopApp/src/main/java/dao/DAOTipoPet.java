package dao;

import java.util.List;
import modelo.TipoPet;

public interface DAOTipoPet {

    public int inserir(TipoPet tipoPet);

    public int editar(TipoPet tipoPet);

    public int apagar(int id);

    public List<TipoPet> listar();
}