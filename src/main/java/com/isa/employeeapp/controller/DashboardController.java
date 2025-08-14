package com.isa.employeeapp.controller;

import com.isa.employeeapp.dao.EmployeeDAO;
import com.isa.employeeapp.model.Employee;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.function.Predicate;

/**
 * Controller for the main dashboard view (dashboard-view.fxml).
 * Handles all user interactions and manages the state of the UI.
 */
public class DashboardController {

    // FXML UI Components
    @FXML private TableView<Employee> employeeTable;
    @FXML private TableColumn<Employee, Integer> idColumn;
    @FXML private TableColumn<Employee, String> nameColumn;
    @FXML private TableColumn<Employee, String> emailColumn;
    @FXML private TableColumn<Employee, String> positionColumn;
    @FXML private TableColumn<Employee, Double> salaryColumn;

    @FXML private TextField searchField;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField positionField;
    @FXML private TextField salaryField;

    @FXML private TextField minSalaryField;
    @FXML private TextField maxSalaryField;
    @FXML private Button clearFilterButton;

    // New button for full screen
    @FXML private Button fullscreenButton;

    @FXML private Button addButton;
    @FXML private Button updateButton;
    @FXML private Button deleteButton;
    @FXML private Button clearButton;

    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    private final ObservableList<Employee> employeeList = FXCollections.observableArrayList();
    private FilteredList<Employee> filteredData;

    /**
     * Initializes the controller class. This method is automatically called
     * after the FXML file has been loaded.
     */
    @FXML
    private void initialize() {
        // Set up the columns in the table using lambda expressions
        idColumn.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().id()).asObject());
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().name()));
        emailColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().email()));
        positionColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().position()));
        salaryColumn.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().salary()).asObject());

        // Load employee data from the database
        loadEmployeeData();

        // Add listener to the table selection to populate the form
        employeeTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> populateForm(newValue));

        // Set up combined filter for the search functionality
        setupCombinedFilter();
    }

    /**
     * Toggles the application's full-screen mode.
     */
    @FXML
    private void toggleFullScreen() {
        Stage stage = (Stage) fullscreenButton.getScene().getWindow();
        stage.setFullScreen(!stage.isFullScreen());
    }

    /**
     * Loads employee data from the database and populates the table.
     */
    private void loadEmployeeData() {
        employeeList.setAll(employeeDAO.getAllEmployees());
        filteredData = new FilteredList<>(employeeList, p -> true);
        employeeTable.setItems(filteredData);
    }

    /**
     * Sets up a combined filter for the TableView that listens to changes
     * in the search field and the salary filter fields.
     */
    private void setupCombinedFilter() {
        // Add listeners to all filter fields
        searchField.textProperty().addListener((obs, old, val) -> applyFilters());
        minSalaryField.textProperty().addListener((obs, old, val) -> applyFilters());
        maxSalaryField.textProperty().addListener((obs, old, val) -> applyFilters());
    }

    /**
     * Applies all active filters to the employee list.
     */
    private void applyFilters() {
        String searchText = searchField.getText().toLowerCase();
        String minSalaryText = minSalaryField.getText();
        String maxSalaryText = maxSalaryField.getText();

        // Parse salary inputs, defaulting if invalid or empty
        double minSalary = parseDouble(minSalaryText, Double.MIN_VALUE);
        double maxSalary = parseDouble(maxSalaryText, Double.MAX_VALUE);

        // Create predicates for each filter
        Predicate<Employee> textPredicate = employee -> {
            if (searchText.isEmpty()) {
                return true;
            }
            return employee.name().toLowerCase().contains(searchText) ||
                    employee.email().toLowerCase().contains(searchText) ||
                    employee.position().toLowerCase().contains(searchText);
        };

        Predicate<Employee> salaryPredicate = employee ->
                employee.salary() >= minSalary && employee.salary() <= maxSalary;

        // Combine predicates and apply to the filtered list
        filteredData.setPredicate(textPredicate.and(salaryPredicate));
    }

    /**
     * Helper method to parse a string to a double.
     * @param text The string to parse.
     * @param defaultValue The value to return if parsing fails.
     * @return The parsed double or the default value.
     */
    private double parseDouble(String text, double defaultValue) {
        if (text == null || text.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return defaultValue; // Or handle error appropriately
        }
    }


    /**
     * Clears the salary filter fields and reapplies the filters.
     */
    @FXML
    private void clearSalaryFilter() {
        minSalaryField.clear();
        maxSalaryField.clear();
        // applyFilters() will be called automatically by the listeners
    }


    /**
     * Handles the action of the "Add Employee" button.
     * Validates input and adds a new employee to the database.
     */
    @FXML
    private void addEmployee() {
        if (!isInputValid()) return;

        // --- NEW: Check for unique email ---
        if (employeeDAO.isEmailExists(emailField.getText(), 0)) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "This email address is already in use.");
            return;
        }

        Employee newEmployee = new Employee(
                0, // ID is auto-generated by the database
                nameField.getText(),
                emailField.getText(),
                positionField.getText(),
                Double.parseDouble(salaryField.getText())
        );

        if (employeeDAO.addEmployee(newEmployee)) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Employee added successfully.");
            loadEmployeeData(); // Reload and re-apply filters
            setupCombinedFilter(); // Re-setup listeners on the new list
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to add employee.");
        }
    }

    /**
     * Handles the action of the "Update" button.
     * Updates the selected employee's information.
     */
    @FXML
    private void updateEmployee() {
        Employee selectedEmployee = employeeTable.getSelectionModel().getSelectedItem();
        if (selectedEmployee == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select an employee to update.");
            return;
        }

        if (!isInputValid()) return;

        // --- NEW: Check if any data was actually changed ---
        Employee updatedEmployee = new Employee(
                selectedEmployee.id(),
                nameField.getText(),
                emailField.getText(),
                positionField.getText(),
                Double.parseDouble(salaryField.getText())
        );

        if (selectedEmployee.equals(updatedEmployee)) {
            showAlert(Alert.AlertType.INFORMATION, "No Changes", "No changes were detected for this employee.");
            return;
        }

        // --- NEW: Check for unique email on update ---
        if (employeeDAO.isEmailExists(updatedEmployee.email(), updatedEmployee.id())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "This email address is already in use by another employee.");
            return;
        }

        if (employeeDAO.updateEmployee(updatedEmployee)) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Employee updated successfully.");
            loadEmployeeData();
            setupCombinedFilter();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to update employee.");
        }
    }

    /**
     * Handles the action of the "Delete" button.
     * Deletes the selected employee from the database.
     */
    @FXML
    private void deleteEmployee() {
        Employee selectedEmployee = employeeTable.getSelectionModel().getSelectedItem();
        if (selectedEmployee == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select an employee to delete.");
            return;
        }

        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirm Deletion");
        confirmationAlert.setHeaderText("Delete Employee: " + selectedEmployee.name());
        confirmationAlert.setContentText("Are you sure you want to delete this employee?");

        Optional<ButtonType> result = confirmationAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            if (employeeDAO.deleteEmployee(selectedEmployee.id())) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Employee deleted successfully.");
                loadEmployeeData();
                setupCombinedFilter();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to delete employee.");
            }
        }
    }

    /**
     * Clears all input fields in the form.
     */
    @FXML
    private void clearForm() {
        employeeTable.getSelectionModel().clearSelection();
        nameField.clear();
        emailField.clear();
        positionField.clear();
        salaryField.clear();
        nameField.requestFocus();
    }

    /**
     * Populates the form fields with the data of the selected employee.
     *
     * @param employee The employee selected in the table.
     */
    private void populateForm(Employee employee) {
        if (employee != null) {
            nameField.setText(employee.name());
            emailField.setText(employee.email());
            positionField.setText(employee.position());
            salaryField.setText(String.valueOf(employee.salary()));
        }
    }

    /**
     * Validates the user input in the form fields.
     *
     * @return true if the input is valid, false otherwise.
     */
    private boolean isInputValid() {
        String errorMessage = "";

        if (nameField.getText() == null || nameField.getText().trim().isEmpty()) {
            errorMessage += "Name is required.\n";
        }
        if (emailField.getText() == null || emailField.getText().trim().isEmpty()) {
            errorMessage += "Email is required.\n";
        } else if (!emailField.getText().matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}")) {
            errorMessage += "Invalid email format.\n";
        }
        if (positionField.getText() == null || positionField.getText().trim().isEmpty()) {
            errorMessage += "Position is required.\n";
        }
        if (salaryField.getText() == null || salaryField.getText().trim().isEmpty()) {
            errorMessage += "Salary is required.\n";
        } else {
            try {
                Double.parseDouble(salaryField.getText());
            } catch (NumberFormatException e) {
                errorMessage += "Salary must be a valid number.\n";
            }
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            showAlert(Alert.AlertType.ERROR, "Invalid Fields", errorMessage);
            return false;
        }
    }

    /**
     * A helper method to show alerts to the user.
     *
     * @param alertType The type of alert (e.g., INFORMATION, ERROR).
     * @param title     The title of the alert window.
     * @param message   The message to display in the alert.
     */
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
