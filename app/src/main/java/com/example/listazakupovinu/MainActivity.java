package com.example.listazakupovinu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editTextItem;
    private Button buttonAddItem, buttonViewList;
    private LinearLayout linearLayoutItems;
    private TextView textViewPurchased, textViewNotPurchased;  // TextViews for displaying items
    private ArrayList<String> itemsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextItem = findViewById(R.id.editTextItem);
        buttonAddItem = findViewById(R.id.buttonAddItem);
        buttonViewList = findViewById(R.id.buttonViewList);
        linearLayoutItems = findViewById(R.id.linearLayoutItems);
        textViewPurchased = findViewById(R.id.textViewPurchased);
        textViewNotPurchased = findViewById(R.id.textViewNotPurchased);

        itemsList = new ArrayList<>();

        buttonAddItem.setOnClickListener(v -> {
            String itemText = editTextItem.getText().toString().trim();
            if (!itemText.isEmpty()) {
                itemsList.add(itemText);
                editTextItem.setText("");
                displayItems();
            } else {
                Toast.makeText(MainActivity.this, "Unesite stavku!", Toast.LENGTH_SHORT).show();
            }
        });

        buttonViewList.setOnClickListener(v -> displayPurchasedItems());
    }
    private void displayItems() {
        linearLayoutItems.removeAllViews();

        for (String item : itemsList) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(item);
            linearLayoutItems.addView(checkBox);
        }
    }

    private void displayPurchasedItems() {
        StringBuilder purchasedItems = new StringBuilder("Kupljeno:\n");
        StringBuilder nonPurchasedItems = new StringBuilder("Niste kupili:\n");

        for (int i = 0; i < linearLayoutItems.getChildCount(); i++) {
            CheckBox checkBox = (CheckBox) linearLayoutItems.getChildAt(i);
            if (checkBox.isChecked()) {
                purchasedItems.append(checkBox.getText().toString()).append("\n");
            } else {
                nonPurchasedItems.append(checkBox.getText().toString()).append("\n");
            }
        }

        textViewPurchased.setText(purchasedItems.toString());
        textViewNotPurchased.setText(nonPurchasedItems.toString());
    }
}
