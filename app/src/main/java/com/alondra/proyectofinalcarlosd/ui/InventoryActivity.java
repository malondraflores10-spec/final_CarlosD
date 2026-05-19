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

public class InventoryActivity extends Activity {
    private DatabaseHelper databaseHelper;
    private String username;
    private EditText upcInput;
    private EditText descriptionInput;
    private EditText unitsInput;
    private EditText priceInput;
    private EditText sizeInput;
    private TextView itemCountText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory);

        databaseHelper = new DatabaseHelper(this);
        username = getIntent().getStringExtra(LoginActivity.EXTRA_USERNAME);
        if (username == null || username.trim().isEmpty()) {
            username = "unknown";
        }

        TextView currentUserText = findViewById(R.id.currentUserText);
        currentUserText.setText("User: " + username);
        itemCountText = findViewById(R.id.itemCountText);

        upcInput = findViewById(R.id.upcInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        unitsInput = findViewById(R.id.unitsInput);
        priceInput = findViewById(R.id.priceInput);
        sizeInput = findViewById(R.id.sizeInput);
        Button saveItemButton = findViewById(R.id.saveItemButton);
        Button backButton = findViewById(R.id.backButton);

        saveItemButton.setOnClickListener(view -> saveItem());
        backButton.setOnClickListener(view -> finish());
        updateItemCount();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateItemCount();
    }

    private void saveItem() {
        String upc = clean(upcInput);
        String description = clean(descriptionInput);
        String unitsText = clean(unitsInput);
        String priceText = clean(priceInput);
        String size = clean(sizeInput);

        if (TextUtils.isEmpty(upc)
                || TextUtils.isEmpty(description)
                || TextUtils.isEmpty(unitsText)
                || TextUtils.isEmpty(priceText)
                || TextUtils.isEmpty(size)) {
            Toast.makeText(this, "All item fields are required.", Toast.LENGTH_SHORT).show();
            return;
        }

        int units;
        double price;
        try {
            units = Integer.parseInt(unitsText);
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException exception) {
            Toast.makeText(this, "Units and price must be valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (units < 0 || price < 0) {
            Toast.makeText(this, "Units and price cannot be negative.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean saved = databaseHelper.createInventoryItem(username, upc, description, units, price, size);
        if (!saved) {
            Toast.makeText(this, "Item could not be saved. Check for duplicate UPC.", Toast.LENGTH_SHORT).show();
            return;
        }

        clearForm();
        updateItemCount();
        Toast.makeText(this, "Item saved.", Toast.LENGTH_SHORT).show();
    }

    private void updateItemCount() {
        if (itemCountText != null) {
            itemCountText.setText("Inventory records: " + databaseHelper.getInventoryItemCount());
        }
    }

    private void clearForm() {
        upcInput.setText("");
        descriptionInput.setText("");
        unitsInput.setText("");
        priceInput.setText("");
        sizeInput.setText("");
        upcInput.requestFocus();
    }

    private String clean(EditText input) {
        return input.getText().toString().trim();
    }
}
