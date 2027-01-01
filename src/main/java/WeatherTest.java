public class WeatherTest {
    public static void main(String[] args) {
        System.out.println("=== Testing a missing file ===");
        WeatherLog empty = new WeatherLog();
        empty.loadRecords("rainfall");
        System.out.println("\n=== Monsoon Rainfall Report ===");
        WeatherLog log = new WeatherLog();
        log.loadRecords("rainfall");
        log.displayAll();
        System.out.printf("%nAverage temperature: %.2f C%n", log.getAverageTemp());
        RainRecord wettest = log.findWettest();
        if (wettest != null) {
            System.out.println("Wettest record: " + wettest.getStation() + " on "
                    + wettest.getDate() + " (" + wettest.getRainfallMm() + " mm)");
        }
        System.out.println("Records above 60 mm: " + log.countHeavyRain(60));
        System.out.println();
        log.displayState("Selangor");
        log.displayState("sarawak");
        log.displayState("Johor");
    }
}