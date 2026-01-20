package com.daniel.bank.bank_api.api;

import com.daniel.bank.bank_api.dto.TransactionResponseDTO;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TransactionApiClient {


    private static final String Base_URL =
                "https://apisandbox.openbankproject.com/obp/v5.1.0";


    private static final String TOKEN =
                "eyJhbGciOiJIUzI1NiJ9.eyIiOiIifQ.S6tPOKD8PxzrPQxgv65jDhGYR31779LAZUNMNQFynZA";


    private final HttpClient client;
    private final Gson gson;


    public TransactionApiClient() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }
    public String getAccounts() throws Exception {
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(Base_URL + "/my/accounts"))
            .header(
                    "Authorization",
                    "DirectLogin token=\"" + TOKEN + "\""
            )
            .GET()
            .build();

    HttpResponse<String> response =
            client.send(request, HttpResponse.BodyHandlers.ofString());

    return response.body();

    }


}
