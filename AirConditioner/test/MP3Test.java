import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MP3Test {
    @Test
    public void testThat_MyMp3IsOff_IturnItON(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());

        speaker.turnOn();
        assertTrue(speaker.isOn());
    }

    @Test
    public void testThat_MyMp3IsOff_IturnItON_ITurnItOff(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());

        speaker.turnOn();
        assertTrue(speaker.isOn());

        speaker.turnOff();
        assertFalse(speaker.isOn());

    }



    @Test
    public void testThat_MyMp3_Cannot_PlaySong_WhenItIsOff(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());

        speaker.turnOn();
        assertTrue(speaker.isOn());

        speaker.turnOff();
        assertFalse(speaker.isOn());

        speaker.startSong();
        assertFalse(speaker.startSong());

    }

    @Test
    public void testThat_MyMp3_CanPlaySong_WhenItIsOn(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());

        speaker.turnOn();
        assertTrue(speaker.isOn());

        speaker.turnOff();
        assertFalse(speaker.isOn());

        speaker.startSong();
        assertFalse(speaker.startSong());

        speaker.playSong();
        assertTrue(speaker.startSong());

    }

    @Test
    public void testThat_MyMp3_CanChangeSong_WhenItIsOn(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());
        speaker.turnOn();
        assertTrue(speaker.isOn());

        speaker.turnOff();
        assertFalse(speaker.isOn());

        speaker.startSong();
        assertFalse(speaker.startSong());

        speaker.playSong();
        assertTrue(speaker.startSong());

        assertEquals(0, speaker.getCurrentSong());

        speaker.nextSong();
        assertEquals(1, speaker.getCurrentSong());

    }

    @Test
    public void testThat_MyMp3_CanReturn_ToPreviousSong_WhenItIsOn(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());
        speaker.turnOn();
        assertTrue(speaker.isOn());

        speaker.turnOff();
        assertFalse(speaker.isOn());

        speaker.startSong();
        assertFalse(speaker.startSong());

        speaker.playSong();
        assertTrue(speaker.startSong());

        assertEquals(0, speaker.getCurrentSong());

        speaker.nextSong();
        assertEquals(1, speaker.getCurrentSong());

        speaker.previousSong();
        assertEquals(0, speaker.getCurrentSong());

    }


        @Test
        public void testThat_MyMp3_CanIncrease_Volume_WhenSong_IsPlaying(){
            MP3 speaker = new MP3();
            assertFalse(speaker.isOn());
            speaker.turnOn();
            assertTrue(speaker.isOn());

            speaker.turnOff();
            assertFalse(speaker.isOn());

            speaker.startSong();
            assertFalse(speaker.startSong());

            speaker.playSong();
            assertTrue(speaker.startSong());

            assertEquals(0, speaker.getCurrentVolume());

            speaker.increaseVolume();
            assertEquals(1, speaker.getCurrentVolume());



    }


    @Test
    public void testThat_MyMp3_CanReduce_Volume_WhenSong_IsPlaying(){
        MP3 speaker = new MP3();
        assertFalse(speaker.isOn());
        speaker.turnOn();
        assertTrue(speaker.isOn());

        speaker.turnOff();
        assertFalse(speaker.isOn());

        speaker.startSong();
        assertFalse(speaker.startSong());

        speaker.playSong();
        assertTrue(speaker.startSong());

        assertEquals(0, speaker.getCurrentVolume());

        speaker.increaseVolume();
        assertEquals(1, speaker.getCurrentVolume());

        speaker.reduceVolume();
        assertEquals(0, speaker.getCurrentVolume());

    }




}
