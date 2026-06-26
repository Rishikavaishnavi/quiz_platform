package com.example.quizplatform;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView txtQuestion;
    RadioButton rb1, rb2, rb3, rb4;
    RadioGroup radioGroup;
    Button btnNext;

    DBHelper dbHelper;
    Cursor cursor;

    int score = 0;

    String correctAnswer = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtQuestion = findViewById(R.id.txtQuestion);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        rb4 = findViewById(R.id.rb4);
        radioGroup = findViewById(R.id.radioGroup);
        btnNext = findViewById(R.id.btnNext);

        dbHelper = new DBHelper(this);

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        cursor = db.rawQuery("SELECT * FROM quiz", null);

        loadQuestion();

        btnNext.setOnClickListener(v -> {

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if(selectedId != -1){

                RadioButton selected = findViewById(selectedId);

                if(selected.getText().toString().equals(correctAnswer)){
                    score++;
                }

            }

            if(cursor.moveToNext()){

                showQuestion();

            }else{

                ContentValues values = new ContentValues();
                values.put("studentEmail","student");
                values.put("score",score);

                db.insert("results",null,values);

                Intent intent = new Intent(
                        QuizActivity.this,
                        ResultActivity.class);

                intent.putExtra("score",score);

                startActivity(intent);

                finish();

            }

        });

    }

    private void loadQuestion(){

        if(cursor.moveToFirst()){

            showQuestion();

        }

    }

    private void showQuestion(){

        txtQuestion.setText(cursor.getString(1));

        rb1.setText(cursor.getString(2));
        rb2.setText(cursor.getString(3));
        rb3.setText(cursor.getString(4));
        rb4.setText(cursor.getString(5));

        correctAnswer = cursor.getString(6);

        radioGroup.clearCheck();

    }

}