package util;

import com.google.gson.Gson;
import model.ExchangeRate;

public class JsonParser {
    private static final Gson gson = new Gson();


    public static ExchangeRate parse(String jsonBody) {
        return gson.fromJson(jsonBody, ExchangeRate.class);
    }
}
