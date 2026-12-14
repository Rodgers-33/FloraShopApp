package com.example.florashopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        TextView orderSummaryText =
                findViewById(R.id.orderSummaryText);

        String summary = "🧾 Muhtasari wa Oda\n\n";

        int grandTotal = 0;

        for (CartItem item : CartManager.cartItems) {

            String name =
                    item.getProduct().getName();

            int quantity =
                    item.getQuantity();

            int total =
                    item.getTotalPrice();

            summary += name
                    + " x"
                    + quantity
                    + " = "
                    + total
                    + " TZS\n";

            grandTotal += total;
        }

        summary += "\n💰 Jumla Kuu: "
                + grandTotal
                + " TZS";

        orderSummaryText.setText(summary);

        EditText nameInput =
                findViewById(R.id.nameInput);

        EditText phoneInput =
                findViewById(R.id.phoneInput);

        EditText addressInput =
                findViewById(R.id.addressInput);

        Button confirmBtn =
                findViewById(R.id.confirmBtn);

        final int finalGrandTotal = grandTotal;

        confirmBtn.setOnClickListener(v -> {

            String name =
                    nameInput.getText().toString();

            String phone =
                    phoneInput.getText().toString();

            String address =
                    addressInput.getText().toString();

            if (name.isEmpty()
                    || phone.isEmpty()
                    || address.isEmpty()) {

                Toast.makeText(
                        this,
                        "Tafadhali jaza taarifa zako zote",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Intent intent =
                    new Intent(
                            CheckoutActivity.this,
                            ConfirmationActivity.class
                    );

            intent.putExtra(
                    "name",
                    name
            );

            intent.putExtra(
                    "total",
                    finalGrandTotal
            );

            String order = "";

            for (CartItem item : CartManager.cartItems) {

                order += item.getProduct().getName()
                        + " x"
                        + item.getQuantity()
                        + "\n";
            }

            order += "\nMteja: "
                    + name;

            order += "\nJumla: "
                    + finalGrandTotal
                    + " TZS";

            OrderManager.saveOrder(
                    this,
                    order
            );

            CartManager.cartItems.clear();

            startActivity(intent);

            finish();
        });
    }
}
