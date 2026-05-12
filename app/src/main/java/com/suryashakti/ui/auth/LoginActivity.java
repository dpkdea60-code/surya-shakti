package com.suryashakti.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.ui.main.MainActivity;

public class LoginActivity extends AppCompatActivity {
    private StorageManager s;
    private EditText email, pass;
    private Button btn, btnD;
    private TextView err;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);
        s = StorageManager.get(this);
        if (s.getUser() != null) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }
        email = findViewById(R.id.loginEmail);
        pass = findViewById(R.id.loginPassword);
        btn = findViewById(R.id.btnLogin);
        btnD = findViewById(R.id.btnDemo);
        err = findViewById(R.id.txtError);

        btn.setOnClickListener(v -> {
            String e = email.getText().toString().trim();
            String pw = pass.getText().toString().trim();
            if (e.isEmpty() || pw.isEmpty()) {
                err.setText(R.string.error_fill_fields);
                err.setVisibility(View.VISIBLE);
                return;
            }
            btn.setEnabled(false);
            btn.setText(R.string.signing_in);
            new Handler().postDelayed(() -> {
                if (s.login(e, pw)) {
                    startActivity(new Intent(this, MainActivity.class));
                    finish();
                } else {
                    err.setText(R.string.error_invalid_credentials);
                    err.setVisibility(View.VISIBLE);
                    btn.setEnabled(true);
                    btn.setText(R.string.sign_in);
                }
            }, 800);
        });

        btnD.setOnClickListener(v -> {
            btnD.setEnabled(false);
            btnD.setText(R.string.logging_in_demo);
            new Handler().postDelayed(() -> {
                s.login(getString(R.string.demo_email), getString(R.string.demo_password));
                startActivity(new Intent(this, MainActivity.class));
                finish();
            }, 500);
        });
    }
}