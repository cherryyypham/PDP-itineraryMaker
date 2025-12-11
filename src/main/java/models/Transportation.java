package models;

import java.time.LocalDateTime;

/**
 * The type Transportation.
 */
public class Transportation {
    private LocalDateTime timeStart;
    private LocalDateTime timeEnd;
    private String origin;
    private String destination;
    private float cost;

    /**
     * Instantiates a new Transportation.
     *
     * @param timeStart   the time start
     * @param timeEnd     the time end
     * @param origin      the origin
     * @param destination the destination
     * @param cost        the cost
     */
    public Transportation(LocalDateTime timeStart, LocalDateTime timeEnd,
                          String origin, String destination, float cost) {
        this.timeStart = timeStart;
        this.timeEnd = timeEnd;
        this.origin = origin;
        this.destination = destination;
        this.cost = cost;
    }

    /**
     * Gets time start.
     *
     * @return the time start
     */
// Getters
    public LocalDateTime getTimeStart() { return timeStart; }

    /**
     * Gets time end.
     *
     * @return the time end
     */
    public LocalDateTime getTimeEnd() { return timeEnd; }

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
     * Gets cost.
     *
     * @return the cost
     */
    public float getCost() { return cost; }

    /**
     * Arrives in preferred window boolean.
     *
     * @return the boolean
     */
    public boolean arrivesInPreferredWindow() {
        int hour = timeEnd.getHour();
        return hour >= 12 && hour <= 18;
    }
}
