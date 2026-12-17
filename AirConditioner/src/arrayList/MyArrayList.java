package arrayList;

public class MyArrayList {
    private int numberOfElement;
    private String[] elements;


    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public void add(String element) {
        if (elements == null) {
            elements = new String[5];
        }

        if(isFull()){
            String [] newElements = new String[elements.length * 2];

            for (int index = 0; index < numberOfElement; index++){
                newElements[index] = elements[index];
            }
            elements = newElements;
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }

    public String get(int elementIndex) {
        return elements[elementIndex];
    }

    public boolean isFull() {
        return numberOfElement == elements.length;
    }

    public void remove(int elementIndexToRemove) {
        for (int index = elementIndexToRemove; index < numberOfElement - 1; index++){
            elements[index] = elements[index + 1];
        }

        numberOfElement--;
        elements[numberOfElement] = null;


    }

    public int size() {
        return numberOfElement;
    }

    public boolean contains(String elementToCcheck) {
        for (int index = 0; index < numberOfElement; index++){
            if (elements[index] .equals(elementToCcheck)){
                return true;
            }
        }
        return false;
    }

    public void set(int position, String element) {

            elements[position] = element;


    }
}
