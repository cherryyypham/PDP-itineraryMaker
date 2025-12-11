package data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import models.Transportation;
import models.Lodging;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

/**
 * The type Data loader.
 */
public class DataLoader {

    private static final String DATA_DIRECTORY = "/Users/cherryyypham/github.com/PDP-itineraryMaker/src/main/java/data/";
    private Gson gson;

    /**
     * Instantiates a new Data loader.
     */
    public DataLoader() {
        this.gson = new Gson();
    }

    /**
     * Load transportation options list.
     *
     * @param origin      the origin
     * @param destination the destination
     * @param date        the date
     * @return the list
     * @throws IOException the io exception
     */
    public List<Transportation> loadTransportationOptions(String origin, String destination,
                                                          String date) throws IOException {
        String filename = generateTransportationFilename(origin, destination, date);
        FileReader reader = new FileReader(DATA_DIRECTORY + filename);
        Type listType = new TypeToken<List<Transportation>>(){}.getType();
        return gson.fromJson(reader, listType);
    }

    /**
     * Load lodging options list.
     *
     * @param location the location
     * @param duration the duration
     * @return the list
     * @throws IOException the io exception
     */
    public List<Lodging> loadLodgingOptions(String location, int duration) throws IOException {
        String filename = generateLodgingFilename(location, duration);
        FileReader reader = new FileReader(DATA_DIRECTORY + filename);
        Type listType = new TypeToken<List<Lodging>>(){}.getType();
        return gson.fromJson(reader, listType);
    }

    private String generateTransportationFilename(String origin, String destination, String date) {
        return String.format("transportation_%s_%s_%s.json",
                sanitize(origin), sanitize(destination), date);
    }

    private String generateLodgingFilename(String location, int duration) {
        return String.format("lodging_%s_%d.json", sanitize(location), duration);
    }

    private String sanitize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "_");
    }
}