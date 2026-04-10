package com.example.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class ResultActivity extends AppCompatActivity {

    TextView textViewResultMessage, textViewScore;
    Button buttonNewQuiz, buttonFinish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        boolean isDarkMode = sharedPreferences.getBoolean("darkMode", false);

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        textViewResultMessage = findViewById(R.id.textViewResultMessage);
        textViewScore = findViewById(R.id.textViewScore);
        buttonNewQuiz = findViewById(R.id.buttonNewQuiz);
        buttonFinish = findViewById(R.id.buttonFinish);

        String userName = getIntent().getStringExtra("USERNAME");
        int score = getIntent().getIntExtra("SCORE", 0);
        int total = getIntent().getIntExtra("TOTAL", 0);

        textViewResultMessage.setText("Congratulations, " + userName + "!");
        textViewScore.setText("Your score: " + score + "/" + total);

        buttonNewQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.putExtra("USERNAME", userName);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        buttonFinish.setOnClickListener(v -> finishAffinity());
    }
}