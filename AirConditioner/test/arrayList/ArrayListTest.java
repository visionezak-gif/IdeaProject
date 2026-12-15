package arrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayListTest {
    MyArrayList myList;

    @BeforeEach
    public void setup(){
        myList = new MyArrayList();
    }

    @Test
    public void testThatMyListIsEmpty(){
        assertTrue(myList.isEmpty());
    }

    @Test
    public void testThatICanAddOneElementIntoMyList_MyListWillNoLongerBeEmpty(){
        myList.add("Vision");

        assertFalse(myList.isEmpty());
    }

    @Test
    public void testThatAddedElementCanBeRetrievedByTheirIndexes() {
        myList.add("Vision");

        assertEquals("Vision", myList.get(0));
    }


    @Test
    public void testThatMyArrayCanReturnTrueWhenItIsFull(){
        myList.add("Vision");
        myList.add("DEO");
        myList.add("Rasaq");
        myList.add("Naafiu");
        myList.add("Ekemini");

//        myList.add("Tolola");

        assertTrue( myList.isFull());
    }

    @Test
    public void testThatMyArrayCanGrowEvenWhenItIsFull(){
        myList.add("Vision");
        myList.add("DEO");
        myList.add("Rasaq");
        myList.add("Naafiu");
        myList.add("Ekemini");

        myList.add("Tolola");

        assertEquals("Tolola", myList.get(5));
    }

    @Test
    public void testThatICanRemoveElemantByTheirIndexesInMyArray(){
        myList.add("Vision");
        myList.add("DEO");
        myList.add("Rasaq");
        myList.add("Naafiu");
        myList.add("Ekemini");
        myList.add("Tolola");
        myList.add("Chizzy");
        myList.add("Gl");
        myList.add("Fuhad");
        myList.add("MK");

        myList.remove(1);
        myList.remove(3);


        assertEquals("Tolola", myList.get(3));
        assertEquals(8, myList.size());

    }

    @Test
    public void testThatICanCheckIfMyArrayContainsAParticularElement(){
        myList.add("Vision");
        myList.add("DEO");
        myList.add("Rasaq");
        myList.add("Naafiu");
        myList.add("Ekemini");


        assertTrue(myList.contains("Vision"));
    }

    @Test
    public void testThatICanSetAnElementIntoMyArrayAtAParticularIndex() {
        myList.add("Vision");
        myList.add("DEO");
        myList.add("Rasaq");

        myList.set(1, "Ekemini");

        assertEquals("Ekemini", myList.get(1));
        assertTrue(myList.contains("Vision"));

    }

}
