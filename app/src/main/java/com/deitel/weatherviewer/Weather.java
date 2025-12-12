package com.deitel.weatherviewer;

import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Weather {
    public final String day;
    public final String description;
    public final double minTemp;
    public final double maxTemp;
    public final int humidity;
    public final String iconEmoji;

    private static final NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());

    public Weather(String day, String description, double minTemp, double maxTemp, int humidity, String iconEmoji) {
        this.day = day;
        this.description = description;
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
        this.humidity = humidity;
        this.iconEmoji = iconEmoji;
    }

    public String getFormattedDate() {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            Date date = inputFormat.parse(day);
            SimpleDateFormat outputFormat = new SimpleDateFormat("E, dd/MM", new Locale("pt", "BR"));
            return outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return day;
        }
    }

    public String getTemperatureRange() {
        return "Min: " + numberFormat.format(minTemp) + "°C | Max: " + numberFormat.format(maxTemp) + "°C";
    }

    public String getHumidityString() {
        return "Umidade: " + numberFormat.format(humidity) + "%";
    }

    public String getConditionAndIcon() {

        return iconEmoji + " " + description;
    }
}
