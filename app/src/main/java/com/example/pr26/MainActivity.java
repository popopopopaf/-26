package com.example.pr26;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private TextView tvCity, tvTemp, tvCondition, tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим элементы
        tvCity = findViewById(R.id.tvCity);
        tvTemp = findViewById(R.id.tvTemp);
        tvCondition = findViewById(R.id.tvCondition);
        tvStatus = findViewById(R.id.tvStatus);
        Button btnRefresh = findViewById(R.id.btnRefresh);

        // Обработчик кнопки
        btnRefresh.setOnClickListener(v -> getWeatherData());
    }

    private void getWeatherData() {
        tvStatus.setText("Загрузка...");

        // ВАЖНО: ЗАМЕНИТЕ НА ВАШ КЛЮЧ С WEATHERAPI.COM!
        String apiKey = "ВАШ_API_КЛЮЧ";
        String url = "http://api.weatherapi.com/v1/current.json?key=" + apiKey + "&q=Moscow&lang=ru";

        RequestQueue queue = Volley.newRequestQueue(this);

        @SuppressLint("SetTextI18n") JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        // Получаем данные о погоде
                        JSONObject location = response.getJSONObject("location");
                        JSONObject current = response.getJSONObject("current");
                        JSONObject condition = current.getJSONObject("condition");

                        String city = location.getString("name");
                        String temp = current.getString("temp_c");
                        String weather = condition.getString("text");

                        // Обновляем интерфейс
                        tvCity.setText("Город: " + city);
                        tvTemp.setText("Температура: " + temp + "°C");
                        tvCondition.setText("Погода: " + weather);
                        tvStatus.setText("Данные загружены!");

                    } catch (JSONException e) {
                        tvStatus.setText("Ошибка данных");
                    }
                },
                error -> tvStatus.setText("Ошибка сети: " + error.getMessage()));

        queue.add(request);
    }
}