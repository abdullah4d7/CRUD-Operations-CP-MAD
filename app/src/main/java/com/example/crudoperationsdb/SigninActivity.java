package com.example.crudoperationsdb;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SigninActivity extends AppCompatActivity {

    EditText email, password;
    Button signin, recovery;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        signin = findViewById(R.id.btnSignin);
        recovery = findViewById(R.id.btnRecovery);
        db = new DBHelper(this);

        signin.setOnClickListener(v -> {
            boolean valid = db.checkUser(
                    email.getText().toString(),
                    password.getText().toString()
            );

            Toast.makeText(this,
                    valid ? "Signed In" : "Invalid Credentials",
                    Toast.LENGTH_SHORT).show();
        });

        recovery.setOnClickListener(v ->
                startActivity(new Intent(this, RecoveryActivity.class)));
    }
}
