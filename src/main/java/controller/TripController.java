package controller;

import models.Trip;
import models.OptimizationType;
import models.Transportation;
import models.Lodging;
import strategy.*;
import budget.BudgetManager;

import java.time.format.DateTimeFormatter;

/**
 * The type Trip controller.
 */
public class TripController {

    private OptimizationStrategy optimizationStrategy;

    /**
     * Process trip request trip.
     *
     * @param trip the trip
     * @return the trip
     * @throws Exception the exception
     */
    public Trip processTripRequest(Trip trip) throws Exception {
        selectStrategy(trip.getOptimizationType());
        optimizationStrategy.optimize(trip);
        return trip;
    }

    private void selectStrategy(OptimizationType type) {
        switch (type) {
            case MONEY:
                optimizationStrategy = new CostOptimizationStrategy();
                break;
            case TIME:
                optimizationStrategy = new TimeOptimizationStrategy();
                break;
            case COMFORT:
                optimizationStrategy = new ComfortOptimizationStrategy();
                break;
            default:
                optimizationStrategy = new CostOptimizationStrategy();
        }
    }

    /**
     * Prints a formatted trip itinerary to the console
     *
     * @param trip the trip
     */
    public void printTripToConsole(Trip trip) {
        BudgetManager budgetManager = BudgetManager.getInstance();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");

        // Calculate totals
        float transportationTotal = (float) trip.getTransportations().stream()
                .mapToDouble(t -> t.getCost() * trip.getNumberOfTravelers())
                .sum();

        float lodgingTotal = (float) trip.getLodgings().stream()
                .mapToDouble(Lodging::getTotalCost)
                .sum();

        float totalSpent = transportationTotal + lodgingTotal;

        // Trip Overview
        System.out.println("TRIP OVERVIEW");
        System.out.println("   " + drawLine(60));
        System.out.println("   Destination       : " +  trip.getDestination());
        System.out.println("   Origin            : " + trip.getOrigin());
        System.out.println("   Travel Dates      : " +
                trip.getStartDate().format(dateFormatter) + " → " +
                trip.getEndDate().format(dateFormatter));
        System.out.println("   Duration          : " + trip.getDurationDays() + " days");
        System.out.println("   Number of Travelers: " + trip.getNumberOfTravelers());
        System.out.println("   Optimization Type : " + trip.getOptimizationType());
        System.out.println();

        // Transportation Details
        if (!trip.getTransportations().isEmpty()) {
            System.out.println("TRANSPORTATION");
            System.out.println("   " + drawLine(60));

            for (int i = 0; i < trip.getTransportations().size(); i++) {
                Transportation t = trip.getTransportations().get(i);
                float totalCost = t.getCost() * trip.getNumberOfTravelers();

                System.out.println("   " + "Route " + (i + 1));
                System.out.println("   ├─ From           : " + t.getOrigin());
                System.out.println("   ├─ To             : " + t.getDestination());
                System.out.println("   ├─ Departure      : " +
                        t.getTimeStart().format(dateFormatter) + " at " +
                        t.getTimeStart().format(timeFormatter));
                System.out.println("   ├─ Arrival        : " +
                        t.getTimeEnd().format(dateFormatter) + " at " +
                        t.getTimeEnd().format(timeFormatter));
                System.out.println("   ├─ Duration       : " +
                        calculateDuration(t.getTimeStart().getHour(), t.getTimeEnd().getHour()) + " hours");
                System.out.println("   ├─ Cost per person: $" + String.format("%.2f", t.getCost()));
                System.out.println("   └─ Total cost     : " + "$" +
                        String.format("%.2f", totalCost) +
                        " (" + trip.getNumberOfTravelers() + " travelers)");

                if (t.arrivesInPreferredWindow()) {
                    System.out.println("      "  + "Arrives in preferred time window (12pm-6pm)");
                }

                if (i < trip.getTransportations().size() - 1) {
                    System.out.println();
                }
            }
            System.out.println();
        }

        // Lodging Details
        if (!trip.getLodgings().isEmpty()) {
            System.out.println("LODGING");
            System.out.println("   " + drawLine(60));

            for (int i = 0; i < trip.getLodgings().size(); i++) {
                Lodging l = trip.getLodgings().get(i);

                System.out.println("   " + "Accommodation " + (i + 1));
                System.out.println("   ├─ Location       : " + l.getLocation());
                System.out.println("   ├─ Cost per night : $" + String.format("%.2f", l.getCostPerNight()));
                System.out.println("   ├─ Number of nights: " + l.getNights());
                System.out.println("   └─ Total cost     : " + "$" +
                        String.format("%.2f", l.getTotalCost()));

                if (i < trip.getLodgings().size() - 1) {
                    System.out.println();
                }
            }
            System.out.println();
        }

        // Budget Summary
        System.out.println("BUDGET SUMMARY");
        System.out.println("   " + drawLine(60));
        System.out.println("   Transportation    : " + "$" +
                String.format("%.2f", transportationTotal));
        System.out.println("   Lodging           : " + "$" +
                String.format("%.2f", lodgingTotal));
        System.out.println("   " + drawLine(60));
        System.out.println("   " + "Total Spent       : " + "$" +
                String.format("%.2f", totalSpent));
        System.out.println("   Original Budget   : $" +
                String.format("%.2f", budgetManager.getOriginalBudget()));
        System.out.println("   " + "Remaining Budget  : " + "$" +
                String.format("%.2f", budgetManager.getRemainingBudget()));

        // Budget utilization percentage
        float utilizationPercent = (totalSpent / budgetManager.getOriginalBudget()) * 100;
        System.out.println("   Budget Utilized   : " +
                String.format("%.1f", utilizationPercent) + "%");

        // Budget bar visualization
        System.out.println("\n   " + createBudgetBar(utilizationPercent));

        // Footer
        System.out.println("\n" + 
                "✓ Trip optimization complete!");
        System.out.println();
    }

    /**
     * Prints a compact single-line summary
     *
     * @param trip the trip
     */
    public void printCompactSummary(Trip trip) {
        BudgetManager budgetManager = BudgetManager.getInstance();
        float totalSpent = budgetManager.getOriginalBudget() - budgetManager.getRemainingBudget();

        System.out.println(trip.getOrigin() + " → " + trip.getDestination() +
                " | " +
                trip.getDurationDays() + " days | " +
                trip.getNumberOfTravelers() + " travelers | " +
                "$" + String.format("%.2f", totalSpent) +
                " / $" + String.format("%.2f", budgetManager.getOriginalBudget()));
    }

    /**
     * Generates a detailed text report suitable for saving to file
     *
     * @param trip the trip
     * @return the string
     */
    public String generateDetailedReport(Trip trip) {
        StringBuilder report = new StringBuilder();
        BudgetManager budgetManager = BudgetManager.getInstance();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");

        report.append("TRIP DETAILS\n");
        report.append("------------\n");
        report.append(String.format("Destination         : %s\n", trip.getDestination()));
        report.append(String.format("Origin              : %s\n", trip.getOrigin()));
        report.append(String.format("Travel Dates        : %s to %s\n",
                trip.getStartDate().format(dateFormatter),
                trip.getEndDate().format(dateFormatter)));
        report.append(String.format("Duration            : %d days\n", trip.getDurationDays()));
        report.append(String.format("Number of Travelers : %d\n", trip.getNumberOfTravelers()));
        report.append(String.format("Optimization Type   : %s\n\n", trip.getOptimizationType()));

        // Transportation
        if (!trip.getTransportations().isEmpty()) {
            report.append("TRANSPORTATION\n");
            report.append("--------------\n");
            for (Transportation t : trip.getTransportations()) {
                float totalCost = t.getCost() * trip.getNumberOfTravelers();
                report.append(String.format("Route: %s → %s\n", t.getOrigin(), t.getDestination()));
                report.append(String.format("  Departure: %s at %s\n",
                        t.getTimeStart().format(dateFormatter),
                        t.getTimeStart().format(timeFormatter)));
                report.append(String.format("  Arrival  : %s at %s\n",
                        t.getTimeEnd().format(dateFormatter),
                        t.getTimeEnd().format(timeFormatter)));
                report.append(String.format("  Cost     : $%.2f per person × %d = $%.2f total\n\n",
                        t.getCost(), trip.getNumberOfTravelers(), totalCost));
            }
        }

        // Lodging
        if (!trip.getLodgings().isEmpty()) {
            report.append("LODGING\n");
            report.append("-------\n");
            for (Lodging l : trip.getLodgings()) {
                report.append(String.format("Location: %s\n", l.getLocation()));
                report.append(String.format("  Rate    : $%.2f per night\n", l.getCostPerNight()));
                report.append(String.format("  Nights  : %d\n", l.getNights()));
                report.append(String.format("  Total   : $%.2f\n\n", l.getTotalCost()));
            }
        }

        // Budget Summary
        float totalSpent = budgetManager.getOriginalBudget() - budgetManager.getRemainingBudget();
        report.append("BUDGET SUMMARY\n");
        report.append("--------------\n");
        report.append(String.format("Original Budget    : $%.2f\n", budgetManager.getOriginalBudget()));
        report.append(String.format("Total Spent        : $%.2f\n", totalSpent));
        report.append(String.format("Remaining Budget   : $%.2f\n", budgetManager.getRemainingBudget()));
        report.append(String.format("Budget Utilized    : %.1f%%\n\n",
                (totalSpent / budgetManager.getOriginalBudget()) * 100));

        report.append("================================================================================\n");

        return report.toString();
    }

    // Helper methods
    private String drawLine(int length) {
        return "─".repeat(length);
    }

    private int calculateDuration(int startHour, int endHour) {
        return endHour - startHour;
    }

    private String createBudgetBar(float percent) {
        int barLength = 40;
        int filled = (int) (barLength * (percent / 100));

        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }
        bar.append("] ").append(String.format("%.1f%%", percent));

        return bar.toString();
    }
}