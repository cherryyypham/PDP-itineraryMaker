package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Trip.
 */
public class Trip {
    private int numberOfTravelers;
    private float totalBudget;
    private String origin;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private OptimizationType optimizationType;
    private List<Transportation> transportations;
    private List<Lodging> lodgings;

    private Trip(TripBuilder builder) {
        this.numberOfTravelers = builder.numberOfTravelers;
        this.totalBudget = builder.totalBudget;
        this.origin = builder.origin;
        this.destination = builder.destination;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.optimizationType = builder.optimizationType;
        this.transportations = new ArrayList<>();
        this.lodgings = new ArrayList<>();
    }

    /**
     * Gets number of travelers.
     *
     * @return the number of travelers
     */
// Getters
    public int getNumberOfTravelers() { return numberOfTravelers; }

    /**
     * Gets total budget.
     *
     * @return the total budget
     */
    public float getTotalBudget() { return totalBudget; }

    /**
     * Gets origin.
     *
     * @return the origin
     */
    public String getOrigin() { return origin; }

    /**
     * Gets destination.
     *
     * @return the destination
     */
    public String getDestination() { return destination; }

    /**
     * Gets start date.
     *
     * @return the start date
     */
    public LocalDate getStartDate() { return startDate; }

    /**
     * Gets end date.
     *
     * @return the end date
     */
    public LocalDate getEndDate() { return endDate; }

    /**
     * Gets optimization type.
     *
     * @return the optimization type
     */
    public OptimizationType getOptimizationType() { return optimizationType; }

    /**
     * Gets transportations.
     *
     * @return the transportations
     */
    public List<Transportation> getTransportations() { return transportations; }

    /**
     * Gets lodgings.
     *
     * @return the lodgings
     */
    public List<Lodging> getLodgings() { return lodgings; }

    /**
     * Gets duration days.
     *
     * @return the duration days
     */
    public int getDurationDays() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * Add transportation.
     *
     * @param transportation the transportation
     */
    public void addTransportation(Transportation transportation) {
        this.transportations.add(transportation);
    }

    /**
     * Add lodging.
     *
     * @param lodging the lodging
     */
    public void addLodging(Lodging lodging) {
        this.lodgings.add(lodging);
    }

    /**
     * The type Trip builder.
     */
    public static class TripBuilder {
        private int numberOfTravelers;
        private float totalBudget;
        private String origin;
        private String destination;
        private LocalDate startDate;
        private LocalDate endDate;
        private OptimizationType optimizationType;

        /**
         * Sets number of travelers.
         *
         * @param numberOfTravelers the number of travelers
         * @return the number of travelers
         */
        public TripBuilder setNumberOfTravelers(int numberOfTravelers) {
            this.numberOfTravelers = numberOfTravelers;
            return this;
        }

        /**
         * Sets total budget.
         *
         * @param totalBudget the total budget
         * @return the total budget
         */
        public TripBuilder setTotalBudget(float totalBudget) {
            this.totalBudget = totalBudget;
            return this;
        }

        /**
         * Sets origin.
         *
         * @param origin the origin
         * @return the origin
         */
        public TripBuilder setOrigin(String origin) {
            this.origin = origin;
            return this;
        }

        /**
         * Sets destination.
         *
         * @param destination the destination
         * @return the destination
         */
        public TripBuilder setDestination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * Sets start date.
         *
         * @param startDate the start date
         * @return the start date
         */
        public TripBuilder setStartDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * Sets end date.
         *
         * @param endDate the end date
         * @return the end date
         */
        public TripBuilder setEndDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * Sets optimization type.
         *
         * @param optimizationType the optimization type
         * @return the optimization type
         */
        public TripBuilder setOptimizationType(OptimizationType optimizationType) {
            this.optimizationType = optimizationType;
            return this;
        }

        /**
         * Build trip.
         *
         * @return the trip
         */
        public Trip build() {
            return new Trip(this);
        }
    }
}