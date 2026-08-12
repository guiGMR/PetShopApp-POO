package dao;

import java.util.List;
import modelo.Usuario;

public interface DAOUsuario {

    public int inserir(Usuario usuario);

    public int editar(Usuario usuario);

    public int apagar(int id);
    
    public Usuario buscarPorLoginESenha(String login, String senha);

    public List<Usuario> listar();
}