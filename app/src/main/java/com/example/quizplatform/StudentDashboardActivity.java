package com.example.quizplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class StudentDashboardActivity extends AppCompatActivity {

    Button btnStartQuiz, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        btnStartQuiz = findViewById(R.id.btnStartQuiz);
        btnLogout = findViewById(R.id.btnLogout);

        btnStartQuiz.setOnClickListener(v -> {

            Intent intent = new Intent(
                    StudentDashboardActivity.this,
                    QuizActivity.class);

            startActivity(intent);

        });

        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    StudentDashboardActivity.this,
                    MainActivity.class);

            startActivity(intent);
            finish();

        });

    }
}