package com.example.example;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.example.R;
import com.example.example.Item;
import com.example.example.ShoppingCart;

import java.text.DecimalFormat;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {
    private final List<Item> items;
    private final Runnable onChanged;

    public CartAdapter(List<Item> items, Runnable onChanged){
        this.items = items;
        this.onChanged = onChanged;
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p, int vt){
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.cart_row, p, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH h, int pos){
        Item it = items.get(pos);
        h.name.setText(it.getName());
        h.price.setText(new DecimalFormat("$#.00").format(it.getPrice()));
        h.image.setImageResource(it.getImageResId());

        h.btnRemove.setOnClickListener(v -> {
            ShoppingCart.getInstance().removeItem(it);
            onChanged.run();
        });
    }

    @Override
    public int getItemCount(){ return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView name, price;
        ImageView image;
        Button btnRemove;

        VH(View v){
            super(v);
            name = v.findViewById(R.id.tvCartName);
            price = v.findViewById(R.id.tvCartPrice);
            image = v.findViewById(R.id.imgCartItem);
            btnRemove = v.findViewById(R.id.btnRemove);
        }
    }
}
