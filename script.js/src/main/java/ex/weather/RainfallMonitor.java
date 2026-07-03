
import java.util.Random;

public class RainfallMonitor {
    public static void main(String[] args) {
        int[] rainfall = new int[30];
        Random rand = new Random();
        int total = 0;
        int wetDays = 0;

        for (int i = 0; i < rainfall.length; i++) {
            rainfall[i] = rand.nextInt(61); // 0 to 60 inclusive
            total += rainfall[i];

            if (rainfall[i] > 30) {
                wetDays++;
            }

            System.out.println("Day " + (i + 1) + ": " + rainfall[i] + " mm");
        }

        double average = total / 30.0;

        System.out.println("Total rainfall: " + total + " mm");
        System.out.println("Average rainfall: " + average + " mm");
        System.out.println("Wet days: " + wetDays);

        if (total <= 300) {
            System.out.println("Month classification: Dry");
        } else if (total < 600) {
            System.out.println("Month classification: Normal");
        } else {
            System.out.println("Month classification: Flood-risk");
        }
    }
}