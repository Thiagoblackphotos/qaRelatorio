package src.main.java;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import org.json.JSONObject;

public class IAClient {
    // IMPORTANTE: Configure sua variável de ambiente
    // No terminal: export OPENAI_API_KEY="sua-chave-aqui"
    private static final String API_KEY = System.getenv("OPENAI_API_KEY");
    
    // CORREÇÃO: Use a URL correta da OpenAI
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";

    public static String gerarRelatorio(String prompt) {
        if (API_KEY == null || API_KEY.isEmpty()) {
            throw new RuntimeException("OPENAI_API_KEY não configurada. Configure a variável de ambiente.");
        }

        // CORREÇÃO: JSON correto para API da OpenAI
        String jsonBody = new JSONObject()
                .put("model", "gpt-4o-mini") // Modelo correto
                .put("messages", new JSONObject[]{
                    new JSONObject()
                        .put("role", "system")
                        .put("content", "Você é um Analista de QA Sênior que gera relatórios técnicos detalhados."),
                    new JSONObject()
                        .put("role", "user")
                        .put("content", prompt)
                })
                .put("temperature", 0.2)
                .toString();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .header("Authorization", "Bearer " + API_KEY)
                    .header("Content-Type", "application/json")
                    .POST(BodyPublishers.ofString(jsonBody))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JSONObject jsonResponse = new JSONObject(response.body());
                return jsonResponse.getJSONArray("choices")
                        .getJSONObject(0)
                        .getJSONObject("message")
                        .getString("content");
            } else {
                throw new RuntimeException("Erro na API: " + response.statusCode() + " - " + response.body());
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar relatório com IA", e);
        }
    }
}