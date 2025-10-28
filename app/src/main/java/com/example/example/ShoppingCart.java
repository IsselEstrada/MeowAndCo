package com.example.example;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private static ShoppingCart instance;
    private List<Item> items;
    private SharedPreferences prefs;
    private Gson gson;

    private static final String PREF_NAME = "cart_prefs";
    private static final String KEY_CART = "cart_items";

    private ShoppingCart(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
        loadCart();
    }

    public static void init(Context context) {
        if (instance == null) {
            instance = new ShoppingCart(context.getApplicationContext());
        }
    }

    public static ShoppingCart getInstance() {
        if (instance == null)
            throw new IllegalStateException("ShoppingCart not initialized. Call ShoppingCart.init(context) first.");
        return instance;
    }

    private void loadCart() {
        String json = prefs.getString(KEY_CART, null);
        if (json != null) {
            Type listType = new TypeToken<List<Item>>() {}.getType();
            items = gson.fromJson(json, listType);
        } else {
            items = new ArrayList<>();
        }
    }

    private void saveCart() {
        String json = gson.toJson(items);
        prefs.edit().putString(KEY_CART, json).apply();
    }

    public List<Item> getItems() {
        return items;
    }

    public boolean addItem(Item item) {
        int count = 0;
        for (Item i : items) {
            if (i.getName().equals(item.getName())) count++;
        }

        if (count >= 10) {
            return false;
        }

        items.add(item);
        saveCart();
        return true;
    }

    public void removeItem(Item item) {
        items.remove(item);
        saveCart();
    }

    public void clear() {
        items.clear();
        saveCart();
    }

    public int getTotalCount() {
        return items.size();
    }

    public double getSubtotal() {
        double sum = 0;
        for (Item i : items) sum += i.getPrice();
        return sum;
    }
}
