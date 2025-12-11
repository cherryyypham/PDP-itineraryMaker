package strategy;

import models.Trip;

/**
 * The interface Optimization strategy.
 */
public interface OptimizationStrategy {
    /**
     * Optimize.
     *
     * @param trip the trip
     * @throws Exception the exception
     */
    void optimize(Trip trip) throws Exception;
}