package com.example.example;

import com.example.example.R;

public class Item {
    private String name;
    private double price;
    private int imageResId;

    public Item(String name, double price, int imageResId){
        this.name = name;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getName(){ return name; }
    public double getPrice(){ return price; }
    public int getImageResId(){ return imageResId; }

    // 6 sample products
    public static Item[] sampleItems(){
        return new Item[]{
                new Item("Brush", 150, R.drawable.brush),
                new Item("Tent", 270, R.drawable.catent),
                new Item("Automatic feeder", 720, R.drawable.catfeeder),
                new Item("Water fountain", 470, R.drawable.catfountain),
                new Item("Catnip", 120, R.drawable.catnip),
                new Item("Bubble backpack", 350, R.drawable.catpack),
                new Item("Collar", 200, R.drawable.catpack)
        };
    }
}
