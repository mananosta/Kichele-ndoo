package com.maziwa.mrefu;

import com.google.gson.Gson;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class BinanceApiClient {
    public static final String BASE_URL = "https://api.binance.com";
    public static final String BASE_URL_TESTNET = "https://testnet.binance.vision";

    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private final String apiKey;
    private final String secretKey;
    private final String baseUrl;
    private final OkHttpClient httpClient = new OkHttpClient();
    private final Gson gson = new Gson();

    public BinanceApiClient(String apiKey, String secretKey, String baseUrl) {
        this.apiKey = apiKey;
        this.secretKey = secretKey;
        this.baseUrl = baseUrl;
    }

    public String getAccountInfo() {
        try {
            long timestamp = System.currentTimeMillis();
            String query = "timestamp=" + timestamp;
            String signature = sign(query);
            String url = HttpUrl.parse(baseUrl + "/api/v3/account")
                    .newBuilder()
                    .query(query + "&signature=" + URLEncoder.encode(signature, StandardCharsets.UTF_8))
                    .build()
                    .toString();

            Request request = new Request.Builder()
                    .url(url)
                    .addHeader("X-MBX-APIKEY", apiKey)
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    return "Account request failed: " + response.code() + " " + response.message();
                }
                return response.body() != null ? response.body().string() : "Empty response";
            }
        } catch (Exception e) {
            return "Error fetching account info: " + e.getMessage();
        }
    }

    public String placeTestOrder(String symbol, String side, String type, String quantity, String price) {
        try {
            long timestamp = System.currentTimeMillis();
            String query = String.format(Locale.US,
                    "symbol=%s&side=%s&type=%s&timeInForce=GTC&quantity=%s&price=%s&timestamp=%d",
                    URLEncoder.encode(symbol, StandardCharsets.UTF_8),
                    URLEncoder.encode(side, StandardCharsets.UTF_8),
                    URLEncoder.encode(type, StandardCharsets.UTF_8),
                    URLEncoder.encode(quantity, StandardCharsets.UTF_8),
                    URLEncoder.encode(price, StandardCharsets.UTF_8),
                    timestamp);
            String signature = sign(query);
            String url = HttpUrl.parse(baseUrl + "/api/v3/order/test")
                    .newBuilder()
                    .query(query + "&signature=" + URLEncoder.encode(signature, StandardCharsets.UTF_8))
                    .build()
                    .toString();

            Request request = new Request.Builder()
                    .url(url)
                    .post(RequestBody.create(new byte[0], JSON))
                    .addHeader("X-MBX-APIKEY", apiKey)
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    return "Test order failed: " + response.code() + " " + response.message();
                }
                return "Test order succeeded: " + (response.body() != null ? response.body().string() : "OK");
            }
        } catch (IOException e) {
            return "Error placing test order: " + e.getMessage();
        }
    }

    private String sign(String data) {
        try {
            Mac sha256Hmac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            sha256Hmac.init(secretKeySpec);
            byte[] hash = sha256Hmac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder();
            for (byte b : hash) {
                result.append(String.format("%02x", b));
            }
            return result.toString();
        } catch (Exception e) {
            throw new RuntimeException("Unable to sign request", e);
        }
    }
}
