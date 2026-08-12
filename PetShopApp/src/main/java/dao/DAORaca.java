package dao;

import java.util.List;
import modelo.Raca;

public interface DAORaca {

    public int inserir(Raca raca);

    public int editar(Raca raca);

    public int apagar(int id);

    public List<Raca> listar();
}