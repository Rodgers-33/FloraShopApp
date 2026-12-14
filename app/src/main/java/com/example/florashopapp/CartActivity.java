package com.example.florashopapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import android.app.AlertDialog;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.florashopapp.CartItem;

public class CartActivity extends AppCompatActivity {

    private Button removeBtn;
    private Button addMoreBtn;
    private Button checkoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);

        removeBtn = findViewById(R.id.removeBtn);
        addMoreBtn = findViewById(R.id.addMoreBtn);
        checkoutBtn = findViewById(R.id.checkoutBtn);


        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<CartItem> cart =
                CartManager.cartItems;
        TextView cartText = findViewById(R.id.cartText);

        addMoreBtn.setVisibility(View.VISIBLE);
        String result = "🛒 Kikapu chako:\n\n";

        int total = 0;

        for (CartItem item : cart) {

            String name = item.getProduct().getName();

            int unitPrice =
                    item.getProduct().getPrice();

            int quantity =
                    item.getQuantity();

            int totalPrice =
                    item.getTotalPrice();

            result += name
                    + " x"
                    + quantity
                    + "\nBei ya moja: "
                    + unitPrice
                    + "\nJumla: "
                    + totalPrice
                    + "\n\n";

            total += totalPrice;
        }

        result += "\n💰 Jumla: " + total;
        cartText.setText(result);

        if (!cart.isEmpty()) {
            removeBtn.setVisibility(View.VISIBLE);
        }

        removeBtn.setOnClickListener(v -> {
            if (cart != null && !cart.isEmpty()) {
                String[] itemNames = new String[cart.size()];
                for (int i = 0; i < cart.size(); i++) {
                    itemNames[i] = cart.get(i).getProduct().getName() + " (x" + cart.get(i).getQuantity() + ")";
                }

                new AlertDialog.Builder(this)
                        .setTitle("Bonyeza kuondoa bidhaa")
                        .setItems(itemNames, (dialog, which) -> {
                            cart.remove(which);
                            Toast.makeText(this, "Imeondolewa kwenye kikapu", Toast.LENGTH_SHORT).show();
                            
                            recreate();
                        })
                        .show();
            }
        });

        addMoreBtn.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, MainActivity.class);
            startActivity(intent);
        });

        checkoutBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            CartActivity.this,
                            CheckoutActivity.class
                    );

            startActivity(intent);
        });
    }
}
