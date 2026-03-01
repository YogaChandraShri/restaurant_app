package com.example.mob_application3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;
import android.util.SparseBooleanArray;


public class MenuActivity extends AppCompatActivity {

    ListView menuListView;
    ArrayList<String>selectedItems = new ArrayList<>();
    int totalAmount = 0;

    Map<String, String[]>menuMap = new HashMap<>();
    Map<String, Integer>priceMap = new HashMap<>();
    ArrayList<String>menuItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        menuListView = findViewById(R.id.menuListView);
        Button addToCart = findViewById(R.id.button);

        String restaurant = getIntent().getStringExtra("restaurantName");

        // Define menus
        menuMap.put("Spicy Bite", new String[]{"Chicken Roll - 100", "Fried Rice - 80", "Momos - 90"});
        menuMap.put("Veg Delight", new String[]{"Paneer Tikka - 120", "Veg Biryani - 100", "Dosa - 60"});
        menuMap.put("Pizza World", new String[]{"Margherita - 150", "Farmhouse - 200", "Cheese Burst - 180"});

        menuItems = new ArrayList<>(Arrays.asList(menuMap.getOrDefault(restaurant, new String[]{})));

        // Extract price
        for (String item : menuItems) {
            String[] parts = item.split(" - ");
            priceMap.put(parts[0], Integer.parseInt(parts[1]));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_multiple_choice, menuItems);
        menuListView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        menuListView.setAdapter(adapter);

        addToCart.setOnClickListener(v -> {
            SparseBooleanArray checked = menuListView.getCheckedItemPositions();
            totalAmount = 0;
            selectedItems.clear();

            for (int i = 0; i<menuItems.size(); i++) {
                if (checked.get(i)) {
                    String itemName = menuItems.get(i).split(" - ")[0];
                    selectedItems.add(itemName);
                    totalAmount += priceMap.get(itemName);
                }
            }

            Intent intent = new Intent(MenuActivity.this, OrderConfirmationActivity.class);
            intent.putExtra("totalAmount", totalAmount);
            startActivity(intent);
        });
    }
}
