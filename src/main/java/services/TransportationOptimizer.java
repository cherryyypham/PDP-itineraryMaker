package services;

import models.Trip;
import models.Transportation;
import data.DataLoader;
import chain.*;
import budget.BudgetManager;

import java.util.List;
import java.util.stream.Collectors;

/**
 * The type Transportation optimizer.
 */
public class TransportationOptimizer {

    private DataLoader dataLoader;
    private BudgetConstraintHandler budgetChain;

    /**
     * Instantiates a new Transportation optimizer.
     */
    public TransportationOptimizer() {
        this.dataLoader = new DataLoader();
        setupBudgetChain();
    }

    private void setupBudgetChain() {
        budgetChain = new TransportationBudgetHandler();
        BudgetConstraintHandler lodgingHandler = new LodgingBudgetHandler();
        BudgetConstraintHandler emergencyHandler = new EmergencyBudgetHandler();

        budgetChain.setNextHandler(lodgingHandler);
        lodgingHandler.setNextHandler(emergencyHandler);
    }

    /**
     * Optimize transportation.
     *
     * @param trip the trip
     * @throws Exception the exception
     */
    public void optimizeTransportation(Trip trip) throws Exception {
        String date = trip.getStartDate().toString();
        List<Transportation> options = dataLoader.loadTransportationOptions(
                trip.getOrigin(), trip.getDestination(), date);

        if (options == null || options.isEmpty()) {
            throw new Exception("No transportation options found");
        }

        // First pass: prioritize trains arriving between 12pm - 6pm
        List<Transportation> preferredOptions = options.stream()
                .filter(Transportation::arrivesInPreferredWindow)
                .sorted((t1, t2) -> Float.compare(t1.getCost(), t2.getCost()))
                .collect(Collectors.toList());

        Transportation selected = null;

        // Try preferred time window first
        if (!preferredOptions.isEmpty()) {
            selected = trySelectTransportation(trip, preferredOptions);
        }

        // If first pass fails, remove time prioritization
        if (selected == null) {
            List<Transportation> allSorted = options.stream()
                    .sorted((t1, t2) -> Float.compare(t1.getCost(), t2.getCost()))
                    .collect(Collectors.toList());
            selected = trySelectTransportation(trip, allSorted);
        }

        if (selected == null) {
            throw new Exception("Unable to find affordable transportation option");
        }

        trip.addTransportation(selected);
        System.out.println("Selected transportation: " + selected.getOrigin() +
                " to " + selected.getDestination() + " - $" + selected.getCost());
    }

    private Transportation trySelectTransportation(Trip trip, List<Transportation> options) {
        for (Transportation option : options) {
            float totalCost = option.getCost() * trip.getNumberOfTravelers();
            if (budgetChain.handle(trip, totalCost)) {
                return option;
            }
        }
        return null;
    }
}