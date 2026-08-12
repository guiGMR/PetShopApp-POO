package dao;

public class DAOFactory {

    public static DAOUsuario criarDAOUsuario() {
        return new DAOUsuarioJDBC();
    }

    public static DAOCliente criarDAOCliente() {
        return new DAOClienteJDBC();
    }

    public static DAOFuncionario criarDAOFuncionario() {
        return new DAOFuncionarioJDBC();
    }

    public static DAOTipoPet criarDAOTipoPet() {
        return new DAOTipoPetJDBC();
    }

    public static DAORaca criarDAORaca() {
        return new DAORacaJDBC();
    }

    public static DAOPet criarDAOPet() {
        return new DAOPetJDBC();
    }

    public static DAOServico criarDAOServico() {
        return new DAOServicoJDBC();
    }

    public static DAOAgendamento criarDAOAgendamento() {
        return new DAOAgendamentoJDBC();
    }
}