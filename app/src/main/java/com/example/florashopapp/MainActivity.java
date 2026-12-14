package com.example.florashopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.app.AlertDialog;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView =
                findViewById(R.id.recyclerView);

        Button cartBtn =
                findViewById(R.id.cartBtn);

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Nyanya", 500));
        products.add(new Product("Karoti", 500));
        products.add(new Product("Vitunguu", 500));

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        ProductAdapter adapter =
                new ProductAdapter(
                        this,
                        products,
                        product -> {

                            EditText input = new EditText(this);

                            new AlertDialog.Builder(this)
                                    .setTitle("Weka kiasi")

                                    .setView(input)

                                    .setPositiveButton("Sawa",
                                            (dialog, which) -> {

                                                String text =
                                                        input.getText().toString().trim();

                                                if (text.isEmpty()) {

                                                    Toast.makeText(
                                                            this,
                                                            "Weka kiasi kwanza",
                                                            Toast.LENGTH_SHORT
                                                    ).show();

                                                    return;
                                                }

                                                int quantity =
                                                        Integer.parseInt(text);

                                                if (quantity <= 0) {

                                                    Toast.makeText(
                                                            this,
                                                            "Kiasi lazima kiwe zaidi ya sifuri",
                                                            Toast.LENGTH_SHORT
                                                    ).show();

                                                    return;
                                                }

                                                boolean found = false;

                                                for (CartItem item : CartManager.cartItems) {

                                                    if (item.getProduct().getName()
                                                            .equals(product.getName())) {

                                                        item.increaseQuantity(quantity);

                                                        found = true;
                                                        break;
                                                    }
                                                }

                                                if (!found) {

                                                    CartManager.cartItems.add(
                                                            new CartItem(product, quantity)
                                                    );
                                                }

                                                Toast.makeText(
                                                        this,
                                                        product.getName()
                                                                + " added to cart",
                                                        Toast.LENGTH_SHORT
                                                ).show();
                                            })

                                    .setNegativeButton("Cancel", null)

                                    .show();
                        });

        recyclerView.setAdapter(adapter);

        Button ordersBtn =
                findViewById(R.id.ordersBtn);

        ordersBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            OrdersActivity.class
                    );

            startActivity(intent);

        });

        cartBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            CartActivity.class
                    );

            startActivity(intent);
        });
    }
}
