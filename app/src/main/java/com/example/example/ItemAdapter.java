package com.example.example;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.example.R;
import com.example.example.Item;
import com.example.example.ShoppingCart;

import java.text.DecimalFormat;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.VH> {
    private final List<Item> items;
    private final Runnable onCartUpdated;

    public ItemAdapter(List<Item> items, Runnable onCartUpdated){
        this.items = items;
        this.onCartUpdated = onCartUpdated;
    }

    @Override
    public VH onCreateViewHolder(ViewGroup parent, int viewType){
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH h, int pos){
        Item it = items.get(pos);
        h.name.setText(it.getName());
        h.price.setText(new DecimalFormat("$#.00").format(it.getPrice()));
        h.image.setImageResource(it.getImageResId());

        h.add.setOnClickListener(v -> {
            boolean added = ShoppingCart.getInstance().addItem(it);
            if (added) {
                Toast.makeText(v.getContext(),
                        it.getName() + " added to cart",
                        Toast.LENGTH_SHORT).show();
                onCartUpdated.run();
            } else {
                Toast.makeText(v.getContext(),
                        "You have reached the limit",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount(){ return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView name, price;
        Button add;
        ImageView image;

        VH(View v){
            super(v);
            name = v.findViewById(R.id.tvItemName);
            price = v.findViewById(R.id.tvItemPrice);
            add = v.findViewById(R.id.btnAdd);
            image = v.findViewById(R.id.imgItem);
        }
    }
}
