package services;

import models.Trip;
import models.Lodging;
import data.DataLoader;
import chain.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * The type Lodging optimizer.
 */
public class LodgingOptimizer {

    private DataLoader dataLoader;
    private BudgetConstraintHandler budgetChain;

    /**
     * Instantiates a new Lodging optimizer.
     */
    public LodgingOptimizer() {
        this.dataLoader = new DataLoader();
        setupBudgetChain();
    }

    private void setupBudgetChain() {
        budgetChain = new LodgingBudgetHandler();
        BudgetConstraintHandler emergencyHandler = new EmergencyBudgetHandler();
        budgetChain.setNextHandler(emergencyHandler);
    }

    /**
     * Optimize lodging.
     *
     * @param trip the trip
     * @throws Exception the exception
     */
    public void optimizeLodging(Trip trip) throws Exception {
        int duration = trip.getDurationDays();
        List<Lodging> options = dataLoader.loadLodgingOptions(trip.getDestination(), duration);

        if (options == null || options.isEmpty()) {
            throw new Exception("No lodging options found");
        }

        // Sort by cost per night
        List<Lodging> sortedOptions = options.stream()
                .sorted((l1, l2) -> Float.compare(l1.getCostPerNight(), l2.getCostPerNight()))
                .collect(Collectors.toList());

        Lodging selected = null;
        for (Lodging option : sortedOptions) {
            if (budgetChain.handle(trip, option.getTotalCost())) {
                selected = option;
                break;
            }
        }

        if (selected == null) {
            throw new Exception("Unable to find affordable lodging option");
        }

        trip.addLodging(selected);
        System.out.println("Selected lodging: " + selected.getLocation() +
                " - $" + selected.getCostPerNight() + "/night for " +
                selected.getNights() + " nights");
    }
}