package myQueue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    private Queue myQueue;

    @BeforeEach
    public void setUp() {
        myQueue = new Queue(5);
    }

    @Test
    public void TestThatQueueIsEmpty() {

        assertTrue(myQueue.isEmpty());
    }

    @Test

    public void testthatOneElementIsOfferedIntoTheQueue_theQueuekSizeIncreasesByOne() {
        myQueue.offer("Slim");

        assertEquals(1, myQueue.size());
    }

    @Test
    public void testthatTwoElementAreOfferedIntoTheQueue_theQueueSizeIncreasesByTwo() {
        myQueue.offer("Slim");
        myQueue.offer("Bolu");

        assertEquals(2, myQueue.size());
    }

    @Test
    public void testthatOneElementOfferedIntoTheStackCanBePollFromTheStack_theStackSizeDecreasesByOne() {
        myQueue.offer("Slim");
        String val = myQueue.poll();

        assertEquals(0, myQueue.size());

    }


    @Test
    public void testthatTwoElementOfferedIntoTheStackCanBePollFromTheStack_theStackSizeDecreasesByTwo() {
        myQueue.offer("Vision");
        myQueue.offer("Enouba");
        myQueue.poll();
        myQueue.poll();

        assertEquals(0, myQueue.size());


    }

    @Test
    public void testThatFiveElementAreOfferedIntoTheQueue_theQueueIsFull(){
        myQueue.offer("Vision");
        myQueue.offer("Vision");
        myQueue.offer("Enouba");
        myQueue.offer("Vision");
        myQueue.offer("Enouba");

        assertEquals(5, myQueue.size());

    }

    @Test
    public void testThatFiveElementArePolledOutFromTheQueue_theQueueIsEmpty(){
        myQueue.offer("Vision");
        myQueue.offer("Vision");
        myQueue.offer("Enouba");
        myQueue.offer("Vision");
        myQueue.offer("Enouba");
        myQueue.poll();
        myQueue.poll();
        myQueue.poll();
        myQueue.poll();
        myQueue.poll();

        assertEquals(0, myQueue.size());

    }

    @Test
    public void testThatFiveElementAreOfferedIntoTheQueue_theQueueIsFjull() {
        myQueue.offer("Vision");
        myQueue.offer("Vision");
        myQueue.offer("Enouba");
        myQueue.offer("Vision");
        myQueue.offer("Enouba");


        try {
            myQueue.offer("Enouba");
        } catch (IllegalStateException e) {
            assertEquals("Stack is full", e.getMessage());
        }

    }

    @Test
    public void testThatTwoElementAreOfferedIntoTheQueueAndICanPeakOneElement() {
        myQueue.offer("Slim");
        myQueue.offer("Bolu");

        String val = myQueue.peak();

        assertEquals("Slim", myQueue.peak());

        assertEquals(2, myQueue.size());
    }



}
