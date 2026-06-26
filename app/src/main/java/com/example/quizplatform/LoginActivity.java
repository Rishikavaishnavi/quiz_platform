package com.example.quizplatform;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnRegister;

    DBHelper dbHelper;
    String role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        dbHelper = new DBHelper(this);

        role = getIntent().getStringExtra("role");

        btnRegister.setOnClickListener(view -> {

            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            intent.putExtra("role", role);
            startActivity(intent);

        });

        btnLogin.setOnClickListener(view -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            SQLiteDatabase db = dbHelper.getReadableDatabase();

            Cursor cursor = db.rawQuery(
                    "SELECT * FROM users WHERE email=? AND password=?",
                    new String[]{email, password});

            if(cursor.moveToFirst()){

                String userRole = cursor.getString(4);

                if(userRole.equals("Professor")){

                    startActivity(new Intent(LoginActivity.this,
                            ProfessorDashboardActivity.class));

                }else{

                    startActivity(new Intent(LoginActivity.this,
                            StudentDashboardActivity.class));

                }

                finish();

            }else{

                Toast.makeText(this,
                        "Invalid Email or Password",
                        Toast.LENGTH_SHORT).show();

            }

            cursor.close();

        });

    }

}