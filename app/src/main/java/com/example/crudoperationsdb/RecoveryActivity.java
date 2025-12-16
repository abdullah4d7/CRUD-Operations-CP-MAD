package com.example.crudoperationsdb;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class RecoveryActivity extends AppCompatActivity {

    EditText email, newPassword;
    Button reset, delete;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recovery);

        email = findViewById(R.id.etEmail);
        newPassword = findViewById(R.id.etNewPassword);
        reset = findViewById(R.id.btnReset);
        delete = findViewById(R.id.btnDelete);
        db = new DBHelper(this);

        reset.setOnClickListener(v -> {
            if (db.checkEmail(email.getText().toString())) {
                db.updatePassword(email.getText().toString(),
                        newPassword.getText().toString());
                Toast.makeText(this, "Password Updated", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Email Not Found", Toast.LENGTH_SHORT).show();
            }
        });

        delete.setOnClickListener(v -> {
            boolean deleted = db.deleteUser(email.getText().toString());
            Toast.makeText(this,
                    deleted ? "Account Deleted" : "Email Not Found",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
