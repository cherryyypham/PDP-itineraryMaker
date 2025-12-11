package models;

/**
 * The type Lodging.
 */
public class Lodging {
    private String location;
    private float costPerNight;
    private int nights;

    /**
     * Instantiates a new Lodging.
     *
     * @param location     the location
     * @param costPerNight the cost per night
     * @param nights       the nights
     */
    public Lodging(String location, float costPerNight, int nights) {
        this.location = location;
        this.costPerNight = costPerNight;
        this.nights = nights;
    }

    /**
     * Gets location.
     *
     * @return the location
     */
    public String getLocation() { return location; }

    /**
     * Gets cost per night.
     *
     * @return the cost per night
     */
    public float getCostPerNight() { return costPerNight; }

    /**
     * Gets nights.
     *
     * @return the nights
     */
    public int getNights() { return nights; }

    /**
     * Gets total cost.
     *
     * @return the total cost
     */
    public float getTotalCost() { return costPerNight * nights; }
}