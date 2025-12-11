package ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Trip planner app.
 */
public class TripPlannerApp extends Application {
    private VBox destinationsContainer;
    private List<DestinationEntry> destinationEntries;
    private int destinationCounter = 1;

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Trip Planner");
        destinationEntries = new ArrayList<>();

        // Main container
        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label titleLabel = new Label("Plan Your Trip");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Form container
        VBox formContainer = new VBox(15);
        formContainer.setPadding(new Insets(20));
        formContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        formContainer.setMaxWidth(600);

        // Basic Info Grid
        GridPane basicInfoGrid = new GridPane();
        basicInfoGrid.setHgap(15);
        basicInfoGrid.setVgap(15);

        // Number of Travelers
        Label travelersLabel = new Label("Number of Travelers:");
        travelersLabel.setStyle("-fx-font-weight: bold;");
        Spinner<Integer> travelersSpinner = new Spinner<>();
        SpinnerValueFactory<Integer> travelersFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 20, 1);
        travelersSpinner.setValueFactory(travelersFactory);
        travelersSpinner.setEditable(true);
        travelersSpinner.setPrefWidth(200);

        // Budget
        Label budgetLabel = new Label("Budget ($):");
        budgetLabel.setStyle("-fx-font-weight: bold;");
        TextField budgetField = new TextField();
        budgetField.setPromptText("Enter budget amount");
        budgetField.setPrefWidth(200);

        // Budget validation
        budgetField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*\\.?\\d*")) {
                budgetField.setText(oldValue);
            }
        });

        // Origin
        Label originLabel = new Label("Origin:");
        originLabel.setStyle("-fx-font-weight: bold;");
        TextField originField = new TextField();
        originField.setPromptText("Departure city");
        originField.setPrefWidth(200);

        // Start Date
        Label startDateLabel = new Label("Start Date:");
        startDateLabel.setStyle("-fx-font-weight: bold;");
        DatePicker startDatePicker = new DatePicker();
        startDatePicker.setValue(LocalDate.now());
        startDatePicker.setPrefWidth(200);

        // Add basic info to grid
        int row = 0;
        basicInfoGrid.add(travelersLabel, 0, row);
        basicInfoGrid.add(travelersSpinner, 1, row++);

        basicInfoGrid.add(budgetLabel, 0, row);
        basicInfoGrid.add(budgetField, 1, row++);

        basicInfoGrid.add(originLabel, 0, row);
        basicInfoGrid.add(originField, 1, row++);

        basicInfoGrid.add(startDateLabel, 0, row);
        basicInfoGrid.add(startDatePicker, 1, row++);

        // Optimization Toggle
        Label optimizationLabel = new Label("Optimize For:");
        optimizationLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        ToggleGroup optimizationGroup = new ToggleGroup();

        RadioButton timeRadio = new RadioButton("Time");
        timeRadio.setToggleGroup(optimizationGroup);
        timeRadio.setSelected(true);

        RadioButton moneyRadio = new RadioButton("Money");
        moneyRadio.setToggleGroup(optimizationGroup);

        RadioButton comfortRadio = new RadioButton("Comfort");
        comfortRadio.setToggleGroup(optimizationGroup);

        HBox optimizationBox = new HBox(15);
        optimizationBox.getChildren().addAll(timeRadio, moneyRadio);

        // Destinations Section
        Separator separator1 = new Separator();
        separator1.setPadding(new Insets(10, 0, 10, 0));

        Label destinationsTitle = new Label("Destinations");
        destinationsTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        destinationsContainer = new VBox(10);

        // Add Destination Button
        Button addDestinationButton = new Button("+ Add Destination");
        addDestinationButton.setStyle(
                "-fx-background-color: #14213d; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 12px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 8 20; " +
                        "-fx-background-radius: 5;"
        );
        addDestinationButton.setOnMouseEntered(e ->
                addDestinationButton.setStyle(
                        "-fx-background-color: #00000; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 12px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-padding: 8 20; " +
                                "-fx-background-radius: 5;"
                )
        );
        addDestinationButton.setOnMouseExited(e ->
                addDestinationButton.setStyle(
                        "-fx-background-color: #14213d; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 12px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-padding: 8 20; " +
                                "-fx-background-radius: 5;"
                )
        );
        addDestinationButton.setOnAction(e -> addDestination());

        // Add first destination by default
        addDestination();

        // Submit Button
        Button submitButton = new Button("Generate Itinerary");
        submitButton.setStyle(
                "-fx-background-color: #14213d; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 10 30; " +
                        "-fx-background-radius: 5;"
        );
        submitButton.setOnMouseEntered(e ->
                submitButton.setStyle(
                        "-fx-background-color: #00000; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 14px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-padding: 10 30; " +
                                "-fx-background-radius: 5;"
                )
        );
        submitButton.setOnMouseExited(e ->
                submitButton.setStyle(
                        "-fx-background-color: #14213d; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 14px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-padding: 10 30; " +
                                "-fx-background-radius: 5;"
                )
        );

        submitButton.setOnAction(e -> {
            generateOptimizedItinerary(
                    travelersSpinner.getValue(),
                    budgetField.getText(),
                    originField.getText(),
                    startDatePicker.getValue(),
                    optimizationGroup
            );
        });

        HBox buttonBox = new HBox(submitButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        // Add everything to form container
        formContainer.getChildren().addAll(
                basicInfoGrid,
                new Separator(),
                optimizationLabel,
                optimizationBox,
                separator1,
                destinationsTitle,
                destinationsContainer,
                addDestinationButton
        );

        // Add everything to main container
        mainContainer.getChildren().addAll(titleLabel, formContainer, buttonBox);

        // Create scrollable scene
        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f5f5f5;");

        Scene scene = new Scene(scrollPane, 700, 750);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void generateOptimizedItinerary(int travelers, String budgetText,
                                            String origin, LocalDate startDate,
                                            ToggleGroup optimizationGroup) {
        try {
            // Validate inputs
            if (budgetText.trim().isEmpty()) {
                throw new IllegalArgumentException("Please enter a budget amount.");
            }
            if (origin.trim().isEmpty()) {
                throw new IllegalArgumentException("Please enter an origin city.");
            }
            if (startDate == null) {
                throw new IllegalArgumentException("Please select a start date.");
            }

            float budget = Float.parseFloat(budgetText);
            RadioButton selected = (RadioButton) optimizationGroup.getSelectedToggle();
            String optimization = selected.getText();

            // Collect destinations
            StringBuilder destinationsInfo = new StringBuilder();
            int totalDays = 0;
            for (int i = 0; i < destinationEntries.size(); i++) {
                DestinationEntry entry = destinationEntries.get(i);
                String destination = entry.getDestination();
                int days = entry.getDays();

                if (destination.isEmpty()) {
                    throw new IllegalArgumentException("Please fill in all destination fields.");
                }
                totalDays += days;
                destinationsInfo.append(String.format("\n%d. %s (%d days)",
                        i + 1, destination, days));
            }

            // Generate mock optimized output
            String mockOutput = generateMockOptimizedOutput(travelers, budget, origin,
                    startDate, totalDays, optimization);

            // Create custom scrollable dialog
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Optimized Trip Itinerary");
            alert.setHeaderText("Your Cost-Optimized Trip Plan");

            // Create TextArea for scrollable content
            TextArea textArea = new TextArea(mockOutput);
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setStyle("-fx-font-family: 'Courier New', monospace; -fx-font-size: 12px;");

            // Wrap in ScrollPane
            ScrollPane scrollPane = new ScrollPane(textArea);
            scrollPane.setFitToWidth(true);
            scrollPane.setFitToHeight(true);
            scrollPane.setPrefSize(600, 500);

            alert.getDialogPane().setContent(scrollPane);
            alert.setResizable(true);
            alert.getDialogPane().setPrefSize(650, 550);

            alert.showAndWait();

        } catch (NumberFormatException ex) {
            showErrorAlert("Invalid Input", "Please enter valid numbers for budget.");
        } catch (Exception ex) {
            showErrorAlert("Error", ex.getMessage());
        }
    }

    private String generateMockOptimizedOutput(int travelers, float budget, String origin,
                                               LocalDate startDate, int totalDays,
                                               String optimization) {
        // Mock data based on provided JSONs

        String transportation = "OurBus";
        double transportCost = 27.00;
        String departTime = "5:30 PM";
        String arriveTime = "10:00 PM";
        String departLocation = "Port Authority Bus Terminal, Gate 21";
        String arriveLocation = "177 Huntington Ave";
        String duration = "4h 30m";

        // Lodging: Boston Economy Motel is cheapest at $75/night
        String lodging = "Boston Economy Motel";
        double lodgingPerNight = 75.00;
        int nights = 5;
        double lodgingTotal = lodgingPerNight * nights;

        // Calculate total cost
        double transportRoundTrip = transportCost * 2; // Round trip
        double totalTransportCost = transportRoundTrip * travelers;
        double totalLodgingCost = lodgingTotal; // Assuming shared rooms
        double totalTripCost = totalTransportCost + totalLodgingCost;
        double budgetRemaining = budget - totalTripCost;

        LocalDate endDate = startDate.plusDays(nights);
        LocalDate returnDate = endDate.plusDays(1);

        StringBuilder output = new StringBuilder();
        output.append("═══════════════════════════════════════════\n");
        output.append("        COST-OPTIMIZED TRIP SUMMARY\n");
        output.append("═══════════════════════════════════════════\n\n");

        output.append(String.format("Trip Budget: $%.2f\n", budget));
        output.append(String.format("Total Trip Cost: $%.2f\n", totalTripCost));
        output.append(String.format("Budget Remaining: $%.2f\n\n", budgetRemaining));

        output.append("───────────────────────────────────────────\n");
        output.append("OUTBOUND TRANSPORTATION\n");
        output.append("───────────────────────────────────────────\n");
        output.append(String.format("Date: %s\n", startDate));
        output.append(String.format("Provider: %s\n", transportation));
        output.append(String.format("Cost: $%.2f per person ($%.2f total)\n",
                transportCost, transportCost * travelers));
        output.append(String.format("Departure: %s from %s\n", departTime, departLocation));
        output.append(String.format("Arrival: %s at %s\n", arriveTime, arriveLocation));
        output.append(String.format("Duration: %s (Direct, no transfers)\n\n", duration));

        output.append("───────────────────────────────────────────\n");
        output.append("LODGING\n");
        output.append("───────────────────────────────────────────\n");
        output.append(String.format("Hotel: %s\n", lodging));
        output.append(String.format("Check-in: %s\n", startDate));
        output.append(String.format("Check-out: %s\n", endDate));
        output.append(String.format("Nights: %d\n", nights));
        output.append(String.format("Cost per night: $%.2f\n", lodgingPerNight));
        output.append(String.format("Total lodging: $%.2f\n\n", lodgingTotal));

        output.append("───────────────────────────────────────────\n");
        output.append("RETURN TRANSPORTATION\n");
        output.append("───────────────────────────────────────────\n");
        output.append(String.format("Date: %s\n", returnDate));
        output.append(String.format("Provider: %s\n", transportation));
        output.append(String.format("Cost: $%.2f per person ($%.2f total)\n",
                transportCost, transportCost * travelers));
        output.append(String.format("Departure: %s from %s\n", departTime, arriveLocation));
        output.append(String.format("Arrival: %s at %s\n", arriveTime, departLocation));
        output.append(String.format("Duration: %s (Direct, no transfers)\n\n", duration));

        output.append("═══════════════════════════════════════════\n");
        output.append("COST BREAKDOWN\n");
        output.append("═══════════════════════════════════════════\n");
        output.append(String.format("Transportation: $%.2f\n", totalTransportCost));
        output.append(String.format("Lodging: $%.2f\n", totalLodgingCost));
        output.append(String.format("TOTAL: $%.2f\n", totalTripCost));
        output.append(String.format("\nBudget Remaining: $%.2f", budgetRemaining));

        if (budgetRemaining < 0) {
            output.append("\n\n⚠ WARNING: Trip exceeds budget!");
        } else {
            output.append(String.format("\n(Available for meals, activities, etc.)"));
        }

        return output.toString();
    }

    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText("An error occurred");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void addDestination() {
        DestinationEntry entry = new DestinationEntry(destinationCounter++);
        destinationEntries.add(entry);
        destinationsContainer.getChildren().add(entry.getContainer());
    }

    private void removeDestination(DestinationEntry entry) {
        destinationEntries.remove(entry);
        destinationsContainer.getChildren().remove(entry.getContainer());
    }

    /**
     * Inner class to represent a destination entry
     */
    private class DestinationEntry {
        private HBox container;
        private TextField destinationField;
        private Spinner<Integer> daysSpinner;
        private int id;

        public DestinationEntry(int id) {
            this.id = id;
            createUI();
        }

        private void createUI() {
            container = new HBox(10);
            container.setAlignment(Pos.CENTER_LEFT);
            container.setPadding(new Insets(5));
            container.setStyle("-fx-background-color: #ecf0f1; -fx-background-radius: 5;");

            Label numberLabel = new Label(id + ".");
            numberLabel.setStyle("-fx-font-weight: bold; -fx-min-width: 25;");

            destinationField = new TextField();
            destinationField.setPromptText("City name");
            destinationField.setPrefWidth(250);

            Label daysLabel = new Label("Days:");
            daysLabel.setStyle("-fx-font-weight: bold;");

            daysSpinner = new Spinner<>();
            SpinnerValueFactory<Integer> daysFactory =
                    new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 30, 3);
            daysSpinner.setValueFactory(daysFactory);
            daysSpinner.setEditable(true);
            daysSpinner.setPrefWidth(80);

            Button removeButton = new Button("Remove");
            removeButton.setStyle(
                    "-fx-background-color: #fca311; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-size: 11px; " +
                            "-fx-padding: 5 15; " +
                            "-fx-background-radius: 3;"
            );
            removeButton.setOnMouseEntered(e ->
                    removeButton.setStyle(
                            "-fx-background-color: #00000; " +
                                    "-fx-text-fill: white; " +
                                    "-fx-font-size: 11px; " +
                                    "-fx-padding: 5 15; " +
                                    "-fx-background-radius: 3;"
                    )
            );
            removeButton.setOnMouseExited(e ->
                    removeButton.setStyle(
                            "-fx-background-color: #fca311; " +
                                    "-fx-text-fill: white; " +
                                    "-fx-font-size: 11px; " +
                                    "-fx-padding: 5 15; " +
                                    "-fx-background-radius: 3;"
                    )
            );
            removeButton.setOnAction(e -> removeDestination(this));

            removeButton.visibleProperty().bind(
                    javafx.beans.binding.Bindings.size(destinationsContainer.getChildren()).greaterThan(1)
            );

            container.getChildren().addAll(
                    numberLabel, destinationField, daysLabel, daysSpinner, removeButton
            );
        }

        public HBox getContainer() {
            return container;
        }

        public String getDestination() {
            return destinationField.getText().trim();
        }

        public int getDays() {
            return daysSpinner.getValue();
        }
    }
}