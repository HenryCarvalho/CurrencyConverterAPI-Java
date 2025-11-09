package service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import model.ExchangeRate;
import util.JsonParser;

public class CurrencyService {

    private final String apiKey;
    private Map<String, Double> rates;

    public CurrencyService(String apiKey) {
        this.apiKey = apiKey;
    }

    public void fetchRates() throws IOException, InterruptedException {
        String url = "https://v6.exchangerate-api.com/v6/" + this.apiKey + "/latest/USD";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro na API: " + response.statusCode());
        }

        ExchangeRate exchangeRateResponse = JsonParser.parse(response.body());

        if (!"success".equals(exchangeRateResponse.result())) {
            throw new IOException("API retornou um erro (ex: chave inválida).");
        }

        this.rates = exchangeRateResponse.conversion_rates();
    }

    public void processConversion(int option, double amount) {
        if (this.rates == null) {
            System.out.println("Erro: As cotações não foram carregadas.");
            return;
        }

        double rateARS = rates.get("ARS");
        double rateBRL = rates.get("BRL");
        double rateCOP = rates.get("COP");

        double result = 0;
        String from = "", to = "";

        switch (option) {
            case 1:
                result = amount * rateARS;
                from = "USD"; to = "ARS";
                break;
            case 2:
                result = amount / rateARS;
                from = "ARS"; to = "USD";
                break;
            case 3:
                result = amount * rateBRL;
                from = "USD"; to = "BRL";
                break;
            case 4:
                result = amount / rateBRL;
                from = "BRL"; to = "USD";
                break;
            case 5:
                result = amount * rateCOP;
                from = "USD"; to = "COP";
                break;
            case 6:
                result = amount / rateCOP;
                from = "COP"; to = "USD";
                break;
            default:
                System.out.println("Opção inválida.");
                return;
        }

        System.out.printf("\n================== Resultado ===================\n");
        System.out.printf("\nValor %.2f [%s] equivale a %.2f [%s]\n", amount, from, result, to);
        System.out.printf("\n================================================\n");
    }
}
