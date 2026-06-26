package com.example.quizplatform;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateQuizActivity extends AppCompatActivity {

    EditText etQuestion, etOption1, etOption2, etOption3, etOption4, etAnswer;
    Button btnSaveQuiz;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_quiz);

        etQuestion = findViewById(R.id.etQuestion);
        etOption1 = findViewById(R.id.etOption1);
        etOption2 = findViewById(R.id.etOption2);
        etOption3 = findViewById(R.id.etOption3);
        etOption4 = findViewById(R.id.etOption4);
        etAnswer = findViewById(R.id.etAnswer);

        btnSaveQuiz = findViewById(R.id.btnSaveQuiz);

        dbHelper = new DBHelper(this);

        btnSaveQuiz.setOnClickListener(v -> {

            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();

            values.put("question", etQuestion.getText().toString());
            values.put("option1", etOption1.getText().toString());
            values.put("option2", etOption2.getText().toString());
            values.put("option3", etOption3.getText().toString());
            values.put("option4", etOption4.getText().toString());
            values.put("answer", etAnswer.getText().toString());

            long result = db.insert("quiz", null, values);

            if(result != -1){

                Toast.makeText(this,"Quiz Saved Successfully",Toast.LENGTH_SHORT).show();

                etQuestion.setText("");
                etOption1.setText("");
                etOption2.setText("");
                etOption3.setText("");
                etOption4.setText("");
                etAnswer.setText("");

            }else{

                Toast.makeText(this,"Failed to Save Quiz",Toast.LENGTH_SHORT).show();

            }

        });

    }
}