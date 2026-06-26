package com.example.quizplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView txtResult;
    Button btnFinish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        txtResult = findViewById(R.id.txtResult);
        btnFinish = findViewById(R.id.btnFinish);

        int score = getIntent().getIntExtra("score", 0);

        txtResult.setText("Your Score : " + score);

        btnFinish.setOnClickListener(v -> {

            Intent intent = new Intent(ResultActivity.this,
                    MainActivity.class);

            startActivity(intent);
            finish();

        });

    }
}