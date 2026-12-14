
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    App obj = new App();

    @Test
    public void testAddition() {
        assertEquals(30, obj.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, obj.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, obj.multiply(5, 4));
    }
}
