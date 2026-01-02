package com.example.project4;

import com.example.project4.classes.*;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.ArrayList;

/**
 * Controller class for handling sandwich customization and ordering.
 *
 * @author Himani Mehta, Vaishvi Patel
 */
public class SandwichController {

    // all options
    @FXML private ToggleGroup breadGroup;
    @FXML private ToggleGroup proteinGroup;
    @FXML private CheckBox lettuceAddon;
    @FXML private CheckBox tomatoAddon;
    @FXML private CheckBox cheeseAddon;
    @FXML private CheckBox onionsAddon;

    // order parts
    @FXML private TextField subtotalSandwich;
    @FXML private TextField sandwichQuantity;

    private MainController mainController;
    private Stage stage;
    private Scene primaryScene;
    private Stage primaryStage;

    /**
     * Initializes the controller by setting default values and listeners.
     */
    @FXML
    public void initialize() {
        sandwichQuantity.textProperty().addListener((obs, old, newVal) -> updateSubTotal());
        sandwichQuantity.setText("1");
    }

    /**
     * Updates the displayed subtotal based on the selected protein,
     * add-ons, and quantity. Handles invalid quantity input by resetting to 1.
     */
    @FXML
    private void updateSubTotal() {
        double cost = 0;
        int quantity = 1;

        RadioButton proteinButton = (RadioButton) proteinGroup.getSelectedToggle();
        if (proteinButton != null) {
            Protein protein = Protein.parseProtein(proteinButton.getText());
            if (protein != null) {
                cost += protein.getCost();
            }
        }

        if (lettuceAddon.isSelected()) { cost += AddOns.LETTUCE.getCost(); }
        if (tomatoAddon.isSelected()) { cost += AddOns.TOMATOES.getCost(); }
        if (cheeseAddon.isSelected()) { cost += AddOns.CHEESE.getCost(); }
        if (onionsAddon.isSelected()) { cost += AddOns.ONIONS.getCost(); }

        String quantityString = sandwichQuantity.getText();
        if (quantityString != null && !quantityString.trim().isEmpty()) {
            try {
                quantity = Integer.parseInt(quantityString.trim());
                if (quantity < 1) {
                    quantity = 1;
                }
            } catch (NumberFormatException e) {
                quantity = 1;
            }
        }

        double total = cost * quantity;
        subtotalSandwich.setText(String.format("$%.2f", total));
    }

    /**
     * Creates a Sandwich object based on the user's selections and adds it to the main order.
     * Displays alerts when required fields (bread, protein, or valid quantity) are missing.
     */
    @FXML
    private void placeOrder() {
        ArrayList<AddOns> sandwichAddons = new ArrayList<>();
        int quantity = 1;

        RadioButton breadButton = (RadioButton) breadGroup.getSelectedToggle();
        RadioButton proteinButton = (RadioButton) proteinGroup.getSelectedToggle();
        String quantityString = sandwichQuantity.getText();

        Bread bread = null;
        if(breadButton != null) {
            bread = Bread.parseBread(breadButton.getText());
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a bread.");
            alert.showAndWait();
            return;
        }

        Protein protein = null;
        if(proteinButton != null) {
            protein = Protein.parseProtein(proteinButton.getText());
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a protein.");
            alert.showAndWait();
            return;
        }
        if(lettuceAddon.isSelected()) {
            sandwichAddons.add(AddOns.LETTUCE);
        };
        if(tomatoAddon.isSelected()) {
            sandwichAddons.add(AddOns.TOMATOES);
        };
        if(cheeseAddon.isSelected()) {
            sandwichAddons.add(AddOns.CHEESE);
        };
        if(onionsAddon.isSelected()) {
            sandwichAddons.add(AddOns.ONIONS);
        };

        if(quantityString != null) {
            try {
                quantity = Integer.parseInt(quantityString);
            }
            catch(IllegalArgumentException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("No Selection");
                alert.setHeaderText(null);
                alert.setContentText("Please input an integer.");
                alert.showAndWait();
                return;
            }
        }
        Sandwich sandwich = new Sandwich(quantity, bread, protein, sandwichAddons);
        mainController.addToOrder(sandwich);
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Complete");
        confirmation.setHeaderText(null);
        confirmation.setContentText("Item successfully added.");
        confirmation.showAndWait();
    }

    /**
     * Sets controller and references to navigate back to main
     * @param controller mainController instance
     * @param stage current window stage
     * @param primaryStage primary application stage
     * @param primaryScene the scene to return to
     */
    public void setMainController (MainController controller, Stage stage, Stage primaryStage, Scene primaryScene) {
        mainController = controller;
        this.stage = stage;
        this.primaryStage = primaryStage;
        this.primaryScene = primaryScene;
    }

    @FXML
    /**
     * Navigate back to the main view.
     */
    public void displayMain() {
        primaryStage.setScene(primaryScene);
        primaryStage.setTitle("Project 4 - Donut Shop");
        primaryStage.show();
    }

}
