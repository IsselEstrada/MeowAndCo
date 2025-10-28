package com.example.example;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.example.R;
import com.example.example.CartAdapter;
import com.example.example.Item;
import com.example.example.ShoppingCart;

import java.text.DecimalFormat;
import java.util.List;

public class CartActivity extends AppCompatActivity {
    RecyclerView rv;
    TextView tvSubtotal, tvIva, tvTotal;
    Button btnPay, btnBack;
    CartAdapter adapter;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_cart);

        rv = findViewById(R.id.rvCart);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvIva = findViewById(R.id.tvIva);
        tvTotal = findViewById(R.id.tvTotal);
        btnPay = findViewById(R.id.btnPay);
        btnBack = findViewById(R.id.btnBack);

        List<Item> items = ShoppingCart.getInstance().getItems();
        adapter = new CartAdapter(items, this::refresh);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);


        btnPay.setOnClickListener(v -> {
            if (items.isEmpty()) {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Payment successful. Thank you!", Toast.LENGTH_LONG).show();
            ShoppingCart.getInstance().clear();
            finish();
        });

        btnBack.setOnClickListener(v -> finish());

        refresh();
    }

    private void refresh() {
        adapter.notifyDataSetChanged();
        double sub = ShoppingCart.getInstance().getSubtotal();
        double iva = sub * 0.16;
        double total = sub + iva;
        DecimalFormat df = new DecimalFormat("$#.00");

        tvSubtotal.setText("Subtotal: " + df.format(sub));
        tvIva.setText("IVA: " + df.format(iva));
        tvTotal.setText("Total: " + df.format(total));
    }
}
