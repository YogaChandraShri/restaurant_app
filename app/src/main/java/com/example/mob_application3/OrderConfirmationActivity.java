package com.example.mob_application3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderConfirmationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);

        TextView msg = findViewById(R.id.txtOrderMsg);
        TextView total = findViewById(R.id.txtTotalAmount);

        int amount = getIntent().getIntExtra("totalAmount", 0);
        msg.setText("Your Order is Placed!");
        total.setText("Total Amount: ₹" + amount);
    }
}
