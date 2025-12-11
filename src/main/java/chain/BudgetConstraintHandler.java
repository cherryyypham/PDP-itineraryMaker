package chain;

import models.Trip;

/**
 * The type Budget constraint handler.
 */
public abstract class BudgetConstraintHandler {
    /**
     * The Next handler.
     */
    protected BudgetConstraintHandler nextHandler;

    /**
     * Sets next handler.
     *
     * @param nextHandler the next handler
     */
    public void setNextHandler(BudgetConstraintHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    /**
     * Handle boolean.
     *
     * @param trip           the trip
     * @param requiredAmount the required amount
     * @return the boolean
     */
    public abstract boolean handle(Trip trip, float requiredAmount);

    /**
     * Pass to next boolean.
     *
     * @param trip           the trip
     * @param requiredAmount the required amount
     * @return the boolean
     */
    protected boolean passToNext(Trip trip, float requiredAmount) {
        if (nextHandler != null) {
            return nextHandler.handle(trip, requiredAmount);
        }
        return false;
    }
}