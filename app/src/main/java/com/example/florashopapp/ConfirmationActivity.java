package com.example.florashopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity
        extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_confirmation
        );

        TextView confirmationText =
                findViewById(
                        R.id.confirmationText
                );

        Button backBtn =
                findViewById(
                        R.id.backBtn
                );

        String customerName =
                getIntent().getStringExtra("name");

        int total =
                getIntent().getIntExtra(
                        "total",
                        0
                );

        confirmationText.setText(

                "✅ Oda Imepokelewa\n\n"
                        + "Asante "
                        + customerName
                        + "!\n\n"
                        + "Jumla: "
                        + total
                        + " TZS"
                        + "\n\nTutawasiliana nawe hivi karibuni."

        );

        backBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ConfirmationActivity.this,
                            MainActivity.class
                    );

            startActivity(intent);

            finish();

        });

    }

}
