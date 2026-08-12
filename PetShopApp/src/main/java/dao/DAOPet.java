package dao;

import java.util.List;
import modelo.Pet;

public interface DAOPet {

    public int inserir(Pet pet);

    public int editar(Pet pet);

    public int apagar(int id);

    public List<Pet> listar();
}