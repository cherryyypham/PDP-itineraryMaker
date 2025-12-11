package chain;

import models.Trip;
import budget.BudgetManager;

/**
 * The type Transportation budget handler.
 */
public class TransportationBudgetHandler extends BudgetConstraintHandler {

    private static final float TRANSPORTATION_BUDGET_RATIO = 0.4f;

    @Override
    public boolean handle(Trip trip, float requiredAmount) {
        BudgetManager budgetManager = BudgetManager.getInstance();
        float allocatedBudget = trip.getTotalBudget() * TRANSPORTATION_BUDGET_RATIO;

        if (requiredAmount <= allocatedBudget && budgetManager.canAfford(requiredAmount)) {
            budgetManager.deductAmount(requiredAmount);
            return true;
        }

        return passToNext(trip, requiredAmount);
    }
}