package com.alondra.proyectofinalcarlosd.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.alondra.proyectofinalcarlosd.R;

public class MenuActivity extends Activity {
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        username = getIntent().getStringExtra(LoginActivity.EXTRA_USERNAME);
        if (username == null || username.trim().isEmpty()) {
            username = "unknown";
        }

        TextView currentUserText = findViewById(R.id.currentUserText);
        currentUserText.setText("User: " + username);

        Button inventoryButton = findViewById(R.id.inventoryButton);
        Button usersButton = findViewById(R.id.usersButton);
        Button exitButton = findViewById(R.id.exitButton);

        inventoryButton.setOnClickListener(view -> openInventory());
        usersButton.setOnClickListener(view -> openUsers());
        exitButton.setOnClickListener(view -> finishAffinity());
    }

    private void openInventory() {
        Intent intent = new Intent(this, InventoryActivity.class);
        intent.putExtra(LoginActivity.EXTRA_USERNAME, username);
        startActivity(intent);
    }

    private void openUsers() {
        Intent intent = new Intent(this, UsersActivity.class);
        intent.putExtra(LoginActivity.EXTRA_USERNAME, username);
        startActivity(intent);
    }
}
