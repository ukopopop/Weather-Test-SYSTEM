public class RainRecord {
    private String date;
    private String station;
    private String state;
    private double rainfallMm;
    private double tempC;

    public RainRecord(String date, String station, String state, double rainfallMm, double tempC) {
        this.date = date;
        this.station = station;
        this.state = state;
        this.rainfallMm = rainfallMm;
        this.tempC = tempC;
    }

    public String getDate() {
        return date;
    }

    public String getStation() {
        return station;
    }

    public String getState() {
        return state;
    }

    public double getRainfallMm() {
        return rainfallMm;
    }

    public double getTempC() {
        return tempC;
    }

    public String toString() {
        return String.format("%-11s %-11s %-9s %6.1f mm %5.1f C",
                date, station, state, rainfallMm, tempC);
    }
}