
package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;

import model.Core.Medication;
import model.Core.Pharmacy;
import model.Enums.MedicationStatus;
import model.Exceptions.ValidationException;

import java.util.Optional;

public class PharmacyController {

    // ================= FXML COMPONENTS =================

    @FXML private Label totalMedicinesLabel;
    @FXML private Label lowStockLabel;
    @FXML private Label outOfStockLabel;

    @FXML private TextField searchField;

    @FXML private ToggleButton allFilterButton;
    @FXML private ToggleButton inStockFilterButton;
    @FXML private ToggleButton lowStockFilterButton;
    @FXML private ToggleButton outOfStockFilterButton;

    @FXML private Button addStockButton;
    @FXML private Button removeMedicineButton;

    @FXML private TableView<Medication> medicationTable;

    @FXML private TableColumn<Medication, String> nameColumn;
    @FXML private TableColumn<Medication, String> categoryColumn;
    @FXML private TableColumn<Medication, Integer> stockColumn;
    @FXML private TableColumn<Medication, Integer> reorderLevelColumn;
    @FXML private TableColumn<Medication, Double> unitPriceColumn;
    @FXML private TableColumn<Medication, MedicationStatus> statusColumn;

    @FXML private Label feedbackLabel;

    // ================= MODEL =================

    private Pharmacy pharmacy;

    private final ObservableList<Medication> medicationList =
            FXCollections.observableArrayList();

    private enum FilterType {
        ALL,
        IN_STOCK,
        LOW_STOCK,
        OUT_OF_STOCK
    }

    private FilterType currentFilter = FilterType.ALL;

    // ================= INITIALIZATION =================

    @FXML
    public void initialize() {

        // Connect table columns to Medication getters.
        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        stockColumn.setCellValueFactory(
                new PropertyValueFactory<>("stock"));

        reorderLevelColumn.setCellValueFactory(
                new PropertyValueFactory<>("reorderLevel"));

        unitPriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("unitPrice"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        medicationTable.setItems(medicationList);

        // Display prices in EGP.
        unitPriceColumn.setCellFactory(column ->
                new TableCell<Medication, Double>() {

                    @Override
                    protected void updateItem(Double price, boolean empty) {
                        super.updateItem(price, empty);

                        if (empty || price == null) {
                            setText(null);
                        } else {
                            setText(String.format("EGP %.2f", price));
                        }
                    }
                });

        // Display enum values without underscores.
        statusColumn.setCellFactory(column ->
                new TableCell<Medication, MedicationStatus>() {

                    @Override
                    protected void updateItem(
                            MedicationStatus status, boolean empty) {

                        super.updateItem(status, empty);

                        if (empty || status == null) {
                            setText(null);
                        } else {
                            setText(status.toString().replace('_', ' '));
                        }
                    }
                });

        // Put all filter buttons in one ToggleGroup.
        ToggleGroup filterGroup = new ToggleGroup();

        allFilterButton.setToggleGroup(filterGroup);
        inStockFilterButton.setToggleGroup(filterGroup);
        lowStockFilterButton.setToggleGroup(filterGroup);
        outOfStockFilterButton.setToggleGroup(filterGroup);

        allFilterButton.setSelected(true);

        // Apply search automatically while typing.
        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> applyFilters());

        // Enable stock actions only when a row is selected.
        medicationTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    boolean selected = newValue != null;

                    addStockButton.setDisable(!selected);
                    removeMedicineButton.setDisable(!selected);
                });

        addStockButton.setDisable(true);
        removeMedicineButton.setDisable(true);

        updateStatistics();
    }

    // ================= INITIALIZE PHARMACY CONTEXT =================

    public void initContext(Pharmacy pharmacy) {

        this.pharmacy = pharmacy;

        refreshTable();
    }

    private boolean ensureReady() {

        if (pharmacy == null) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Pharmacy Error",
                    "The pharmacy has not been initialized."
            );

            return false;
        }

        return true;
    }

    // ================= REFRESH TABLE =================

    private void refreshTable() {

        if (pharmacy == null) {
            return;
        }

        updateStatistics();
        applyFilters();
    }

    // ================= STATISTICS =================

    private void updateStatistics() {

        if (pharmacy == null) {

            totalMedicinesLabel.setText("0");
            lowStockLabel.setText("0");
            outOfStockLabel.setText("0");

            return;
        }

        totalMedicinesLabel.setText(
                String.valueOf(pharmacy.getMedications().size()));

        lowStockLabel.setText(
                String.valueOf(pharmacy.getLowStockMedications().size()));

        outOfStockLabel.setText(
                String.valueOf(pharmacy.getOutOfStockMedications().size()));
    }

    // ================= SEARCH AND FILTER =================

    private void applyFilters() {

        if (pharmacy == null) {
            medicationList.clear();
            return;
        }

        String searchText = searchField.getText();

        if (searchText == null) {
            searchText = "";
        }

        searchText = searchText.trim().toLowerCase();

        ObservableList<Medication> filteredList =
                FXCollections.observableArrayList();

        for (Medication medication : pharmacy.getMedications()) {

            boolean matchesSearch =
                    medication.getName()
                            .toLowerCase()
                            .contains(searchText);

            boolean matchesStatus;

            switch (currentFilter) {

                case IN_STOCK:
                    matchesStatus =
                            medication.getStatus() == MedicationStatus.IN_STOCK;
                    break;

                case LOW_STOCK:
                    matchesStatus =
                            medication.getStatus() == MedicationStatus.LOW_STOCK;
                    break;

                case OUT_OF_STOCK:
                    matchesStatus =
                            medication.getStatus() == MedicationStatus.OUT_OF_STOCK;
                    break;

                default:
                    matchesStatus = true;
                    break;
            }

            if (matchesSearch && matchesStatus) {
                filteredList.add(medication);
            }
        }

        medicationList.setAll(filteredList);
    }

    // ================= STATISTICS CARD HANDLERS =================

    @FXML
    private void handleTotalCardClick() {

        if (!ensureReady()) return;

        currentFilter = FilterType.ALL;
        allFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing all medications.");
    }

    @FXML
    private void handleLowStockCardClick() {

        if (!ensureReady()) return;

        currentFilter = FilterType.LOW_STOCK;
        lowStockFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing low-stock medications.");
    }

    @FXML
    private void handleOutOfStockCardClick() {

        if (!ensureReady()) return;

        currentFilter = FilterType.OUT_OF_STOCK;
        outOfStockFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing out-of-stock medications.");
    }

    // ================= FILTER BUTTON HANDLERS =================

    @FXML
    private void handleShowAll() {

        if (!ensureReady()) return;

        currentFilter = FilterType.ALL;
        allFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing all medications.");
    }

    @FXML
    private void handleInStockFilter() {

        if (!ensureReady()) return;

        currentFilter = FilterType.IN_STOCK;
        inStockFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing in-stock medications.");
    }

    @FXML
    private void handleLowStockFilter() {

        if (!ensureReady()) return;

        currentFilter = FilterType.LOW_STOCK;
        lowStockFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing low-stock medications.");
    }

    @FXML
    private void handleOutOfStockFilter() {

        if (!ensureReady()) return;

        currentFilter = FilterType.OUT_OF_STOCK;
        outOfStockFilterButton.setSelected(true);

        applyFilters();

        showFeedback("Showing out-of-stock medications.");
    }

    // ================= ADD MEDICATION =================

    @FXML
    private void handleAddMedicine() {

        if (!ensureReady()) return;

        Dialog<ButtonType> dialog = new Dialog<>();

        dialog.setTitle("Add Medication");
        dialog.setHeaderText("Enter the medication information");

        ButtonType addButton = new ButtonType(
                "Add Medication",
                ButtonBar.ButtonData.OK_DONE
        );

        dialog.getDialogPane().getButtonTypes().addAll(
                addButton,
                ButtonType.CANCEL
        );

        TextField nameField = new TextField();
        TextField categoryField = new TextField();
        TextField stockField = new TextField();
        TextField reorderField = new TextField();
        TextField priceField = new TextField();

        nameField.setPromptText("Medication name");
        categoryField.setPromptText("Category");
        stockField.setPromptText("Initial stock");
        reorderField.setPromptText("Reorder level");
        priceField.setPromptText("Unit price");

        GridPane grid = new GridPane();

        grid.setHgap(12);
        grid.setVgap(12);

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Category:"), 0, 1);
        grid.add(categoryField, 1, 1);

        grid.add(new Label("Initial Stock:"), 0, 2);
        grid.add(stockField, 1, 2);

        grid.add(new Label("Reorder Level:"), 0, 3);
        grid.add(reorderField, 1, 3);

        grid.add(new Label("Unit Price:"), 0, 4);
        grid.add(priceField, 1, 4);

        dialog.getDialogPane().setContent(grid);

        Button addDialogButton = (Button) dialog.getDialogPane()
                .lookupButton(addButton);

        addDialogButton.addEventFilter(ActionEvent.ACTION, event -> {

            try {

                String name = nameField.getText().trim();
                String category = categoryField.getText().trim();

                int stock = Integer.parseInt(stockField.getText().trim());
                int reorderLevel =
                        Integer.parseInt(reorderField.getText().trim());

                double unitPrice =
                        Double.parseDouble(priceField.getText().trim());

                Medication medication = new Medication(
                        name,
                        category,
                        stock,
                        reorderLevel,
                        unitPrice
                );

                boolean added = pharmacy.addMedication(medication);

                if (!added) {

                    event.consume();

                    showAlert(
                            Alert.AlertType.WARNING,
                            "Duplicate Medication",
                            "A medication with this name already exists."
                    );
                }

            } catch (NumberFormatException e) {

                event.consume();

                showAlert(
                        Alert.AlertType.ERROR,
                        "Invalid Input",
                        "Stock and reorder level must be whole numbers. " +
                                "Unit price must be a valid number."
                );

            } catch (ValidationException e) {

                event.consume();

                showAlert(
                        Alert.AlertType.ERROR,
                        "Validation Error",
                        String.join(", ", e.getErrors())
                );
            }
        });

        Optional<ButtonType> result = dialog.showAndWait();

        if (result.isPresent() && result.get() == addButton) {

            refreshTable();

            showFeedback("Medication added successfully.");
        }
    }

    // ================= ADD STOCK =================

    @FXML
    private void handleAddStock() {

        if (!ensureReady()) return;

        Medication selectedMedication =
                medicationTable.getSelectionModel().getSelectedItem();

        if (selectedMedication == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Selection",
                    "Please select a medication first."
            );

            return;
        }

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Add Stock");
        dialog.setHeaderText(
                "Add stock to " + selectedMedication.getName());

        dialog.setContentText("Enter quantity:");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        try {

            int quantity = Integer.parseInt(result.get().trim());

            boolean added = pharmacy.addStock(
                    selectedMedication.getName(),
                    quantity
            );

            if (added) {

                refreshTable();

                showFeedback("Stock added successfully.");

            } else {

                showAlert(
                        Alert.AlertType.ERROR,
                        "Invalid Quantity",
                        "The stock quantity could not be added. " +
                                "Enter a positive whole number."
                );
            }

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Input",
                    "Please enter a valid whole number."
            );
        }
    }

    // ================= REMOVE MEDICATION =================

    @FXML
    private void handleRemoveMedicine() {

        if (!ensureReady()) return;

        Medication selectedMedication =
                medicationTable.getSelectionModel().getSelectedItem();

        if (selectedMedication == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Selection",
                    "Please select a medication first."
            );

            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);

        confirmation.setTitle("Remove Medication");

        confirmation.setHeaderText(
                "Remove " + selectedMedication.getName() + "?");

        confirmation.setContentText(
                "Are you sure you want to remove this medication?"
        );

        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            boolean removed =
                    pharmacy.removeMedication(selectedMedication.getName());

            if (removed) {

                refreshTable();

                showFeedback("Medication removed successfully.");

            } else {

                showAlert(
                        Alert.AlertType.ERROR,
                        "Removal Failed",
                        "The medication could not be removed."
                );
            }
        }
    }

    // ================= FEEDBACK =================

    private void showFeedback(String message) {

        feedbackLabel.setText(message);
    }

    // ================= ALERTS =================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
