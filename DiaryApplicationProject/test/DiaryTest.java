import org.junit.jupiter.api.Test;

import javax.swing.event.EventListenerList;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    @Test
    public void testThatDiaryIsLockedAndCanBeUnlockWithCorrectPassword() {
        Diary diary = new Diary("Vision", "password");

        diary.unlockDiary("password");
        assertTrue(diary.islocked());

    }

    @Test
    public void testThatDiaryIsLockedAndCanBeUnlockWithCorrectPassword_AndCanBeLocked() {
        Diary diary = new Diary("Vision", "password");

        diary.unlockDiary("password");
        diary.lockedDiary();

        assertFalse(diary.islocked());

    }

    @Test
    public void testThatEntriesCanBeCreatedAndNumbersOfEntriesIsIncreasedByOne(){
        Diary diary = new Diary("Vision", "password");

        diary.createEntry("v-diary", "myDiary");
        int result = diary.getNumberOfEntries();
        assertEquals(1, diary.getNumberOfEntries());

    }

    @Test
    public void testThatTwoEntriesCanBeCreatedAndNumbersOfEntriesIsIncreasedByTwo(){
        Diary diary = new Diary("Vision", "password");

        diary.createEntry("v-diary", "myDiary");
        diary.createEntry("vision", "myBody");
        int result = diary.getNumberOfEntries();
        assertEquals(2, diary.getNumberOfEntries());


    }

    @Test
    public void testThatEntriesCanBeDeleteddAndNumbersOfEntriesIsdecreasedByOne(){
        Diary diary = new Diary("Vision", "password");
        diary.deleteEntry("v-diary", "myDiary");

        int result = diary.getNumberOfEntries();
        assertEquals(0, diary.getNumberOfEntries());


    }

    @Test
    public void testThatTwoEntriesCanBeDeleteddAndNumbersOfEntriesIsdecreasedByTwo(){
        Diary diary = new Diary("Vision", "password");


        diary.deleteEntry("v-diary", "myDiary");
        diary.deleteEntry("vision", "myBody");

        int result = diary.getNumberOfEntries();
        assertEquals(0, diary.getNumberOfEntries());


    }

    @Test
    public void testThatICanFindEntryById(){
        Diary diary = new Diary("Vision", "password");

        diary.createEntry("v-diary", "myDiary");
        diary.createEntry("vision", "myBody");

        Entry foundEntry = diary.findEntryById(0);

        assertEquals("v-diary", foundEntry.getTitle());
        assertEquals("myDiary", foundEntry.getBody());

        System.out.println(foundEntry.toString());


    }

    @Test
    public void testThatEntriesCanBeUpdated(){
        Diary diary = new Diary("Vision", "password");

        diary.createEntry("v-diary", "myDiary");
        diary.createEntry("vision", "myBody");

        Entry foundEntry = diary.findEntryById(0);

        diary.updateEntries(0, "DKs", "DB");

        assertEquals("DKs", foundEntry.getTitle());
        assertEquals("DB", foundEntry.getBody());




    }




}


