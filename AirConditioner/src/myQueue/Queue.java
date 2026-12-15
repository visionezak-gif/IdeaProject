package myQueue;

import java.util.Arrays;

public class Queue {

    private int numberOfElement;
    private String[] elements;
    int front = 0;

    public Queue(int stackSize) {

        elements = new String[stackSize];
    }

    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public int size() {
        return numberOfElement;
    }

    public void offer(String element) {
        if(numberOfElement == elements.length){
            throw new IllegalStateException("Stack is full");
        }
        elements[numberOfElement++] = element;


    }


    public String poll() {
        if (isEmpty()) {
            throw new IllegalArgumentException("Cannot Pop From An Empty Stack ");
        }

        String element = elements[0];


        for (int count = 0; count < elements.length - 1; count++) {
            elements[count] = elements[count + 1];
        }
        numberOfElement--;

        return element;

    }

    public String peak() {
        if (numberOfElement == 0) {
            return null;
        }

        return elements[0];
    }
}
