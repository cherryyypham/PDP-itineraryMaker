package strategy;

import models.Trip;
import services.LodgingOptimizer;
import services.TransportationOptimizer;

public class ComfortOptimizationStrategy implements OptimizationStrategy {
    private LodgingOptimizer lodgingOptimizer;
    private TransportationOptimizer transportationOptimizer;
    public ComfortOptimizationStrategy() {
        this.lodgingOptimizer = new LodgingOptimizer();
        this.transportationOptimizer = new TransportationOptimizer();
    }
    @Override
    public void optimize(Trip trip) throws Exception {

    }
}
