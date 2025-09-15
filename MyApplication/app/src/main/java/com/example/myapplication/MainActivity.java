package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    String[] massUnits = {"Килограммы", "Граммы", "Фунты", "Тонны"};
    double convertMass(double value, String from, String to) {
        switch (from) {
            case "Граммы": value /= 1000; break;
            case "Фунты": value *= 0.453592; break;
            case "Тонны": value *= 1000; break;
        }
        switch (to) {
            case "Граммы": value *= 1000; break;
            case "Фунты": value /= 0.453592; break;
            case "Тонны": value /= 1000; break;
        }
        return value;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText valueEdit = findViewById(R.id.value);
        Spinner spinnerFirst = findViewById(R.id.spinnerFirst);
        Spinner spinnerSecond = findViewById(R.id.spinnerSecond);
        Button button = findViewById(R.id.button);
        TextView resultText = findViewById(R.id.textView4);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, massUnits);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFirst.setAdapter(adapter);
        spinnerSecond.setAdapter(adapter);

        button.setOnClickListener(v -> {
            try {
                double inputVal = Double.parseDouble(valueEdit.getText().toString());

                String fromUnit = spinnerFirst.getSelectedItem().toString();
                String toUnit = spinnerSecond.getSelectedItem().toString();
                double result = convertMass(inputVal, fromUnit, toUnit);
                resultText.setText(String.format("%.3f %s", result, toUnit));
                if (inputVal<0)
                {
                    resultText.setText("Значение не должно быть отрицательным");
                }
            } catch (Exception e) {
                resultText.setText("Ошибка ввода");
            }
        });
    }
}