package main;

import controller.TripController;
import models.Trip;
import models.OptimizationType;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        System.out.println("\nStarting Trip Planner Application...\n");

        try {
            Trip trip = new Trip.TripBuilder()
                    .setNumberOfTravelers(2)
                    .setTotalBudget(1000.0f)
                    .setOrigin("New York NY")
                    .setDestination("Boston MA")
                    .setStartDate(LocalDate.of(2025, 01, 15))
                    .setOptimizationType(OptimizationType.MONEY)
                    .build();

            System.out.println("Processing trip request...\n");

            TripController controller = new TripController();
            Trip optimizedTrip = controller.processTripRequest(trip);

            System.out.println("Finished processing\n");
            controller.printTripToConsole(optimizedTrip);

            // Optional: Print compact summary
            System.out.println("\nQUICK SUMMARY:");
            controller.printCompactSummary(optimizedTrip);

            // Optional: Generate text report
            System.out.println("\nDETAILED REPORT:");
            System.out.println(controller.generateDetailedReport(optimizedTrip));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}