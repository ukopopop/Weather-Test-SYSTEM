import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class WeatherLog {
    private ArrayList<RainRecord> records;
    public WeatherLog() {
        records = new ArrayList<RainRecord>();
    }

    public void loadRecords(String fileName) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            reader.readLine(); // skip the header line

            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(",");

                try {
                    double rainfall = Double.parseDouble(parts[3]);
                    double temp = Double.parseDouble(parts[4]);
                    records.add(new RainRecord(parts[0], parts[1], parts[2], rainfall, temp));
                } catch (NumberFormatException e) {
                    System.out.println("Skipped bad line: " + line);
                }

                line = reader.readLine();
            }

            reader.close();
            System.out.println(records.size() + " records loaded from " + fileName + ".");
        } catch (IOException e) {
            System.out.println("Cannot read file: " + fileName);
        }
    }

    public double getAverageTemp() {
        if (records.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        for (RainRecord r : records) {
            total += r.getTempC();
        }
        return total / records.size();
    }

    public RainRecord findWettest() {
        if (records.isEmpty()) {
            return null;
        }

        RainRecord wettest = records.get(0);
        for (RainRecord r : records) {
            if (r.getRainfallMm() > wettest.getRainfallMm()) {
                wettest = r;
            }
        }
        return wettest;
    }

    public int countHeavyRain(double limit) {
        int count = 0;
        for (RainRecord r : records) {
            if (r.getRainfallMm() > limit) {
                count++;
            }
        }
        return count;
    }

    public void displayState(String state) {
        System.out.println("Records for " + state + ":");

        double total = 0;
        boolean found = false;
        for  (RainRecord r : records) {
            if (r.getState().equalsIgnoreCase(state)) {
                System.out.println("  " + r);
                total += r.getRainfallMm();
                found = true;
            }
        }

        if (found) {
            System.out.printf("  Total rainfall: %.1f mm%n", total);
        } else {
            System.out.println("  No records found.");
        }
    }

    public void displayAll() {
        for (RainRecord r : records) {
            System.out.println(r);
        }
    }
}