package StackCollectionTest;

import org.junit.jupiter.api.Test;
import stackCollection.StackCollection;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StackCollectionTest {
    @Test
    public void testThatIsEmpty(){
        StackCollection stack = new StackCollection();
        assertTrue(stack.isEmpty());
    }
    @Test
    public void testThatIPushx_ItIsNotEmpty(){
        StackCollection stack = new StackCollection();
        stack.push("mango");
        assertFalse(stack.isEmpty());


    }


}