package com.webpage;

import org.junit.Assert;
import org.junit.Test;

public class ProductTest {

    @Test
    public void testGetters() {
        Product p = new Product("Book", 12.5);
        Assert.assertEquals("Book", p.getName());
        Assert.assertEquals(12.5, p.getPrice(), 0.0);
    }
}
