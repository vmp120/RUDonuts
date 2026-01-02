package com.example.project4;

import com.example.project4.classes.MenuItem;
import com.example.project4.classes.Order;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Main Controller for the application, handles navigation between views, manages the current order, keeps track of
 * placed orders, and maintains reference from stage and scene
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public class MainController {
    private Stage primaryStage; //the reference of the main window.
    private Scene primaryScene; //the ref. of the scene set to the primaryStage
    private Order currentOrder;
    private ArrayList<Order> allOrders;
    private static int orderNumber = 1;

    @FXML
    private Button bt;

    /**
     * Initializes the controller by creating a new current order
     * and initializing the list of all orders.
     */
    @FXML
    public void initialize() {
        currentOrder = new Order();
        allOrders = new ArrayList<>();
    }

    /**
     * Set the reference of the stage and scene before show()
     * @param stage the stage used to display the scene
     * @param scene the scene set to the stage
     */
    public void setPrimaryStage(Stage stage, Scene scene) {
        primaryStage = stage;
        primaryScene = scene;
    }

    /**
     * Adds a menu item to the current order.
     *
     * @param item the item to add
     */
    public void addToOrder(MenuItem item) {
        currentOrder.getItems().add(item);
    }

    /**
     * Retrieves the current order.
     *
     * @return the active Order instance
     */
    public Order getCurrentOrder() {
        return currentOrder;
    }

    /**
     * Retrieves all placed orders.
     *
     * @return list of all completed orders
     */
    public ArrayList<Order> getAllOrders() {
        return allOrders;
    }

    /**
     * Assigns a unique sequential order number to an order.
     *
     * @param order the order being assigned a number
     */
    public void assignOrderNumber(Order order) {
        order.setOrderNumber(orderNumber);
        orderNumber++;
    }

    /**
     * Replaces the current order with a new empty order.
     */
    public void createNewOrder() {
        currentOrder = new Order();
    }

    /**
     * Resets the  order numbering back to 1.
     */
    public void resetOrderNumber() {
        orderNumber = 1;
    }

    /**
     * Loads and displays the donut ordering view.
     */
    @FXML
    protected void displayDonut() {
        Stage view1 = new Stage();
        BorderPane root;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("donut-view.fxml"));
            root = (BorderPane) loader.load();
            Scene scene = new Scene(root, 500, 600);

            primaryStage.setScene(scene);
            primaryStage.setTitle("Ordering Donuts");
            primaryStage.show();
            DonutController DonutController = loader.getController();
            /*
              The statement below is to pass the references of the MainController objects
              to the SecondViewController object so the SecondViewController can call the
              public methods in the MainController or to navigate back to the main view.
             */
            DonutController.setMainController(this, view1, primaryStage, primaryScene);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ERROR");
            alert.setHeaderText("Loading donut-view.fxml.");
            alert.setContentText("Couldn't load donut-view.fxml.");
            alert.showAndWait();
        }
    }

    /**
     * Loads and displays the coffee ordering view.
     */
    @FXML
    protected void displayCoffee() {
        Stage view1 = new Stage(); //if we want to use a new window
        BorderPane root;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("coffee-view.fxml"));
            root = (BorderPane) loader.load();
            Scene scene = new Scene(root, 500, 600);

            primaryStage.setScene(scene);
            primaryStage.setTitle("Ordering Coffee");  // <--- Set the window title here
            primaryStage.show();
            CoffeeController CoffeeController = loader.getController();
            /*
              The statement below is to pass the references of the MainController objects
              to the SecondViewController object so the SecondViewController can call the
              public methods in the MainController or to navigate back to the main view.
             */
            CoffeeController.setMainController(this, view1, primaryStage, primaryScene);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ERROR");
            alert.setHeaderText("Loading coffee-view.fxml.");
            alert.setContentText("Couldn't load coffee-view.fxml.");
            alert.showAndWait();
        }
    }

    /**
     * Loads and displays the sandwich ordering view.
     */
    @FXML
    protected void displaySandwich() {
        Stage view1 = new Stage(); //if we want to use a new window
        BorderPane root;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("sandwich-view.fxml"));
            root = (BorderPane) loader.load();
            Scene scene = new Scene(root, 500, 600);

            primaryStage.setScene(scene);
            primaryStage.setTitle("Ordering Sandwich");  // <--- Set the window title here
            primaryStage.show();
            SandwichController SandwichController = loader.getController();
            /*
              The statement below is to pass the references of the MainController objects
              to the SecondViewController object so the SecondViewController can call the
              public methods in the MainController or to navigate back to the main view.
             */
            SandwichController.setMainController(this, view1, primaryStage, primaryScene);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ERROR");
            alert.setHeaderText("Loading sandwich-view.fxml.");
            alert.setContentText("Couldn't load sandwich-view.fxml.");
            alert.showAndWait();
        }
    }

    /**
     * Loads and displays the current order view.
     */
    @FXML
    protected void displayCurrent() {
        Stage view1 = new Stage(); //if we want to use a new window
        BorderPane root;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("current-order.fxml"));
            root = (BorderPane) loader.load();
            Scene scene = new Scene(root, 500, 600);

            primaryStage.setScene(scene);
            primaryStage.setTitle("Current Orders");  // <--- Set the window title here
            primaryStage.show();
            CurrentOrderController CurrentOrderController = loader.getController();
            CurrentOrderController.setMainController(this, view1, primaryStage, primaryScene);
            CurrentOrderController.loadOrder();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ERROR");
            alert.setHeaderText("Loading current-order.fxml.");
            alert.setContentText("Couldn't load current-order.fxml.");
            alert.showAndWait();
        }
    }

    /**
     * Loads and displays the all orders view.
     */
    @FXML
    protected void displayAll() {
        Stage view1 = new Stage(); //if we want to use a new window
        BorderPane root;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("all-orders.fxml"));
            root = (BorderPane) loader.load();
            Scene scene = new Scene(root, 500, 600);

            primaryStage.setScene(scene);
            primaryStage.setTitle("All Orders");  // <--- Set the window title here
            primaryStage.show();
            AllOrdersController AllOrdersController = loader.getController();
            AllOrdersController.setMainController(this, view1, primaryStage, primaryScene);
            //AllOrdersController.loadAllOrders();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ERROR");
            alert.setHeaderText("Loading all-orders.fxml.");
            alert.setContentText("Couldn't load all-orders.fxml.");
            alert.showAndWait();
        }
    }

}