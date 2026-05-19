package com.alondra.proyectofinalcarlosd.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.alondra.proyectofinalcarlosd.R;
import com.alondra.proyectofinalcarlosd.data.DatabaseHelper;

public class LoginActivity extends Activity {
    public static final String EXTRA_USERNAME = "com.alondra.proyectofinalcarlosd.USERNAME";

    private DatabaseHelper databaseHelper;
    private EditText usernameInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);
        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        Button loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(view -> login());
    }

    private void login() {
        String username = clean(usernameInput);
        String password = clean(passwordInput);

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Username and password are required.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!databaseHelper.authenticate(username, password)) {
            Toast.makeText(this, "Invalid username or password.", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, MenuActivity.class);
        intent.putExtra(EXTRA_USERNAME, username);
        startActivity(intent);
    }

    private String clean(EditText input) {
        return input.getText().toString().trim();
    }
}
