package com.example.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    TextView textViewQuestion, textViewProgress;
    ProgressBar progressBar;
    RadioGroup radioGroupOptions;
    RadioButton radioButton1, radioButton2, radioButton3, radioButton4;
    Button buttonSubmit, buttonNext;

    List<Question> questionList;
    int currentQuestionIndex = 0;
    int score = 0;
    boolean isAnswered = false;
    String userName = "";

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
        setContentView(R.layout.activity_quiz);

        textViewQuestion = findViewById(R.id.textViewQuestion);
        textViewProgress = findViewById(R.id.textViewProgress);
        progressBar = findViewById(R.id.progressBar);
        radioGroupOptions = findViewById(R.id.radioGroupOptions);
        radioButton1 = findViewById(R.id.radioButton1);
        radioButton2 = findViewById(R.id.radioButton2);
        radioButton3 = findViewById(R.id.radioButton3);
        radioButton4 = findViewById(R.id.radioButton4);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonNext = findViewById(R.id.buttonNext);

        userName = getIntent().getStringExtra("USERNAME");

        questionList = new ArrayList<>();
        questionList.add(new Question(
                "What is the capital of Australia?",
                new String[]{"Sydney", "Melbourne", "Canberra", "Perth"},
                2
        ));
        questionList.add(new Question(
                "Which language is used in Android Studio for this task?",
                new String[]{"Python", "Java", "PHP", "Swift"},
                1
        ));
        questionList.add(new Question(
                "Which view is used for single-choice answers?",
                new String[]{"TextView", "ListView", "RadioGroup", "ImageView"},
                2
        ));
        questionList.add(new Question(
                "Which component shows quiz progress?",
                new String[]{"EditText", "ProgressBar", "Toast", "Intent"},
                1
        ));
        questionList.add(new Question(
                "What button moves to the next question?",
                new String[]{"Submit", "Finish", "Next", "Back"},
                2
        ));

        loadQuestion();

        buttonNext.setEnabled(false);

        buttonSubmit.setOnClickListener(v -> checkAnswer());

        buttonNext.setOnClickListener(v -> {
            currentQuestionIndex++;

            if (currentQuestionIndex < questionList.size()) {
                loadQuestion();
            } else {
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("USERNAME", userName);
                intent.putExtra("SCORE", score);
                intent.putExtra("TOTAL", questionList.size());
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestion() {
        isAnswered = false;
        radioGroupOptions.clearCheck();

        resetOptionColors();
        enableOptions(true);

        Question currentQuestion = questionList.get(currentQuestionIndex);

        textViewQuestion.setText(currentQuestion.getQuestionText());
        radioButton1.setText(currentQuestion.getOptions()[0]);
        radioButton2.setText(currentQuestion.getOptions()[1]);
        radioButton3.setText(currentQuestion.getOptions()[2]);
        radioButton4.setText(currentQuestion.getOptions()[3]);

        progressBar.setProgress(currentQuestionIndex + 1);
        textViewProgress.setText("Question " + (currentQuestionIndex + 1) + " of " + questionList.size());

        buttonNext.setEnabled(false);
    }

    private void checkAnswer() {
        if (isAnswered) {
            return;
        }

        int selectedId = radioGroupOptions.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        isAnswered = true;
        buttonNext.setEnabled(true);
        enableOptions(false);

        int selectedIndex = -1;

        if (selectedId == R.id.radioButton1) selectedIndex = 0;
        if (selectedId == R.id.radioButton2) selectedIndex = 1;
        if (selectedId == R.id.radioButton3) selectedIndex = 2;
        if (selectedId == R.id.radioButton4) selectedIndex = 3;

        int correctIndex = questionList.get(currentQuestionIndex).getCorrectAnswerIndex();

        RadioButton[] buttons = {radioButton1, radioButton2, radioButton3, radioButton4};

        buttons[correctIndex].setBackgroundColor(Color.GREEN);

        if (selectedIndex != correctIndex) {
            buttons[selectedIndex].setBackgroundColor(Color.RED);
        } else {
            score++;
        }
    }

    private void enableOptions(boolean enable) {
        radioButton1.setEnabled(enable);
        radioButton2.setEnabled(enable);
        radioButton3.setEnabled(enable);
        radioButton4.setEnabled(enable);
    }

    private void resetOptionColors() {
        radioButton1.setBackgroundColor(Color.TRANSPARENT);
        radioButton2.setBackgroundColor(Color.TRANSPARENT);
        radioButton3.setBackgroundColor(Color.TRANSPARENT);
        radioButton4.setBackgroundColor(Color.TRANSPARENT);
    }
}