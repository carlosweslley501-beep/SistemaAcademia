
package br.edu.poo.m0032.dao;

import br.edu.poo.m0032.database.Conexao;
import br.edu.poo.m0032.model.Aluno;
import br.edu.poo.m0032.model.AvaliacaoFisica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoFisicaDAO {

    // CADASTRAR AVALIAÇÃO
    public boolean cadastrar(AvaliacaoFisica avaliacao) {

        String sql = "INSERT INTO avaliacoes_fisicas " +
                "(peso, altura, imc, data_avaliacao, observacoes, aluno_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDouble(1, avaliacao.getPeso());
            stmt.setDouble(2, avaliacao.getAltura());
            stmt.setDouble(3, avaliacao.getImc());
            stmt.setDate(4, Date.valueOf(avaliacao.getDataAvaliacao()));
            stmt.setString(5, avaliacao.getObservacoes());
            stmt.setLong(6, avaliacao.getAluno().getId());

            stmt.executeUpdate();

            System.out.println("Avaliação cadastrada com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar avaliação: " + e.getMessage());
            return false;
        }
    }

    // LISTAR TODAS AS AVALIAÇÕES
    public List<AvaliacaoFisica> listarTodas() {

        List<AvaliacaoFisica> avaliacoes = new ArrayList<>();

        String sql = "SELECT af.*, a.nome, a.cpf " +
                "FROM avaliacoes_fisicas af " +
                "INNER JOIN alunos a ON af.aluno_id = a.id";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Aluno aluno = new Aluno(
                        resultado.getLong("aluno_id"),
                        resultado.getString("nome"),
                        resultado.getString("cpf"),
                        null, null, null, null, null, null, null
                );

                AvaliacaoFisica avaliacao = new AvaliacaoFisica(
                        resultado.getLong("id"),
                        resultado.getDouble("peso"),
                        resultado.getDouble("altura"),
                        resultado.getDouble("imc"),
                        resultado.getDate("data_avaliacao").toLocalDate(),
                        resultado.getString("observacoes"),
                        aluno
                );

                avaliacoes.add(avaliacao);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar avaliações: " + e.getMessage());
        }

        return avaliacoes;
    }

    // BUSCAR AVALIAÇÃO POR ID
    public AvaliacaoFisica buscarPorId(Long id) {

        String sql = "SELECT af.*, a.nome, a.cpf " +
                "FROM avaliacoes_fisicas af " +
                "INNER JOIN alunos a ON af.aluno_id = a.id " +
                "WHERE af.id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {

                    Aluno aluno = new Aluno(
                            resultado.getLong("aluno_id"),
                            resultado.getString("nome"),
                            resultado.getString("cpf"),
                            null, null, null, null, null, null, null
                    );

                    return new AvaliacaoFisica(
                            resultado.getLong("id"),
                            resultado.getDouble("peso"),
                            resultado.getDouble("altura"),
                            resultado.getDouble("imc"),
                            resultado.getDate("data_avaliacao").toLocalDate(),
                            resultado.getString("observacoes"),
                            aluno
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar avaliação: " + e.getMessage());
        }

        return null;
    }

    // ATUALIZAR AVALIAÇÃO
    public boolean atualizar(AvaliacaoFisica avaliacao) {

        String sql = "UPDATE avaliacoes_fisicas SET peso = ?, altura = ?, " +
                "imc = ?, data_avaliacao = ?, observacoes = ?, aluno_id = ? " +
                "WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDouble(1, avaliacao.getPeso());
            stmt.setDouble(2, avaliacao.getAltura());
            stmt.setDouble(3, avaliacao.getImc());
            stmt.setDate(4, Date.valueOf(avaliacao.getDataAvaliacao()));
            stmt.setString(5, avaliacao.getObservacoes());
            stmt.setLong(6, avaliacao.getAluno().getId());
            stmt.setLong(7, avaliacao.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar avaliação: " + e.getMessage());
            return false;
        }
    }

    // EXCLUIR AVALIAÇÃO
    public boolean excluir(Long id) {

        String sql = "DELETE FROM avaliacoes_fisicas WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setLong(1, id);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir avaliação: " + e.getMessage());
            return false;
        }
    }
}
