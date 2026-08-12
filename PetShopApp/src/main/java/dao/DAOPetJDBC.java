package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;
import modelo.Pet;
import modelo.Raca;
import modelo.TipoPet;

public class DAOPetJDBC implements DAOPet {

    @Override
    public int inserir(Pet pet) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("INSERT INTO pet(nome, id_tipo, id_raca, id_cliente) ")
                .append("VALUES (?, ?, ?, ?)");

        String insert = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    insert,
                    pet.getNome(),
                    pet.getTipoPet().getId(),
                    pet.getRaca().getId(),
                    pet.getCliente().getId()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return linha;
    }

    @Override
    public int editar(Pet pet) {

        StringBuilder sqlBuilder = new StringBuilder();

        sqlBuilder
                .append("UPDATE pet SET ")
                .append("nome = ?, ")
                .append("id_tipo = ?, ")
                .append("id_raca = ?, ")
                .append("id_cliente = ? ")
                .append("WHERE id = ?");

        String update = sqlBuilder.toString();

        int linha = 0;

        try {

            linha = DAOGenerico.executarComando(
                    update,
                    pet.getNome(),
                    pet.getTipoPet().getId(),
                    pet.getRaca().getId(),
                    pet.getCliente().getId(),
                    pet.getId()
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
                .append("DELETE FROM pet ")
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
    public List<Pet> listar() {

        String select = "SELECT * FROM pet";

        List<Pet> pets = new ArrayList<Pet>();

        try {

            ResultSet rset = DAOGenerico.executarConsulta(select);

            while (rset.next()) {

                Pet pet = new Pet();

                pet.setId(rset.getInt("id"));
                pet.setNome(rset.getString("nome"));

                TipoPet tipoPet = new TipoPet();
                tipoPet.setId(rset.getInt("id_tipo"));
                pet.setTipoPet(tipoPet);

                Raca raca = new Raca();
                raca.setId(rset.getInt("id_raca"));
                pet.setRaca(raca);

                Cliente cliente = new Cliente();
                cliente.setId(rset.getInt("id_cliente"));
                pet.setCliente(cliente);

                pets.add(pet);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pets;
    }
}