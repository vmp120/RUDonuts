package com.example.project4;

import com.example.project4.classes.Coffee;
import com.example.project4.classes.MenuItem;
import com.example.project4.classes.Order;
import com.example.project4.classes.Sandwich;
import com.example.project4.classes.donuts.CakeDonut;
import com.example.project4.classes.donuts.DonutHole;
import com.example.project4.classes.donuts.SeasonalDonut;
import com.example.project4.classes.donuts.YeastDonut;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Class AllOrdersController for the AllOrders view, handling the functions and buttons
 *
 * @author Himani Mehta, Vaishvi Patel
 */
public class AllOrdersController {

    private MainController mainController;
    private Stage stage;
    private Scene primaryScene;
    private Stage primaryStage;

    @FXML private ListView<String> allOrdersList;          // List of all orders
    @FXML private ComboBox<Integer> orderList;       // Items inside selected order
    @FXML private TextField totalField;

    /**
     * Constructor for all orders, and check if orderList is null
     */
    public void initialize(){
        if (orderList != null) {
            orderList.setOnAction(event -> displaySelectedOrder());
        }
    }

    /**
     * Loads all orders into the orderList ComboBox.
     */
    @FXML
    public void loadAllOrders() {
        orderList.getItems().clear();
        allOrdersList.getItems().clear();
        totalField.clear();

        for (Order order : mainController.getAllOrders()) {
            int orderNum = order.getOrderNumber();
            orderList.getItems().add(orderNum);
        }
    }

    /**
     * Displays the items of the selected order in the ListView.
     */
    @FXML
    public void displaySelectedOrder() {
        Integer selectedOrderNum = orderList.getValue();

        if (selectedOrderNum == null) {
            allOrdersList.getItems().clear();
            totalField.clear();
            return;
        }

        // Find the order with the selected order number
        Order selectedOrder = null;
        for (Order order : mainController.getAllOrders()) {
            if (order.getOrderNumber() == selectedOrderNum) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            allOrdersList.getItems().clear();
            totalField.clear();
            return;
        }

        // Display the items in the ListView
        allOrdersList.getItems().clear();
        for (MenuItem item : selectedOrder.getItems()) {
            String formatted;

            // Format based on item type
            switch (item) {
                case CakeDonut cakeDonut -> formatted = item.toString();
                case DonutHole donutHole -> formatted = item.toString();
                case SeasonalDonut seasonalDonut -> formatted = item.toString();
                case YeastDonut yeastDonut -> formatted = item.toString();
                case Coffee coffee -> formatted = item.toString();
                case Sandwich sandwich -> formatted = item.toString();
                default -> {
                    // default formatting: name(quantity)
                    String name = item.getClass().getSimpleName().toLowerCase();
                    formatted = name + "(" + item.getQuantity() + ")";
                }
            }

            allOrdersList.getItems().add(formatted);
        }
        updateTotalAmount();
    }

    /**
     * Removes an entire order.
     */
    @FXML
    public void removeSelectedOrder() {
        Integer selectedOrderNum = orderList.getValue();

        if (selectedOrderNum == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select an order to remove.");
            alert.showAndWait();
            return;
        }

        // Find and remove the order
        Order orderToRemove = null;
        for (Order order : mainController.getAllOrders()) {
            if (order.getOrderNumber() == selectedOrderNum) {
                orderToRemove = order;
                break;
            }
        }

        if (orderToRemove != null) {
            mainController.getAllOrders().remove(orderToRemove);
        }

        // update UI
        loadAllOrders();
        Alert confirmation = new Alert(Alert.AlertType.INFORMATION);
        confirmation.setTitle("Order Removed");
        confirmation.setHeaderText(null);
        confirmation.setContentText("The selected order has been removed.");
        confirmation.showAndWait();
    }

    /**
     * Updates total amount of all orders
     */
    @FXML
    public void updateTotalAmount() {
        Integer selectedOrderNum = orderList.getValue();

        if (selectedOrderNum == null) {
            totalField.clear();
            return;
        }

        // Find the selected order
        Order selectedOrder = null;
        for (Order order : mainController.getAllOrders()) {
            if (order.getOrderNumber() == selectedOrderNum) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder != null) {
            double subtotal = 0;
            for (MenuItem item : selectedOrder.getItems()) {
                subtotal += item.price();
            }

            double total = subtotal * 1.06625;
            totalField.setText(String.format("$%.2f", total));
        }
    }

    /**
     * Exports all orders to a text file.
     * Opens a file chooser dialog for the user to select save location.
     */
    @FXML
    public void exportOrders() {
        if (mainController.getAllOrders().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Orders");
            alert.setHeaderText(null);
            alert.setContentText("There are no orders to export.");
            alert.showAndWait();
            return;
        }

        // Create file chooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Orders");
        fileChooser.setInitialFileName("orders.txt");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );
        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            try {
                writeOrdersToFile(file);
                Alert success = new Alert(Alert.AlertType.INFORMATION);
                success.setTitle("Export Successful");
                success.setHeaderText(null);
                success.setContentText("Orders have been exported successfully to:\n" + file.getAbsolutePath());
                success.showAndWait();

                allOrdersList.getItems().clear();
                mainController.getAllOrders().clear();
                orderList.getItems().clear();
                totalField.clear();
                mainController.resetOrderNumber();

            } catch (IOException e) {
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.setTitle("Export Failed");
                error.setHeaderText(null);
                error.showAndWait();
            }
        }
    }

    /**
     * Writes all orders to the specified file.
     * @param file The file to write to
     * @throws IOException If writing fails
     */
    private void writeOrdersToFile(File file) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (Order order : mainController.getAllOrders()) {

                writer.println("Order Number: " + order.getOrderNumber());
                writer.println("----------------------------------------");

                writer.println("Items:");
                for (MenuItem item : order.getItems()) {
                    String formatted;

                    switch (item) {
                        case CakeDonut cakeDonut -> formatted = item.toString();
                        case DonutHole donutHole -> formatted = item.toString();
                        case SeasonalDonut seasonalDonut -> formatted = item.toString();
                        case YeastDonut yeastDonut -> formatted = item.toString();
                        default -> {
                            String name = item.getClass().getSimpleName().toLowerCase();
                            formatted = name + "(" + item.getQuantity() + ")";
                        }
                    }

                    writer.println("  - " + formatted);
                }

                double subtotal = 0;
                for (MenuItem item : order.getItems()) {
                    subtotal += item.price();
                }
                double total = subtotal * 1.06625;

                writer.println();
                writer.println("Total: " + String.format("$%.2f", total));
                writer.println("========================================");
                writer.println();
            }
        }
    }

    /**
     * Sets the main controller and stage references to navigate between views
     * @param controller mainController instance
     * @param stage current stage
     * @param primaryStage primary stage used to return
     * @param primaryScene main scene displayed on primary stage
     */
    public void setMainController(MainController controller, Stage stage, Stage primaryStage, Scene primaryScene) {
        this.mainController = controller;
        this.stage = stage;
        this.primaryStage = primaryStage;
        this.primaryScene = primaryScene;

        if (allOrdersList != null) {
            loadAllOrders();
        }
    }

    /**
     * Displays the main application and updates window title
     */
    @FXML
    public void displayMain() {
        primaryStage.setScene(primaryScene);
        primaryStage.setTitle("Project 4 - Donut Shop");
        primaryStage.show();
    }
}
