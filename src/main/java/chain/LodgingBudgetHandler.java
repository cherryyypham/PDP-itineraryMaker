package chain;

import models.Trip;
import budget.BudgetManager;

/**
 * The type Lodging budget handler.
 */
public class LodgingBudgetHandler extends BudgetConstraintHandler {

    private static final float LODGING_BUDGET_RATIO = 0.5f;

    @Override
    public boolean handle(Trip trip, float requiredAmount) {
        BudgetManager budgetManager = BudgetManager.getInstance();
        float allocatedBudget = trip.getTotalBudget() * LODGING_BUDGET_RATIO;

        if (requiredAmount <= allocatedBudget && budgetManager.canAfford(requiredAmount)) {
            budgetManager.deductAmount(requiredAmount);
            return true;
        }

        return passToNext(trip, requiredAmount);
    }
}
