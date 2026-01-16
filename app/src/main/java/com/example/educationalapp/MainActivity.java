package com.example.educationalapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView titleTV, contentTV, infoTV;
    Button settingsBTN;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        titleTV = findViewById(R.id.titleTV);
        contentTV = findViewById(R.id.contentTV);
        infoTV = findViewById(R.id.infoTV);
        settingsBTN = findViewById(R.id.settingsBTN);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("UserSettings", MODE_PRIVATE);

        // Open SettingsActivity
        settingsBTN.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload preferences when returning from Settings
        loadPreferences();
    }

    // Load and apply saved preferences
    private void loadPreferences() {
        String language = sharedPreferences.getString("language", "English");
        String textSize = sharedPreferences.getString("textSize", "Medium");

        updateLanguage(language);
        updateTextSize(textSize);
    }

    // Update language
    private void updateLanguage(String language) {
        if (language.equals("Arabic")) {
            titleTV.setText("تطبيق تعليمي");
            contentTV.setText("هذا درس تعليمي بسيط يشرح مفاهيم أساسية في الأندرويد.");
            infoTV.setText("يمكنك تغيير اللغة وحجم الخط من شاشة الإعدادات.");
            settingsBTN.setText("الإعدادات");
        } else {
            titleTV.setText("Educational App");
            contentTV.setText("This is a simple educational lesson explaining basic Android concepts.");
            infoTV.setText("You can change the language and text size from the settings screen.");
            settingsBTN.setText("Settings");
        }
    }

    // Update text size
    private void updateTextSize(String size) {
        if (size.equals("Small")) {
            contentTV.setTextSize(14);
        } else if (size.equals("Medium")) {
            contentTV.setTextSize(18);
        } else {
            contentTV.setTextSize(22);
        }
    }
}
