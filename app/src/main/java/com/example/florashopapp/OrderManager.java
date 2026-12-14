package com.example.florashopapp;

import android.content.Context;
import android.content.SharedPreferences;

public class OrderManager {

    private static final String PREFS =
            "FloraOrders";

    private static final String KEY_ORDERS =
            "orders";

    public static void saveOrder(
            Context context,
            String order
    ) {

        SharedPreferences prefs =
                context.getSharedPreferences(
                        PREFS,
                        Context.MODE_PRIVATE
                );

        String existing =
                prefs.getString(
                        KEY_ORDERS,
                        ""
                );

        existing += order + "\n\n";

        prefs.edit()
                .putString(
                        KEY_ORDERS,
                        existing
                )
                .apply();
    }

    public static String getOrders(
            Context context
    ) {

        SharedPreferences prefs =
                context.getSharedPreferences(
                        PREFS,
                        Context.MODE_PRIVATE
                );

        return prefs.getString(
                KEY_ORDERS,
                "Hakuna oda zilizohifadhiwa."
        );
    }
}
