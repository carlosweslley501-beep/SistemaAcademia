
package br.edu.poo.m0032.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ViaCepservice {

    public static JsonObject buscarEndereco(String cep) {

        try {
            cep = cep.replaceAll("[^0-9]", "");

            if (!cep.matches("\\d{8}")) {
                System.out.println("CEP inválido! Digite 8 números.");
                return null;
            }

            URL url = new URL("https://viacep.com.br/ws/" + cep + "/json/");

            HttpURLConnection conexao =
                    (HttpURLConnection) url.openConnection();

            conexao.setRequestMethod("GET");
            conexao.setConnectTimeout(5000);
            conexao.setReadTimeout(5000);

            try (BufferedReader leitor = new BufferedReader(
                    new InputStreamReader(
                            conexao.getInputStream(),
                            StandardCharsets.UTF_8))) {

                JsonObject endereco = JsonParser.parseReader(leitor)
                        .getAsJsonObject();

                if (endereco.has("erro") && endereco.get("erro").getAsBoolean()) {
                    System.out.println("CEP não encontrado!");
                    return null;
                }

                return endereco;
            } finally {
                conexao.disconnect();
            }

        } catch (Exception e) {
            System.out.println("Erro ao consultar ViaCEP: " + e.getMessage());
            return null;
        }
    }
}
