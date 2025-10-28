package com.example.example;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.example.R;
import com.example.example.ItemAdapter;
import com.example.example.Item;
import com.example.example.ShoppingCart;

import java.util.Arrays;

public class MenuActivity extends AppCompatActivity {
    RecyclerView rv;
    Button btnCart;
    TextView tvWelcome;

    @Override
    protected void onCreate(Bundle s){
        super.onCreate(s);
        setContentView(R.layout.activity_menu);

        rv = findViewById(R.id.rvItems);
        btnCart = findViewById(R.id.btnCart);
        tvWelcome = findViewById(R.id.tvWelcome);

        String name = getIntent().getStringExtra("studentName");
        tvWelcome.setText("Welcome, " + (name != null ? name : "student"));

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new ItemAdapter(Arrays.asList(Item.sampleItems()), this::updateCartCount));

        btnCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        updateCartCount();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartCount();
    }

    private void updateCartCount() {
        btnCart.setText("Cart (" + ShoppingCart.getInstance().getTotalCount() + ")");
    }
}
