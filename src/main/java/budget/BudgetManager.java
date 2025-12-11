package budget;

/**
 * The type Budget manager.
 */
public class BudgetManager {
    private static BudgetManager instance;
    private float remainingBudget;
    private float originalBudget;

    private BudgetManager() {}

    /**
     * Gets instance.
     *
     * @return the instance
     */
    public static synchronized BudgetManager getInstance() {
        if (instance == null) {
            instance = new BudgetManager();
        }
        return instance;
    }

    /**
     * Initialize budget.
     *
     * @param budget the budget
     */
    public void initializeBudget(float budget) {
        this.originalBudget = budget;
        this.remainingBudget = budget;
    }

    /**
     * Gets remaining budget.
     *
     * @return the remaining budget
     */
    public float getRemainingBudget() {
        return remainingBudget;
    }

    /**
     * Gets original budget.
     *
     * @return the original budget
     */
    public float getOriginalBudget() {
        return originalBudget;
    }

    /**
     * Can afford boolean.
     *
     * @param cost the cost
     * @return the boolean
     */
    public boolean canAfford(float cost) {
        return remainingBudget >= cost;
    }

    /**
     * Deduct amount.
     *
     * @param cost the cost
     */
    public void deductAmount(float cost) {
        if (canAfford(cost)) {
            remainingBudget -= cost;
        } else {
            throw new InsufficientBudgetException("Insufficient budget. Required: " +
                    cost + ", Available: " + remainingBudget);
        }
    }

    /**
     * Reset.
     */
    public void reset() {
        remainingBudget = originalBudget;
    }
}
