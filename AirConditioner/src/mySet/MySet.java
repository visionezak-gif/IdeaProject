package mySet;

public class MySet {
    private String [] elements;
    private int numberOfElement;

    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public boolean contains(String element) {
        for (int index = 0; index < numberOfElement; index++){
            if (elements[index].equals(element)){
                return true;
            }
        }
        return false;
    }

    public boolean add(String element) {
        if (isFull()){
            String[] newArray = new String[elements.length * 2];

            for (int index = 0; index <elements.length; index++) {

                newArray[index] = elements[index];
            }
            elements = newArray;
        }


        if (!contains(element)) {

            if (elements == null) {
                elements = new String[5];
            }
            elements[numberOfElement] = element;

            numberOfElement++;

            return true;
        }

        return false;
    }

    public int size() {
        return numberOfElement;
    }

    public boolean isFull() {
        if (elements == null){
            return false;
        }
        return numberOfElement == elements.length;
    }

    public void remove(String element) {
        for (int indexn = 0; indexn < numberOfElement; indexn++){
            if (elements[indexn].equals(element)){

                for (int index = indexn; index < numberOfElement - 1; index++) {
                    elements[index] = elements[index + 1];
                }

                numberOfElement--;
                elements[numberOfElement] = null;

            }

        }
    }

    public String get(int elementByIndex) {

        return elements[elementByIndex];

    }

    public void clear() {

        for (int index = 0; index <elements.length; index++){
             elements[index] = null;

        }
        numberOfElement = 0;
    }
}
