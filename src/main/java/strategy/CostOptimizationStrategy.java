package strategy;

import models.Trip;
import services.LodgingOptimizer;
import services.TransportationOptimizer;
import budget.BudgetManager;

/**
 * The type Cost optimization strategy.
 */
public class CostOptimizationStrategy implements OptimizationStrategy {

    private LodgingOptimizer lodgingOptimizer;
    private TransportationOptimizer transportationOptimizer;

    /**
     * Instantiates a new Cost optimization strategy.
     */
    public CostOptimizationStrategy() {
        this.lodgingOptimizer = new LodgingOptimizer();
        this.transportationOptimizer = new TransportationOptimizer();
    }

    @Override
    public void optimize(Trip trip) throws Exception {
        BudgetManager budgetManager = BudgetManager.getInstance();
        budgetManager.initializeBudget(trip.getTotalBudget());
        lodgingOptimizer.optimizeLodging(trip);
        transportationOptimizer.optimizeTransportation(trip);

        System.out.println("Optimization complete. Remaining budget: $" +
                budgetManager.getRemainingBudget());
    }
}