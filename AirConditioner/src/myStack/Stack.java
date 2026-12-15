package myStack;

import java.util.Arrays;
public class Stack {

    private int numberOfElement;
    private String[] elements;

    public Stack(int stackSize) {

        elements = new String[stackSize];
    }

    public boolean isEmpty() {

        return numberOfElement == 0;
    }

    public void push(String element) {
        if(numberOfElement == elements.length){
            throw new IllegalStateException("Stack is full");
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }

    public String pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot Pop From An Empty Stack ");
        }
        return elements[--numberOfElement];
    }


    public int size() {
        return numberOfElement;
    }
}
