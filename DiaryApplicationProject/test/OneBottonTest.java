import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OneBottonTest {

   @Test
    public void testThatMyBottonIsOffAtDefault() {
       OneBotton botton = new OneBotton();

        assertFalse(botton.isOn());


    }

    @Test
    public void testThatMyBottonIsOffAtDefaultAndIPressItAtDefaultState_ItBecomesAutoOff() {
        OneBotton botton = new OneBotton();

        assertFalse(botton.isOn());

        botton.autoOffState();
        assertEquals(2, botton.getState());
    }

    @Test
    public void testThatICanPressMyBottonThreeTimes_ItBecomesOn() {
        OneBotton botton = new OneBotton();

        assertFalse(botton.isOn());

        botton.autoOffState();
        botton.On();
        assertEquals(3, botton.getState());

        botton.turnOn();
        assertTrue(botton.isOn());

    }

    @Test
    public void testThatICanPressMyBottonFourTimes_ItBecomesAutoOn() {
        OneBotton botton = new OneBotton();

        assertFalse(botton.isOn());

        botton.autoOffState();
        botton.On();


        botton.turnOn();
        botton.autoOnState();
        assertEquals(4, botton.getState());
        assertTrue(botton.isOn());

    }




}
