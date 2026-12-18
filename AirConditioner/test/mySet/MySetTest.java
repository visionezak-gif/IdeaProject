package mySet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MySetTest {

    MySet set;

    @BeforeEach
    public void setUp() {
        set = new MySet();
    }

    @Test
    public void testThatMySetIsEmpty() {

        set.isEmpty();

        assertTrue(set.isEmpty());


    }

    @Test
    public void testThatMySetDoesNotContainAnElement() {
        set.contains("vision");

        assertFalse(set.contains("Vision"));

    }

    @Test
    public void testThatMySetCanAddOneElement_AnsSetIsIncreasedByOne() {
        set.add("DEO");

        assertEquals(1, set.size());
    }


    @Test
    public void testThatMySetContainsAnAddedElement() {
        set.add("Vision");

        assertTrue(set.contains("Vision"));
    }

    @Test
    public void testThatMySetReturnsItsSize() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        assertEquals(5, set.size());
    }


    @Test
    public void testThatMySetDoesNotAddDuplicateElements() {
        set.add("Vision");
        set.add("Vision");


        assertEquals(1, set.size());
    }

    @Test
    public void testThatMySetCanIdentifyWhenItIsFull() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        assertTrue(set.isFull());
    }


    @Test
    public void testThatMySetExpandsWhenItIsFull() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.add("Fuhad");

        assertEquals(6, set.size());
    }

    @Test
    public void testThatMySetCanRemoveAnElementThatExist_MySetSizeChanges() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.remove("DEO");

        assertEquals(4, set.size());
    }

    @Test
    public void testThatMySetDoesNotChangeWhenRemovingAnElementThatDoesNotExist() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.remove("Fuhad");

        assertEquals(5, set.size());
    }

    @Test
    public void testThatMySetCanRemoveTheFirstElementAndItWilNoLongerBeInTheSet() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.remove("Vision");

        assertEquals(4, set.size());
        assertFalse(set.contains("Vision"));
    }

    @Test
    public void testThatMySetCanRemoveTheLastElement() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.remove("Rasaq");

        assertEquals(4, set.size());
        assertFalse(set.contains("Rasaq"));
    }

    @Test
    public void testThatMySetCanRemoveAnElementFromTheMiddle() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.remove("Naafiu");

        assertEquals(4, set.size());
        assertFalse(set.contains("Naafiu"));
    }

    @Test
    public void testThatMySetCanGetAnElementAtAParticularIndex() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        assertEquals("DEO", set.get(1));

    }

    @Test
    public void testThatMySetCanClearAllElements() {
        set.add("Vision");
        set.add("DEO");
        set.add("Naafiu");
        set.add("Ekemini");
        set.add("Rasaq");

        set.clear();

        assertTrue(set.isEmpty());

    }



}