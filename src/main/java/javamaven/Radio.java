package javamaven;

public class Radio {
    private int currentStation;
    private int currentVolume;
    private int maxStations;

    public Radio() {
        this.maxStations = 10;
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    public Radio(int maxStations) {
        this.maxStations = maxStations;
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public int getMaxStations() {
        return maxStations;
    }

    public void next() {
        if (currentStation < maxStations - 1) {
            currentStation = currentStation + 1;
        } else {
            currentStation = 0;
        }
    }

    public void prev() {
        if (currentStation > 0) {
            currentStation = currentStation - 1;
        } else {
            currentStation = maxStations - 1;
        }
    }

    public void setStation(int station) {
        if (station >= 0 && station < maxStations) {
            currentStation = station;
        }
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume = currentVolume + 1;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
        }
    }

    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            currentVolume = volume;
        }
    }
}
