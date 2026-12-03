
package br.edu.poo.m0032.dao;

import br.edu.poo.m0032.database.Conexao;
import br.edu.poo.m0032.model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    // CADASTRAR ALUNO
    public boolean cadastrar(Aluno aluno) {

        String sql = "INSERT INTO alunos " +
                "(nome, cpf, email, telefone, cep, rua, bairro, cidade, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setString(5, aluno.getCep());
            stmt.setString(6, aluno.getRua());
            stmt.setString(7, aluno.getBairro());
            stmt.setString(8, aluno.getCidade());
            stmt.setString(9, aluno.getEstado());

            stmt.executeUpdate();

            System.out.println("Aluno cadastrado com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());
            return false;
        }
    }

    // LISTAR TODOS OS ALUNOS
    public List<Aluno> listarTodos() {

        List<Aluno> alunos = new ArrayList<>();

        String sql = "SELECT * FROM alunos";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Aluno aluno = new Aluno(
                        resultado.getLong("id"),
                        resultado.getString("nome"),
                        resultado.getString("cpf"),
                        resultado.getString("email"),
                        resultado.getString("telefone"),
                        resultado.getString("cep"),
                        resultado.getString("rua"),
                        resultado.getString("bairro"),
                        resultado.getString("cidade"),
                        resultado.getString("estado")
                );

                alunos.add(aluno);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar alunos: " + e.getMessage());
        }

        return alunos;
    }

    // BUSCAR ALUNO POR ID
    public Aluno buscarPorId(Long id) {

        String sql = "SELECT * FROM alunos WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {

                    return new Aluno(
                            resultado.getLong("id"),
                            resultado.getString("nome"),
                            resultado.getString("cpf"),
                            resultado.getString("email"),
                            resultado.getString("telefone"),
                            resultado.getString("cep"),
                            resultado.getString("rua"),
                            resultado.getString("bairro"),
                            resultado.getString("cidade"),
                            resultado.getString("estado")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar aluno: " + e.getMessage());
        }

        return null;
    }

    // ATUALIZAR ALUNO
    public boolean atualizar(Aluno aluno) {

        String sql = "UPDATE alunos SET nome = ?, cpf = ?, email = ?, " +
                "telefone = ?, cep = ?, rua = ?, bairro = ?, cidade = ?, estado = ? " +
                "WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getTelefone());
            stmt.setString(5, aluno.getCep());
            stmt.setString(6, aluno.getRua());
            stmt.setString(7, aluno.getBairro());
            stmt.setString(8, aluno.getCidade());
            stmt.setString(9, aluno.getEstado());
            stmt.setLong(10, aluno.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar aluno: " + e.getMessage());
            return false;
        }
    }

    // EXCLUIR ALUNO
    public boolean excluir(Long id) {

        String sql = "DELETE FROM alunos WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setLong(1, id);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir aluno: " + e.getMessage());
            return false;
        }
    }
}
