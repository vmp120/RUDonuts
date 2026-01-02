package com.example.project4;

import com.example.project4.classes.MenuItem;
import com.example.project4.classes.Order;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller responsible for managing the current order view, displays items in the current order
 * and calculate the subtotal, tax, and total.
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public class CurrentOrderController {

    private MainController mainController;
    private AllOrdersController allOrdersController;
    private Stage stage;
    private Scene primaryScene;
    private Stage primaryStage;

    @FXML private ListView<String> currentOrderList;
    @FXML private TextField subtotalField;
    @FXML private TextField taxField;
    @FXML private TextField totalField;

    /**
     * Loads the current order into ListView
     */
    @FXML
    public void loadOrder(){
        currentOrderList.getItems().clear();
        for (MenuItem item : mainController.getCurrentOrder().getItems()) {
            currentOrderList.getItems().add(item.toString());
        }

        updateSubTotal();
        updateSalesTax();
        updateTotal();
    }

    /**
     * Display subtotal at top.
     */
    @FXML
    public void updateSubTotal(){
        double subtotal = 0;

        for (MenuItem item : mainController.getCurrentOrder().getItems()) {
            subtotal += item.price();
        }
        subtotalField.setText(String.format("$%.2f", subtotal));
    }

    /**
     * Display sales tax at top.
     */
    @FXML
    public void updateSalesTax(){
        double subtotal = 0;
        for (MenuItem item : mainController.getCurrentOrder().getItems()) {
            subtotal += item.price();
        }

        double tax = subtotal * 0.06625;
        taxField.setText(String.format("$%.2f", tax));
    }

    /**
     * Display total at top.
     */
    @FXML
    public void updateTotal(){
        double subtotal = 0;
        for (MenuItem item : mainController.getCurrentOrder().getItems()) {
            subtotal += item.price();
        }

        double total = subtotal * 1.06625;
        totalField.setText(String.format("$%.2f", total));
    }

    /**
     * Assigns an order number and adds it to the list of all orders and resets to a new order
     */
    @FXML
    public void placeOrder() {
        Order current = mainController.getCurrentOrder();
        if (current.getItems().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Empty Order");
            alert.setHeaderText(null);
            alert.setContentText("Cannot place an empty order.");
            alert.showAndWait();
            return;
        }

        mainController.assignOrderNumber(current);
        mainController.getAllOrders().add(current);
        mainController.createNewOrder();

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Complete");
        confirmation.setHeaderText(null);
        confirmation.setContentText("Order successfully placed.");
        confirmation.showAndWait();

        currentOrderList.getItems().clear();
        subtotalField.clear();
        taxField.clear();
        totalField.clear();
    }

    /**
     * Removes selected item from the current order and displays an error if no item is selected
     */
    @FXML
    public void removeSelectedOrder() {
        int index = currentOrderList.getSelectionModel().getSelectedIndex();

        //nothing selected
        if (index < 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select an item.");
            alert.showAndWait();
            return;
        }

        mainController.getCurrentOrder().getItems().remove(index);
        currentOrderList.getItems().remove(index);

        //update totals
        updateSubTotal();
        updateSalesTax();
        updateTotal();

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Complete");
        confirmation.setHeaderText(null);
        confirmation.setContentText("Item successfully removed.");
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