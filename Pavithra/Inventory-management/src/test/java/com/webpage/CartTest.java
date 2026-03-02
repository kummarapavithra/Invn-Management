package com.webpage;

import org.junit.Assert;
import org.junit.Test;

public class CartTest {

    @Test
    public void testAddRemoveTotal() {
        Cart cart = new Cart();
        Product a = new Product("Pen", 1.5);
        Product b = new Product("Notebook", 3.0);

        cart.addProduct(a);
        cart.addProduct(b);
        Assert.assertEquals(2, cart.getItemCount());
        Assert.assertEquals(4.5, cart.getTotal(), 0.0);

        cart.removeProduct(a);
        Assert.assertEquals(1, cart.getItemCount());
        Assert.assertEquals(3.0, cart.getTotal(), 0.0);
    }
}
