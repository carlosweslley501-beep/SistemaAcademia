
package br.edu.poo.m0032;

import br.edu.poo.m0032.database.Conexao;
import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        Connection conexao = Conexao.conectar();

        if (conexao != null) {
            System.out.println("TESTE CONCLUÍDO COM SUCESSO!");

            try {
                conexao.close();
                System.out.println("Conexão encerrada.");
            } catch (Exception e) {
                System.out.println("Erro ao fechar conexão: " + e.getMessage());
            }

        } else {
            System.out.println("NÃO FOI POSSÍVEL CONECTAR AO BANCO.");
        }
    }
}
