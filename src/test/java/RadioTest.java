import javamaven.Radio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    @Test
    void testDefaultConstructor() {
        Radio radio = new Radio();
        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void testParameterizedConstructor() {
        Radio radio = new Radio(5, 50);
        assertEquals(5, radio.getCurrentStation());
        assertEquals(50, radio.getCurrentVolume());
    }

    @Test
    void testNextFromMiddle() {
        Radio radio = new Radio();
        radio.setStation(3);
        radio.next();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void testNextFrom9To0() {
        Radio radio = new Radio();
        radio.setStation(9);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void testNextFrom0To1() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.next();
        assertEquals(1, radio.getCurrentStation());
    }

    @Test
    void testPrevFromMiddle() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.prev();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void testPrevFrom0To9() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.prev();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void testPrevFrom9To8() {
        Radio radio = new Radio();
        radio.setStation(9);
        radio.prev();
        assertEquals(8, radio.getCurrentStation());
    }

    @Test
    void testSetStationValid() {
        Radio radio = new Radio();
        radio.setStation(7);
        assertEquals(7, radio.getCurrentStation());
    }

    @Test
    void testSetStationInvalidLow() {
        Radio radio = new Radio();
        radio.setStation(-1);
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void testSetStationInvalidHigh() {
        Radio radio = new Radio();
        radio.setStation(15);
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void testSetStationBoundaryLow() {
        Radio radio = new Radio();
        radio.setStation(0);
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void testSetStationBoundaryHigh() {
        Radio radio = new Radio();
        radio.setStation(9);
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void testIncreaseVolumeFromMiddle() {
        Radio radio = new Radio();
        radio.setVolume(50);
        radio.increaseVolume();
        assertEquals(51, radio.getCurrentVolume());
    }

    @Test
    void testIncreaseVolumeAtMax() {
        Radio radio = new Radio();
        radio.setVolume(100);
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void testIncreaseVolumeFrom0() {
        Radio radio = new Radio();
        radio.setVolume(0);
        radio.increaseVolume();
        assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    void testDecreaseVolumeFromMiddle() {
        Radio radio = new Radio();
        radio.setVolume(50);
        radio.decreaseVolume();
        assertEquals(49, radio.getCurrentVolume());
    }

    @Test
    void testDecreaseVolumeAtMin() {
        Radio radio = new Radio();
        radio.setVolume(0);
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void testDecreaseVolumeFrom100() {
        Radio radio = new Radio();
        radio.setVolume(100);
        radio.decreaseVolume();
        assertEquals(99, radio.getCurrentVolume());
    }

    @Test
    void testSetVolumeValid() {
        Radio radio = new Radio();
        radio.setVolume(75);
        assertEquals(75, radio.getCurrentVolume());
    }

    @Test
    void testSetVolumeInvalidLow() {
        Radio radio = new Radio();
        radio.setVolume(-10);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void testSetVolumeInvalidHigh() {
        Radio radio = new Radio();
        radio.setVolume(150);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void testSetVolumeBoundaryLow() {
        Radio radio = new Radio();
        radio.setVolume(0);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void testSetVolumeBoundaryHigh() {
        Radio radio = new Radio();
        radio.setVolume(100);
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void testFullCycleNext() {
        Radio radio = new Radio();
        for (int i = 0; i < 10; i++) {
            radio.next();
        }
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void testFullCyclePrev() {
        Radio radio = new Radio();
        for (int i = 0; i < 10; i++) {
            radio.prev();
        }
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void testVolumeFullRange() {
        Radio radio = new Radio();

        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getCurrentVolume());

        for (int i = 0; i < 100; i++) {
            radio.decreaseVolume();
        }
        assertEquals(0, radio.getCurrentVolume());
    }
}