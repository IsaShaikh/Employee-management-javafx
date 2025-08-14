package com.isa.employeeapp;

import com.isa.employeeapp.config.DatabaseConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Objects;

/**
 * The main class for the Employee Management Application.
 * This class launches the JavaFX application and sets up the primary stage.
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Load the FXML file for the main view
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("dashboard-view.fxml")));

            // Create a new scene with the loaded FXML content
            Scene scene = new Scene(root);

            // Set the title of the application window
            primaryStage.setTitle("Employee Management Dashboard");

            // Set the scene for the primary stage
            primaryStage.setScene(scene);

            // Prevent the window from being resized to maintain the design
            primaryStage.setResizable(true);

            // Show the application window
            primaryStage.show();

        } catch (IOException e) {
            // Print the stack trace if the FXML file fails to load
            e.printStackTrace();
        }
    }

    /**
     * The main method, which launches the JavaFX application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * This method is called when the application is closed.
     * It ensures the database connection is properly closed.
     */
    @Override
    public void stop() {
        DatabaseConnection.closeConnection();
        System.out.println("Application closed and database connection terminated.");
    }
}
