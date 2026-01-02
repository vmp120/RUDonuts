package com.example.project4;

import com.example.project4.classes.MenuItem;
import com.example.project4.classes.donuts.CakeDonut;
import com.example.project4.classes.donuts.DonutHole;
import com.example.project4.classes.donuts.SeasonalDonut;
import com.example.project4.classes.donuts.YeastDonut;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.util.ArrayList;

/**
 * Controller responsible for managing the donut ordering
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public class DonutController {
    @FXML private ComboBox<String> donutType;
    @FXML private TextField donutQuantity;
    @FXML private ListView<String> donutPossibleChoices;
    @FXML private ListView<String> donutChosen;
    @FXML private ImageView donutImage;
    @FXML private TextField donutSubTotal;

    @FXML private ObservableList<String> yeastFlavors;
    @FXML private ObservableList<String> cakeFlavors;
    @FXML private ObservableList<String> donutHoleFlavors;
    @FXML private ObservableList<String> seasonalFlavors;

    private MainController mainController;
    private Stage stage;
    private Scene primaryScene;
    private Stage primaryStage;

    /**
     * Initializes the combo boxes, flavor lists, default quantities, etc
     */
    @FXML
    public void initialize() {
        donutType.getItems().add("Yeast Donut");
        donutType.getItems().add("Cake Donut");
        donutType.getItems().add("Donut Hole");
        donutType.getItems().add("Seasonal Donut");

        donutQuantity.setText("1");

        yeastFlavors = FXCollections.observableArrayList();
        cakeFlavors = FXCollections.observableArrayList();
        donutHoleFlavors = FXCollections.observableArrayList();
        seasonalFlavors = FXCollections.observableArrayList();

        yeastFlavors.addAll("Strawberry Frosted", "Chocolate Frosted", "Cream", "S'mores",
                "Powdered", "Old Fashioned");
        cakeFlavors.addAll("Strawberry", "Chocolate", "Coffee");
        donutHoleFlavors.addAll("Jelly", "Glazed", "Sprinkle");
        seasonalFlavors.addAll("Spooky", "Pumpkin Spice");

        donutSubTotal.setText("$0.00");
        donutQuantity.textProperty().addListener((obs, old, newVal) -> updateSubTotal());
    }

    /**
     * Updates list of available flavors and associated donut image
     */
    @FXML
    private void setFlavors() {
        String type = donutType.getValue();
        Image yeast = new Image(getClass().getResourceAsStream("/com/example/project4/images/yeast-donut.png"));
        Image cake = new Image(getClass().getResourceAsStream("/com/example/project4/images/cake-donut.png"));
        Image hole = new Image(getClass().getResourceAsStream("/com/example/project4/images/donut-holes.png"));
        Image seasonal = new Image(getClass().getResourceAsStream("/com/example/project4/images/seasonal-donut.png"));

        switch (type) {
            case "Yeast Donut" -> {
                donutPossibleChoices.setItems(FXCollections.observableArrayList(yeastFlavors));
                donutImage.setImage(yeast);
            }
            case "Cake Donut" -> {
                donutPossibleChoices.setItems(FXCollections.observableArrayList(cakeFlavors));
                donutImage.setImage(cake);
            }
            case "Donut Hole" -> {
                donutPossibleChoices.setItems(FXCollections.observableArrayList(donutHoleFlavors));
                donutImage.setImage(hole);
            }
            case "Seasonal Donut" -> {
                donutPossibleChoices.setItems(FXCollections.observableArrayList(seasonalFlavors));
                donutImage.setImage(seasonal);
            }
        }
    }

    /**
     * Moves the selected flavor from list of choices to chosen list and updates totals
     */
    @FXML
    private void chooseFlavors() {
        String type = donutType.getValue();
        if(type == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Type Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a donut type first.");
            alert.showAndWait();
            return;
        }

        String quantityString = donutQuantity.getText();
        if(quantityString.isEmpty()) {
            quantityString = "1";
        }
        try {
            Integer.parseInt(quantityString);
        }
        catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid input");
            alert.setHeaderText(null);
            alert.setContentText("Please input an integer.");
            alert.showAndWait();
            return;
        }
        MultipleSelectionModel<String> selectDonut = donutPossibleChoices.getSelectionModel();
        String flavor = selectDonut.getSelectedItem();
        if(flavor == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a flavor.");
            alert.showAndWait();
            return;
        }
        donutChosen.getItems().add(flavor + "(" + quantityString + ")");
        donutPossibleChoices.getItems().remove(flavor);
        updateSubTotal();
    }

    /**
     * Removes a previously chosen flavor and returns it back to the list of choices, updates totals
     */
    @FXML
    private void deselectFlavors() {
        MultipleSelectionModel<String> deselectDonut = donutChosen.getSelectionModel();
        String flavor = deselectDonut.getSelectedItem();
        if(flavor == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a flavor.");
            alert.showAndWait();
            return;
        }
        donutPossibleChoices.getItems().add(flavor.substring(0, flavor.indexOf("(")));
        donutChosen.getItems().remove(flavor);
        updateSubTotal();
    }

    /**
     * Recalculates and updates the subtotal based on selected donut item
     */
    @FXML
    private void updateSubTotal() {
        if (donutChosen.getItems().isEmpty()) {
            donutSubTotal.setText("$0.00");
            return;
        }

        ArrayList<MenuItem> donuts = new ArrayList<>();
        for(String entry : donutChosen.getItems()) {
            String flavor = entry.substring(0, entry.indexOf("("));
            int start = entry.indexOf("(");
            int end = entry.indexOf(")");
            String qtyString = entry.substring(start + 1, end);
            int quantity = Integer.parseInt(qtyString);

            // Check which list contains this flavor
            if(yeastFlavors.contains(flavor)) {
                donuts.add(new YeastDonut(quantity, flavor));
            } else if(cakeFlavors.contains(flavor)) {
                donuts.add(new CakeDonut(quantity, flavor));
            } else if(donutHoleFlavors.contains(flavor)) {
                donuts.add(new DonutHole(quantity, flavor));
            } else if(seasonalFlavors.contains(flavor)) {
                donuts.add(new SeasonalDonut(quantity, flavor));
            }
        }

        double total = 0;
        for(MenuItem m : donuts) {
            total += m.price();
        }
        donutSubTotal.setText(String.format("$%.2f", total));
    }

    /**
     * Sends the selected donut item to the main order and shows a confirmation message
     */
    @FXML
    private void placeOrder() {
        String type = donutType.getValue();
        if(type == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a type.");
            alert.showAndWait();
            return;
        }
        if (donutChosen.getItems().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a flavor.");
            alert.showAndWait();
            return;
        }

        // Send each selected donut to the main order
        for (String item : donutChosen.getItems()) {
            int startIndex = item.indexOf("(");
            int endIndex = item.indexOf(")");
            String flavor = item.substring(0, startIndex);
            int quantity = Integer.parseInt(item.substring(startIndex + 1, endIndex));

            MenuItem donut = null;

            // Check which list contains this flavor
            if(yeastFlavors.contains(flavor)) {
                donut = new YeastDonut(quantity, flavor);
            } else if(cakeFlavors.contains(flavor)) {
                donut = new CakeDonut(quantity, flavor);
            } else if(donutHoleFlavors.contains(flavor)) {
                donut = new DonutHole(quantity, flavor);
            } else if(seasonalFlavors.contains(flavor)) {
                donut = new SeasonalDonut(quantity, flavor);
            }
            mainController.addToOrder(donut);
        }
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Complete");
        confirmation.setHeaderText(null);
        confirmation.setContentText("Item successfully added.");
        confirmation.showAndWait();

        resetAllLists();
        updateSubTotal();
    }

    /**
     * Restores all the donut flavor lists to the original choices
     */
    private void resetAllLists() {

        yeastFlavors.clear();
        cakeFlavors.clear();
        donutHoleFlavors.clear();
        seasonalFlavors.clear();

        yeastFlavors.addAll("Strawberry Frosted", "Chocolate Frosted", "Cream", "S'mores",
                "Powdered", "Old Fashioned");
        cakeFlavors.addAll("Strawberry", "Chocolate", "Coffee");
        donutHoleFlavors.addAll("Jelly", "Glazed", "Sprinkle");
        seasonalFlavors.addAll("Spooky", "Pumpkin Spice");

        donutChosen.getItems().clear();

        String currentType = donutType.getValue();
        if (currentType != null) {
            setFlavors();
        } else {
            donutPossibleChoices.getItems().clear();
        }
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
