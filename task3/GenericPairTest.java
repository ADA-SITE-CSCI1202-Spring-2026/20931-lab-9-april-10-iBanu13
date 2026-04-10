package task3;

import java.util.Map;

public class GenericPairTest {
    public static void main(String[] args) {
        Map.Entry<Integer, String> entry = new GenericPair<>(404, "Not Found");

        System.out.println("Initial Entry: " + entry);

        String oldVal = entry.setValue("Page is Missing");

        System.out.println("Old value: " + oldVal);
        System.out.println("Updated Entry: " + entry);

        String currentStatus = entry.getValue(); 
        System.out.println("Current status: " + currentStatus);


        Map.Entry<Double, Double> coordinates = new GenericPair<>(40.7128, -74.0060);
        System.out.println("\nCoordinates (Double, Double Pair): " + coordinates.getKey() + ", " + coordinates.getValue() + "\n");
    }
}
