package chatgpt;

import edu.utdallas.stack.Stack; 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    private Stack stack;

    @BeforeEach
    void setUp() {
        stack = new Stack(3);
    }

    @Test
    void testPushAndPeek() {
        stack.push(10);
        stack.push(20);
        assertEquals(20, stack.peek(), "Peek should return the top element (20)");
        assertEquals(2, stack.size(), "Stack size should be 2 after pushing two elements");
    }

    @Test
    void testPop() {
        stack.push(5);
        stack.push(15);
        assertEquals(15, stack.pop(), "Pop should return the last pushed element (15)");
        assertEquals(1, stack.size(), "Stack size should decrease after pop");
    }

    @Test
    void testIsEmptyInitially() {
        assertTrue(stack.isEmpty(), "Stack should be empty initially");
    }

    @Test
    void testIsEmptyAfterPushAndPop() {
        stack.push(100);
        stack.pop();
        assertTrue(stack.isEmpty(), "Stack should be empty after pushing and popping one element");
    }

    @Test
    void testIsFull() {
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertTrue(stack.isFull(), "Stack should be full after reaching capacity");
    }

    @Test
    void testPushBeyondCapacityThrowsException() {
        stack.push(1);
        stack.push(2);
        stack.push(3);
        Exception ex = assertThrows(IllegalStateException.class, () -> stack.push(4));
        assertEquals("Stack is full", ex.getMessage());
    }

    @Test
    void testPopFromEmptyStackThrowsException() {
        Exception ex = assertThrows(IllegalStateException.class, () -> stack.pop());
        assertEquals("Stack is empty", ex.getMessage());
    }

    @Test
    void testPeekFromEmptyStackThrowsException() {
        Exception ex = assertThrows(IllegalStateException.class, () -> stack.peek());
        assertEquals("Stack is empty", ex.getMessage());
    }

    @Test
    void testSizeIncrementsAndDecrementsCorrectly() {
        assertEquals(0, stack.size());
        stack.push(1);
        assertEquals(1, stack.size());
        stack.push(2);
        assertEquals(2, stack.size());
        stack.pop();
        assertEquals(1, stack.size());
    }
}