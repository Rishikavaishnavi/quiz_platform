package com.example.quizplatform;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword;
    Button btnRegister;

    DBHelper dbHelper;
    String role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnRegister = findViewById(R.id.btnRegister);

        dbHelper = new DBHelper(this);

        role = getIntent().getStringExtra("role");

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if(name.isEmpty() || email.isEmpty() || password.isEmpty()){

                Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();

            values.put("name",name);
            values.put("email",email);
            values.put("password",password);
            values.put("role",role);

            long result = db.insert("users",null,values);

            if(result!=-1){

                Toast.makeText(this,"Registration Successful",Toast.LENGTH_SHORT).show();

                startActivity(new Intent(RegisterActivity.this,
                        LoginActivity.class)
                        .putExtra("role",role));

                finish();

            }else{

                Toast.makeText(this,"Registration Failed",Toast.LENGTH_SHORT).show();

            }

        });

    }

}
