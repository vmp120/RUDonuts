package com.example.project4;

import com.example.project4.classes.*;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.ArrayList;

/**
 * CoffeeController class responsible for managing coffee customization menu
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public class CoffeeController {
    @FXML private ComboBox<String> coffeeSize;
    @FXML private CheckBox caramelAddin;
    @FXML private CheckBox milkAddin;
    @FXML private CheckBox vanillaAddin;
    @FXML private CheckBox creamAddin;
    @FXML private CheckBox mochaAddin;

    @FXML private TextField coffeeSubtotal;
    @FXML private TextField coffeeQuantity;

    private MainController mainController;
    private Stage stage;
    private Scene primaryScene;
    private Stage primaryStage;

    /**
     * Initializes coffee view and values associated such as size and quantity
     */
    @FXML
    public void initialize() {
        coffeeSize.getItems().addAll(CupSize.SHORT.getStringRep(), CupSize.TALL.getStringRep(), CupSize.GRANDE.getStringRep(), CupSize.VENTI.getStringRep());
        coffeeQuantity.textProperty().addListener((obs, old, newVal) -> updateSubTotal());
        coffeeSize.valueProperty().addListener((obs, old, newVal) -> { updateSubTotal(); });
        coffeeQuantity.setText("1");
    }

    /**
     * Updates subtotal to display depending on selected size, addins, and quantity
     */
    @FXML
    private void updateSubTotal() {
        double cost = 0;
        double quantity = 1;

        String cupSizeString = coffeeSize.getValue();
        CupSize cupSize = null;
        if(cupSizeString != null) {
            cupSize = CupSize.parseCupSize(cupSizeString);
            cost += cupSize.getCost();
        }

        if(caramelAddin.isSelected()) { cost += AddIns.CARAMEL.getCost(); }
        if(milkAddin.isSelected()) { cost += AddIns.MILK.getCost(); }
        if(vanillaAddin.isSelected()) { cost += AddIns.VANILLA.getCost(); }
        if(creamAddin.isSelected()) { cost += AddIns.WHIPPED_CREAM.getCost(); }
        if(mochaAddin.isSelected()) { cost += AddIns.MOCHA.getCost(); }

        String quantityString = coffeeQuantity.getText();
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
        coffeeSubtotal.setText(String.format("$%.2f", total));
    }

    /**
     * Creates a coffee object and adds it to the main order, sends an error message if no cup size
     */
    @FXML
    private void placeOrder() {
        int quantity = 1;
        ArrayList<AddIns> addIns = new ArrayList<>();

        String cupSizeString = coffeeSize.getValue();
        CupSize cupSize = null;
        if(cupSizeString != null) {
            cupSize = CupSize.parseCupSize(cupSizeString);
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please choose a size.");
            alert.showAndWait();
            return;
        }

        if(caramelAddin.isSelected()) { addIns.add(AddIns.CARAMEL); }
        if(milkAddin.isSelected()) { addIns.add(AddIns.MILK); }
        if(vanillaAddin.isSelected()) { addIns.add(AddIns.VANILLA); }
        if(creamAddin.isSelected()) { addIns.add(AddIns.WHIPPED_CREAM); }
        if(mochaAddin.isSelected()) { addIns.add(AddIns.MOCHA); }

        String quantityString = coffeeQuantity.getText();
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
        Coffee coffee = new Coffee(quantity, cupSize, addIns);
        mainController.addToOrder(coffee);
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

    /**
     * Navigate back to the main view.
     */
    @FXML
    public void displayMain() {
        primaryStage.setScene(primaryScene);
        primaryStage.setTitle("Project 4 - Donut Shop");
        primaryStage.show();
    }
}
