package com.deitel.weatherviewer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "WeatherViewer";
    private List<Weather> weatherList = new ArrayList<>();
    private WeatherArrayAdapter weatherAdapter;
    private ListView weatherListView;
    private EditText cityEditText;


    private static final String BASE_URL = "http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather";
    private static final String APP_ID = "AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6";
    private static final int DAYS_COUNT = 7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityEditText = findViewById(R.id.cityEditText);
        weatherListView = findViewById(R.id.weatherListView);
        FloatingActionButton fab = findViewById(R.id.fab);

        weatherAdapter = new WeatherArrayAdapter(this, weatherList);
        weatherListView.setAdapter(weatherAdapter);

        fab.setOnClickListener(view -> {
            String city = cityEditText.getText().toString().trim();
            if (city.isEmpty()) {
                Snackbar.make(view, "Por favor, digite a cidade.", Snackbar.LENGTH_LONG).show();
            } else {
                hideKeyboard();

                new GetWeatherTask().execute(city);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_toggle_night_mode) {
            int currentNightMode = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
            if (currentNightMode == android.content.res.Configuration.UI_MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
            recreate();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(cityEditText.getWindowToken(), 0);
        }
    }

    @SuppressLint("StaticFieldLeak")
    private class GetWeatherTask extends AsyncTask<String, Void, String> {

        @Override
        protected void onPreExecute() {
            Snackbar.make(weatherListView, "Buscando previsão...", Snackbar.LENGTH_SHORT).show();
        }

        @Override
        protected String doInBackground(String... params) {
            String city = params[0];
            HttpURLConnection connection = null;
            BufferedReader reader = null;
            String jsonResult = null;

            try {
                
                String encodedCity = URLEncoder.encode(city, "UTF-8");
                String urlString = String.format(Locale.getDefault(),
                        "%s?city=%s&days=%d&APPID=%s",
                        BASE_URL, encodedCity, DAYS_COUNT, APP_ID);

                Log.d(TAG, "URL da Requisição: " + urlString);

                URL url = new URL(urlString);

                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.connect();

                int responseCode = connection.getResponseCode();
                if (responseCode != HttpURLConnection.HTTP_OK) {

                    Log.e(TAG, "Resposta HTTP inválida: " + responseCode);
                    return "ERROR: Resposta HTTP inválida: " + responseCode;
                }


                reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder buffer = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    buffer.append(line);
                }
                jsonResult = buffer.toString();

            } catch (Exception e) {

                Log.e(TAG, "Falha de comunicação: " + e.getMessage(), e);
                return "ERROR: Falha de comunicação com o servidor. " + e.getMessage();
            } finally {
                if (connection != null) connection.disconnect();
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            return jsonResult;
        }

        @Override
        protected void onPostExecute(String result) {
            if (result == null || result.startsWith("ERROR")) {
                Snackbar.make(weatherListView, "Falha na consulta: " + result, Snackbar.LENGTH_LONG).show();
                return;
            }


            Log.d(TAG, "JSON BRUTO RECEBIDO: " + result);


            try {
                weatherList.clear();
                JSONObject jsonObject = new JSONObject(result);


                if (jsonObject.has("status") && jsonObject.getString("status").equals("error")) {
                    String message = jsonObject.optString("message", "Erro de parâmetro ou dados.");
                    Snackbar.make(weatherListView, "Erro da API: " + message, Snackbar.LENGTH_LONG).show();
                    weatherAdapter.notifyDataSetChanged();
                    return;
                }


                JSONArray forecastArray = jsonObject.optJSONArray("days");

                if (forecastArray == null) {
                    Log.e(TAG, "A chave 'days' não foi encontrada no JSON. Resposta: " + result);
                    Snackbar.make(weatherListView, "Não foi possível obter a previsão. Verifique a cidade e tente novamente.", Snackbar.LENGTH_LONG).show();
                    weatherAdapter.notifyDataSetChanged();
                    return;
                }

                for (int i = 0; i < forecastArray.length(); i++) {
                    JSONObject dayObject = forecastArray.getJSONObject(i);



                    String date = dayObject.optString("date", "N/D");
                    String description = dayObject.optString("description", "Sem descrição");


                    double minTemp = dayObject.optDouble("minTempC", 0.0);
                    double maxTemp = dayObject.optDouble("maxTempC", 0.0);
                    double humidityDouble = dayObject.optDouble("humidity", dayObject.optDouble("humidityPercent", dayObject.optDouble("rh", 0.0)));
                    if (humidityDouble > 0 && humidityDouble <= 1.0) {
                        humidityDouble *= 100;
                    }
                    int humidity = (int) humidityDouble;

                    String icon = dayObject.optString("icon", "❓");

                    Weather dayWeather = new Weather(date, description, minTemp, maxTemp, humidity, icon);
                    weatherList.add(dayWeather);
                }

                weatherAdapter.notifyDataSetChanged();
                Snackbar.make(weatherListView, "Previsão para " + weatherList.size() + " dias carregada.", Snackbar.LENGTH_LONG).show();

            } catch (JSONException e) {

                Log.e(TAG, "Erro ao processar JSON: " + e.getMessage(), e);
                Snackbar.make(weatherListView, "Erro ao processar dados da API. (JSON Estrutural)", Snackbar.LENGTH_LONG).show();
            }
        }
    }
}
