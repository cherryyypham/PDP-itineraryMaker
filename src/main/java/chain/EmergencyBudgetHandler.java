package chain;

import models.Trip;
import budget.BudgetManager;

/**
 * The type Emergency budget handler.
 */
public class EmergencyBudgetHandler extends BudgetConstraintHandler {

    @Override
    public boolean handle(Trip trip, float requiredAmount) {
        BudgetManager budgetManager = BudgetManager.getInstance();

        // Last resort: use any remaining budget
        if (budgetManager.canAfford(requiredAmount)) {
            budgetManager.deductAmount(requiredAmount);
            return true;
        }

        return false;
    }
}