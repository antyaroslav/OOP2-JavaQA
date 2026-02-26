import javamaven.Radio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

        @Test
    void shouldSetDefaultValuesWhenCreatedWithNoArgs() {
        Radio radio = new Radio();
        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
        assertEquals(10, radio.getMaxStations());
    }

    @Test
    void shouldSetCustomMaxStationsWhenCreatedWithParameter() {
        Radio radio = new Radio(15);
        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
        assertEquals(15, radio.getMaxStations());
    }

    @Test
    void shouldSetMaxStationsTo30WhenCreatedWith30() {
        Radio radio = new Radio(30);
        assertEquals(30, radio.getMaxStations());
    }

    @Test
    void shouldIncreaseStationWhenNextPressedFromMiddle() {
        Radio radio = new Radio();
        radio.setStation(3);
        radio.next();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldGoToZeroWhenNextPressedFromLastStation() {
        Radio radio = new Radio();
        radio.setStation(9); // последняя станция при 10 станциях
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldGoToNextWhenNextPressedFromFirstStation() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.next();
        assertEquals(1, radio.getCurrentStation());
    }

    @Test
    void shouldWrapAroundWith30Stations() {
        Radio radio = new Radio(30);
        radio.setStation(29); // последняя станция
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldDecreaseStationWhenPrevPressedFromMiddle() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.prev();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldGoToLastStationWhenPrevPressedFromZero() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.prev();
        assertEquals(9, radio.getCurrentStation()); // последняя станция
    }

    @Test
    void shouldGoToPrevWhenPrevPressedFromLastStation() {
        Radio radio = new Radio();
        radio.setStation(9);
        radio.prev();
        assertEquals(8, radio.getCurrentStation());
    }

    @Test
    void shouldWrapAroundBackwardsWith30Stations() {
        Radio radio = new Radio(30);
        radio.setStation(0);
        radio.prev();
        assertEquals(29, radio.getCurrentStation()); // последняя станция
    }

    @Test
    void shouldSetStationWhenValidNumberProvided() {
        Radio radio = new Radio();
        radio.setStation(7);
        assertEquals(7, radio.getCurrentStation());
    }

    @Test
    void shouldNotChangeStationWhenNegativeNumberProvided() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.setStation(-1);
        assertEquals(5, radio.getCurrentStation()); // осталось без изменений
    }

    @Test
    void shouldNotChangeStationWhenNumberExceedsMax() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.setStation(15);
        assertEquals(5, radio.getCurrentStation()); // осталось без изменений
    }

    @Test
    void shouldSetStationToZeroWhenZeroProvided() {
        Radio radio = new Radio();
        radio.setStation(0);
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldSetStationToLastWhenMaxMinusOneProvided() {
        Radio radio = new Radio();
        radio.setStation(9);
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void shouldNotAcceptStationEqualToMaxStations() {
        Radio radio = new Radio(10);
        radio.setStation(5);
        radio.setStation(10); // 10 - это уже за пределами (0-9)
        assertEquals(5, radio.getCurrentStation()); // не изменилось
    }

    @Test
    void shouldIncreaseVolumeByOneWhenBelowMax() {
        Radio radio = new Radio();
        radio.setVolume(50);
        radio.increaseVolume();
        assertEquals(51, radio.getCurrentVolume());
    }

    @Test
    void shouldNotIncreaseVolumeWhenAtMax() {
        Radio radio = new Radio();
        radio.setVolume(100);
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume()); // не изменилось
    }

    @Test
    void shouldIncreaseVolumeFromZero() {
        Radio radio = new Radio();
        radio.setVolume(0);
        radio.increaseVolume();
        assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    void shouldDecreaseVolumeByOneWhenAboveMin() {
        Radio radio = new Radio();
        radio.setVolume(50);
        radio.decreaseVolume();
        assertEquals(49, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseVolumeWhenAtMin() {
        Radio radio = new Radio();
        radio.setVolume(0);
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume()); // не изменилось
    }

    @Test
    void shouldDecreaseVolumeFromMax() {
        Radio radio = new Radio();
        radio.setVolume(100);
        radio.decreaseVolume();
        assertEquals(99, radio.getCurrentVolume());
    }

    @Test
    void shouldSetVolumeWhenValidNumberProvided() {
        Radio radio = new Radio();
        radio.setVolume(75);
        assertEquals(75, radio.getCurrentVolume());
    }

    @Test
    void shouldNotChangeVolumeWhenNegativeNumberProvided() {
        Radio radio = new Radio();
        radio.setVolume(50);
        radio.setVolume(-10);
        assertEquals(50, radio.getCurrentVolume()); // осталось без изменений
    }

    @Test
    void shouldNotChangeVolumeWhenNumberExceeds100() {
        Radio radio = new Radio();
        radio.setVolume(50);
        radio.setVolume(150);
        assertEquals(50, radio.getCurrentVolume()); // осталось без изменений
    }

    @Test
    void shouldSetVolumeToZeroWhenZeroProvided() {
        Radio radio = new Radio();
        radio.setVolume(0);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldSetVolumeTo100When100Provided() {
        Radio radio = new Radio();
        radio.setVolume(100);
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldCycleThroughAllStationsWithNext() {
        Radio radio = new Radio(5);
        radio.setStation(0);

        radio.next(); // 1
        assertEquals(1, radio.getCurrentStation());
        radio.next(); // 2
        assertEquals(2, radio.getCurrentStation());
        radio.next(); // 3
        assertEquals(3, radio.getCurrentStation());
        radio.next(); // 4
        assertEquals(4, radio.getCurrentStation());
        radio.next(); // 0 (wrap around)
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldCycleThroughAllStationsWithPrev() {
        Radio radio = new Radio(5);
        radio.setStation(0);

        radio.prev(); // 4
        assertEquals(4, radio.getCurrentStation());
        radio.prev(); // 3
        assertEquals(3, radio.getCurrentStation());
        radio.prev(); // 2
        assertEquals(2, radio.getCurrentStation());
        radio.prev(); // 1
        assertEquals(1, radio.getCurrentStation());
        radio.prev(); // 0 (wrap around)
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldHandleSingleStationCorrectly() {
        Radio radio = new Radio(1);
        assertEquals(0, radio.getCurrentStation());

        radio.next(); // должно остаться 0
        assertEquals(0, radio.getCurrentStation());

        radio.prev(); // должно остаться 0
        assertEquals(0, radio.getCurrentStation());

        radio.setStation(0); // должно работать
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNotAcceptInvalidStationWithSingleStation() {
        Radio radio = new Radio(1);
        radio.setStation(1); // недопустимо (только 0)
        assertEquals(0, radio.getCurrentStation()); // осталось 0
    }

    @Test
    void shouldWorkWithLargeNumberOfStations() {
        Radio radio = new Radio(100);
        assertEquals(100, radio.getMaxStations());

        radio.setStation(99); // последняя станция
        assertEquals(99, radio.getCurrentStation());

        radio.next(); // должно перейти на 0
        assertEquals(0, radio.getCurrentStation());

        radio.prev(); // должно перейти на 99
        assertEquals(99, radio.getCurrentStation());
    }
}