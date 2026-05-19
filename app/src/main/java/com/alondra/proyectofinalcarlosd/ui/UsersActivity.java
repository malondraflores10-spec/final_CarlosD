package com.alondra.proyectofinalcarlosd.ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.alondra.proyectofinalcarlosd.R;
import com.alondra.proyectofinalcarlosd.data.DatabaseHelper;

public class UsersActivity extends Activity {
    private DatabaseHelper databaseHelper;
    private EditText nameInput;
    private EditText usernameInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users);

        databaseHelper = new DatabaseHelper(this);
        String username = getIntent().getStringExtra(LoginActivity.EXTRA_USERNAME);
        if (username == null || username.trim().isEmpty()) {
            username = "unknown";
        }

        TextView currentUserText = findViewById(R.id.currentUserText);
        currentUserText.setText("User: " + username);

        nameInput = findViewById(R.id.nameInput);
        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        Button saveUserButton = findViewById(R.id.saveUserButton);
        Button backButton = findViewById(R.id.backButton);

        saveUserButton.setOnClickListener(view -> saveUser());
        backButton.setOnClickListener(view -> finish());
    }

    private void saveUser() {
        String name = clean(nameInput);
        String username = clean(usernameInput);
        String password = clean(passwordInput);

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "All user fields are required.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean saved = databaseHelper.createUser(name, username, password);
        if (!saved) {
            Toast.makeText(this, "User could not be saved. Username may already exist.", Toast.LENGTH_SHORT).show();
            return;
        }

        clearForm();
        Toast.makeText(this, "User saved.", Toast.LENGTH_SHORT).show();
    }

    private void clearForm() {
        nameInput.setText("");
        usernameInput.setText("");
        passwordInput.setText("");
        nameInput.requestFocus();
    }

    private String clean(EditText input) {
        return input.getText().toString().trim();
    }
}
