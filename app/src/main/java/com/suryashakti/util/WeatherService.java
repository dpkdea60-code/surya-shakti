package com.suryashakti.util;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherService {
    private static final String API = "https://api.open-meteo.com/v1/forecast?latitude=12.9716&longitude=77.5946&current_weather=true&daily=weathercode,temperature_2m_max,temperature_2m_min&timezone=auto";
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();

    public interface WeatherCallback {
        void onSuccess(JSONObject data);
        void onError(String error);
    }

    public static void fetch(WeatherCallback callback) {
        executor.execute(() -> {
            try {
                URL url = new URL(API);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) sb.append(line);
                JSONObject json = new JSONObject(sb.toString());
                new Handler(Looper.getMainLooper()).post(() -> callback.onSuccess(json));
            } catch (Exception e) {
                new Handler(Looper.getMainLooper()).post(() -> callback.onError(e.getMessage()));
            }
        });
    }

    public static String getDesc(int code) {
        if (code <= 3) return "Sunny";
        if (code <= 48) return "Cloudy";
        if (code <= 67) return "Rainy";
        if (code <= 77) return "Snowy";
        if (code <= 99) return "Stormy";
        return "Sunny";
    }
}
