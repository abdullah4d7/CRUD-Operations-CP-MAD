package com.example.crudoperationsdb;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    EditText email, password;
    Button signup;
    TextView signin;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        signup = findViewById(R.id.btnSignup);
        signin = findViewById(R.id.tvSignin);
        db = new DBHelper(this);

        signup.setOnClickListener(v -> {
            boolean inserted = db.insertUser(
                    email.getText().toString(),
                    password.getText().toString()
            );

            Toast.makeText(this,
                    inserted ? "Registered Successfully" : "User Exists",
                    Toast.LENGTH_SHORT).show();
        });

        signin.setOnClickListener(v ->
                startActivity(new Intent(this, SigninActivity.class)));
    }
}
