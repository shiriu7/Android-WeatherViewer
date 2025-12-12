package com.deitel.weatherviewer;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class WeatherArrayAdapter extends ArrayAdapter<Weather> {

    private static class ViewHolder {
        MaterialCardView cardView;
        TextView dayTextView;
        TextView temperatureTextView;
        TextView humidityTextView;
    }

    public WeatherArrayAdapter(Context context, List<Weather> forecast) {
        super(context, -1, forecast);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Weather day = getItem(position);
        ViewHolder viewHolder;

        if (convertView == null) {
            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.list_item_weather, parent, false);

            viewHolder.cardView = convertView.findViewById(R.id.cardView);
            viewHolder.dayTextView = convertView.findViewById(R.id.dayTextView);
            viewHolder.temperatureTextView = convertView.findViewById(R.id.temperatureTextView);
            viewHolder.humidityTextView = convertView.findViewById(R.id.humidityTextView);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        int backgroundColor = getWeatherColor(day.description);
        viewHolder.cardView.setCardBackgroundColor(backgroundColor);

        viewHolder.dayTextView.setText(day.getFormattedDate() + " - " + day.getConditionAndIcon());
        viewHolder.temperatureTextView.setText(day.getTemperatureRange());
        viewHolder.humidityTextView.setText(day.getHumidityString());

        return convertView;
    }

    private int getWeatherColor(String description) {
        String lowerCaseDescription = description.toLowerCase();

        if (lowerCaseDescription.contains("trovoada") || lowerCaseDescription.contains("tempestade")) {
            return ContextCompat.getColor(getContext(), R.color.weather_thunderstorm);
        } else if (lowerCaseDescription.contains("neve")) {
            return ContextCompat.getColor(getContext(), R.color.weather_snow);
        } else if (lowerCaseDescription.contains("sol") && lowerCaseDescription.contains("chuva")) {
            return ContextCompat.getColor(getContext(), R.color.weather_sun_rain);
        } else if (lowerCaseDescription.contains("chuva") || lowerCaseDescription.contains("pancadas")) {
            return ContextCompat.getColor(getContext(), R.color.weather_rain);
        } else if (lowerCaseDescription.contains("sol")) {
            return ContextCompat.getColor(getContext(), R.color.weather_sun);
        } else if (lowerCaseDescription.contains("nublado" ) || lowerCaseDescription.contains("nuvens")) {
            return ContextCompat.getColor(getContext(), R.color.weather_cloudy);
        } else if (lowerCaseDescription.contains("neblina")) {
            return ContextCompat.getColor(getContext(), R.color.weather_fog);
        } else {
            return Color.WHITE;
        }
    }
}