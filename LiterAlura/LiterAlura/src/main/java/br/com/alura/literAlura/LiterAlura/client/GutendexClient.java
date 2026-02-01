package br.com.alura.literAlura.LiterAlura.client;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class GutendexClient {
    private static final String baseUrl ="https://gutendex.com/books/?search=";

    public String buscarLivro(String termoBusca){
        try{
            String termo = URLEncoder.encode(termoBusca, StandardCharsets.UTF_8);
            String url = baseUrl + termo;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request =HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

            return response.body();

        }catch (Exception e){
            throw new RuntimeException("Erro ao chamar o Gutendex", e);
        }
    }
}
