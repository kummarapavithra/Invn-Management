package com.webpage;

import org.junit.Assert;
import org.junit.Test;

public class PaymentTest {

    @Test
    public void testProcessAndRefund() {
        Payment p = new Payment();
        Assert.assertEquals("PENDING", p.getStatus());

        boolean ok = p.processPayment(50.0);
        Assert.assertTrue(ok);
        Assert.assertEquals("PAID", p.getStatus());

        boolean refunded = p.refund(50.0);
        Assert.assertTrue(refunded);
        Assert.assertEquals("REFUNDED", p.getStatus());

        Payment failed = new Payment();
        boolean fail = failed.processPayment(0.0);
        Assert.assertFalse(fail);
        Assert.assertEquals("FAILED", failed.getStatus());
    }
}
