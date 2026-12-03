
package br.edu.poo.m0032.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Conexao {

    public static Connection conectar() {

        Properties config = new Properties();

        try {
            Path arquivo = Path.of(".env");

            if (Files.exists(arquivo)) {
                try (Reader leitor = Files.newBufferedReader(
                        arquivo, StandardCharsets.UTF_8)) {
                    config.load(leitor);
                }
            }

            String url = config.getProperty(
                    "DB_URL",
                    System.getenv("DB_URL")
            );

            String usuario = config.getProperty(
                    "DB_USER",
                    System.getenv("DB_USER")
            );

            String senha = config.getProperty(
                    "DB_PASSWORD",
                    System.getenv("DB_PASSWORD")
            );

            if (url == null || usuario == null || senha == null) {
                System.out.println("Configurações do banco não encontradas!");
                return null;
            }

            return DriverManager.getConnection(url, usuario, senha);

        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
            return null;
        }
    }
}
