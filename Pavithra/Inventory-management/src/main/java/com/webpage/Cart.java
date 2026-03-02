package com.webpage;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Product> items = new ArrayList<Product>();

    public void addProduct(Product p) {
        if (p != null) {
            items.add(p);
        }
    }

    public void removeProduct(Product p) {
        items.remove(p);
    }

    public double getTotal() {
        double total = 0.0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public int getItemCount() {
        return items.size();
    }
}
