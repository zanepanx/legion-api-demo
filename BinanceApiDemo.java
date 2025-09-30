package com.example.binance;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class BinanceApiDemo {
    public static void main(String[] args) throws Exception {
        OkHttpClient client = new OkHttpClient();
        String symbol = args.length > 0 ? args[0] : "BTCUSDT";
        String url = "https://api.binance.com/api/v3/ticker/price?symbol=" + symbol;

        Request req = new Request.Builder().url(url).build();
        try (Response resp = client.newCall(req).execute()) {
            if (!resp.isSuccessful()) throw new RuntimeException("Unexpected code " + resp);
            String body = resp.body().string();
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(body);
            System.out.println("symbol=" + node.get("symbol").asText() + ", price=" + node.get("price").asText());
        }
    }
}
