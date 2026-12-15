package myStack;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    Stack myStack;

    @BeforeEach
    public void setup(){
        myStack = new Stack(5);
    }

    @Test
    public void testThatStackIsEmpty(){

        assertTrue(myStack.isEmpty());
    }

    @Test

    public void testthatOneElementIsPushedIntoTheStack_theStackSizeIncreasesByOne(){
        myStack.push("Slim");

        assertEquals(1, myStack.size());
    }

    @Test
    public void testthatTwoElementArePushedIntoTheStack_theStackSizeIncreasesByTwo(){
        myStack.push("Slim");
        myStack.push("Bolu");

        assertEquals(2, myStack.size());
    }


    @Test
    public void testthatOneElementIsPoppedOutFromTheStack_theStackSizeDecreasesByOne(){
        myStack.push("Slim");
        myStack.push("Slim");
        myStack.pop();

        assertEquals(1, myStack.size());
    }

    @Test
    public void testThatICanPushTwoAndPopTwoItems_theStackDecreaseByTwo(){
        myStack.push("Vision");
        myStack.push("Enouba");
        myStack.pop();
        myStack.pop();

        assertEquals(0, myStack.size());

    }

    @Test
    public void testThatFiveElementArePushedIntoTheStack_theStackIsFull(){
        myStack.push("Vision");
        myStack.push("Vision");
        myStack.push("Enouba");
        myStack.push("Vision");
        myStack.push("Enouba");

        assertEquals(5, myStack.size());

    }

    @Test
    public void testThatFiveElementArePushedIntoTheStack_theStackIsFjull() {
        myStack.push("Vision");
        myStack.push("Vision");
        myStack.push("Enouba");
        myStack.push("Vision");
        myStack.push("Enouba");


        try {
            myStack.push("Enouba");
        } catch (IllegalStateException e) {
            assertEquals("Stack is full", e.getMessage());
        }


    }


}






