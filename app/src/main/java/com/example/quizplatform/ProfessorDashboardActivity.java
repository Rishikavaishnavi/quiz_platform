package com.example.quizplatform;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfessorDashboardActivity extends AppCompatActivity {

    Button btnCreateQuiz, btnViewResults, btnDeleteQuiz, btnLogout;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_professor_dashboard);

        btnCreateQuiz = findViewById(R.id.btnCreateQuiz);
        btnViewResults = findViewById(R.id.btnViewResults);
        btnDeleteQuiz = findViewById(R.id.btnDeleteQuiz);
        btnLogout = findViewById(R.id.btnLogout);

        dbHelper = new DBHelper(this);

        // Create Quiz
        btnCreateQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ProfessorDashboardActivity.this,
                    CreateQuizActivity.class);

            startActivity(intent);
        });


        // Delete Quiz
        btnDeleteQuiz.setOnClickListener(v -> {

            SQLiteDatabase db = dbHelper.getWritableDatabase();

            db.execSQL("DELETE FROM quiz");

            Toast.makeText(
                    ProfessorDashboardActivity.this,
                    "Quiz Deleted Successfully",
                    Toast.LENGTH_SHORT
            ).show();

        });

        // Logout
        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfessorDashboardActivity.this,
                    MainActivity.class);

            startActivity(intent);
            finish();

        });

    }
}