package com.valen.conversordemonedas.modulos;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaAPI extends Monedas {
    public Monedas consultar(String base)
            throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        String url = "https://v6.exchangerate-api.com/v6/42a19fc72a04f885f62c8cf6/latest/" + base;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        Gson gson = new Gson();

        return gson.fromJson(response.body(), Monedas.class);
    }
}

