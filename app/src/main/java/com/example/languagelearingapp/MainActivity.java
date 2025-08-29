package com.example.languagelearningapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvWord, tvTranslation;
    private Button btnShowTranslation, btnNext;

    // Sample words
    private String[] words = {"Hello", "Thank you", "Good Morning", "Food", "Friend"};
    private String[] translations = {"नमस्ते", "धन्यवाद", "सुप्रभात", "भोजन", "मित्र"};

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWord = findViewById(R.id.tvWord);
        tvTranslation = findViewById(R.id.tvTranslation);
        btnShowTranslation = findViewById(R.id.btnShowTranslation);
        btnNext = findViewById(R.id.btnNext);

        // Show first word
        showWord();

        // Show translation button
        btnShowTranslation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvTranslation.setVisibility(View.VISIBLE);
            }
        });

        // Next word button
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex + 1) % words.length;
                showWord();
            }
        });
    }

    private void showWord() {
        tvWord.setText(words[currentIndex]);
        tvTranslation.setText(translations[currentIndex]);
        tvTranslation.setVisibility(View.GONE); // hide translation initially
    }
}
