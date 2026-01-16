package com.example.educationalapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    Spinner languageSP, textSizeSP;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        // Initialize views
        languageSP = findViewById(R.id.languageSP);
        textSizeSP = findViewById(R.id.textSizeSP);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("UserSettings", MODE_PRIVATE);
        editor = sharedPreferences.edit();

        // Spinner data
        String[] languages = {"English", "Arabic"};
        String[] textSizes = {"Small", "Medium", "Large"};

        // Language spinner adapter
        ArrayAdapter<String> languageAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                languages
        );
        languageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        languageSP.setAdapter(languageAdapter);

        // Text size spinner adapter
        ArrayAdapter<String> sizeAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                textSizes
        );
        sizeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        textSizeSP.setAdapter(sizeAdapter);

        // Load saved preferences
        loadPreferences();

        // Language spinner listener
        languageSP.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                editor.putString("language", languages[position]);
                editor.apply();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Text size spinner listener
        textSizeSP.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                editor.putString("textSize", textSizes[position]);
                editor.apply();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    // Load saved preferences and set spinner selections
    private void loadPreferences() {
        String language = sharedPreferences.getString("language", "English");
        String textSize = sharedPreferences.getString("textSize", "Medium");

        languageSP.setSelection(language.equals("Arabic") ? 1 : 0);

        if (textSize.equals("Small")) {
            textSizeSP.setSelection(0);
        } else if (textSize.equals("Medium")) {
            textSizeSP.setSelection(1);
        } else {
            textSizeSP.setSelection(2);
        }
    }
}