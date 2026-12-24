/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testmaven;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import java.io.File;


/**
 *
 * @author ASUS
 */
public class EditItemReloved extends Application {

    // Theme colours
    private final String PINK = "#D6336C";
    private final String CREAM = "#F5F1E7";
    private final String WHITE = "#FFFFFF";
    private final String DARK = "#292D2F";
    private final String GREY = "#777777";

    private Stage stage;

    // Shared Item object
    private Item item = new Item(
        "I001",
        "Baju Kurung Kedah",
        "Never worn. Accidentally bought the wrong size.",
        35.00,
        "Like New",
        "Available"
    );

    private TextField nameField;
    private TextField priceField;
    private TextArea descriptionField;
    private ComboBox<String> conditionBox;
    private ComboBox<String> statusBox;

    // Item model
    public static class Item {

        String itemID;
        String itemName;
        String description;
        double price;
        String condition;
        String status;
        String imagePath;

        public Item(String id, String name, String description,
                    double price, String condition, String status) {

            this.itemID = id;
            this.itemName = name;
            this.description = description;
            this.price = price;
            this.condition = condition;
            this.status = status;
        }

        // Update item details
        public void updateDetails(String name, String description,
                                  double price, String condition) {

            this.itemName = name;
            this.description = description;
            this.price = price;
            this.condition = condition;
        }

        // Change item status
        public void changeStatus(String status) {
            this.status = status;
        }

        // Display item details
        public void displayItem() {

            System.out.println("Item: " + itemName);
            System.out.println("Price: RM " + price);
            System.out.println("Condition: " + condition);
            System.out.println("Status: " + status);
        }
    }
    private ImageView imagePreview;
    private String selectedImagePath = null;

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;

        showEditScreen();

        stage.setTitle("ReLoved! - Edit Item");
        stage.setWidth(850);
        stage.setHeight(750);
        stage.show();
    }

    // HEADER
    private HBox createHeader(String title, String subtitle) {

        Label heading = new Label(title);
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 27));
        heading.setStyle("-fx-text-fill: white;");

        Label sub = new Label(subtitle);
        sub.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");

        VBox text = new VBox(5, heading, sub);

        HBox header = new HBox(text);
        header.setPadding(new Insets(22, 30, 22, 30));
        header.setStyle("-fx-background-color: " + PINK + ";");

        return header;
    }

    // COMMON CARD STYLE
    private VBox createCard() {

        VBox card = new VBox(15);
        card.setPadding(new Insets(25));

        card.setStyle(
            "-fx-background-color: " + WHITE + ";" +
            "-fx-background-radius: 18;" +
            "-fx-border-color: #E5E0D7;" +
            "-fx-border-radius: 18;"
        );

        return card;
    }

    // LABEL STYLE
    private Label createLabel(String text) {

        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        label.setStyle("-fx-text-fill: " + DARK + ";");

        return label;
    }

    // TEXT FIELD STYLE
    private String fieldStyle() {

        return "-fx-background-color: white;" +
               "-fx-border-color: #D8D4CB;" +
               "-fx-border-radius: 9;" +
               "-fx-background-radius: 9;" +
               "-fx-padding: 12;" +
               "-fx-font-size: 14px;";
    }

    // BUTTON STYLE
    private Button createButton(String text) {

        Button button = new Button(text);

        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(48);

        button.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        button.setStyle(
            "-fx-background-color: " + PINK + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;"
        );

        return button;
    }

    // SCREEN 1: SELLER EDIT ITEM
    private void showEditScreen() {

        VBox page = new VBox(20);
        page.setStyle("-fx-background-color: " + CREAM + ";");

        page.getChildren().add(
            createHeader("Edit Item", "")
        );

        VBox content = new VBox(20);
        content.setPadding(new Insets(25, 35, 30, 35));

        VBox form = createCard();

        Label title = new Label("Edit Item Details");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 21));
        title.setStyle("-fx-text-fill: " + DARK + ";");
        
        // Item Image
        selectedImagePath = item.imagePath;

        imagePreview = new ImageView();
        imagePreview.setFitWidth(180);
        imagePreview.setFitHeight(150);
        imagePreview.setPreserveRatio(true);

        if (selectedImagePath != null) {
            imagePreview.setImage(new Image(selectedImagePath));
        }

        Button chooseImageButton = new Button("Choose Image");

        chooseImageButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {

                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Select Item Image");

                    fileChooser.getExtensionFilters().addAll(
                        new FileChooser.ExtensionFilter(
                            "Image Files", "*.png", "*.jpg", "*.jpeg"
                        )
                    );

                    File selectedFile = fileChooser.showOpenDialog(stage);

                    if (selectedFile != null) {
                        selectedImagePath = selectedFile.toURI().toString();

                        imagePreview.setImage(
                            new Image(selectedImagePath)
                        );
                    }
                }
            }
        );

        VBox imageSection = new VBox(10);
        imageSection.getChildren().addAll(
            imagePreview,
            chooseImageButton
        );

        // Item ID
        TextField idField = new TextField(item.itemID);
        idField.setEditable(false);
        idField.setStyle(fieldStyle());

        // Item Name
        nameField = new TextField(item.itemName);
        nameField.setPromptText("Enter item name");
        nameField.setStyle(fieldStyle());

        // Description
        descriptionField = new TextArea(item.description);
        descriptionField.setPromptText("Enter item description");
        descriptionField.setPrefRowCount(3);
        descriptionField.setWrapText(true);
        descriptionField.setStyle(fieldStyle());
        
        // Price
        priceField = new TextField(String.valueOf(item.price));
        priceField.setPromptText("Price (RM)");
        priceField.setStyle(fieldStyle());

        // Condition
        conditionBox = new ComboBox<>();

        conditionBox.getItems().addAll(
            "Like New", "Good", "Fair"
        );

        conditionBox.setValue(item.condition);
        conditionBox.setMaxWidth(Double.MAX_VALUE);
        conditionBox.setStyle(fieldStyle());

        // Status
        statusBox = new ComboBox<>();

        statusBox.getItems().addAll(
            "Available", "Reserved", "Sold"
        );

        statusBox.setValue(item.status);
        statusBox.setMaxWidth(Double.MAX_VALUE);
        statusBox.setStyle(fieldStyle());

        // Add form components
        form.getChildren().addAll(
            title,
            createLabel("Item Image"),
            imageSection,
            createLabel("Item ID"),
            idField,
            createLabel("Item Name"),
            nameField,
            createLabel("Description"),
            descriptionField,
            createLabel("Price (RM)"),
            priceField,
            createLabel("Condition"),
            conditionBox,
            createLabel("Item Status"),
            statusBox
        );

        // Save Changes button
        Button saveButton = createButton("Save Changes");

        // SAVE CHANGES EVENT
        saveButton.setOnAction(
            new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent e) {

                    saveChanges();
                }
            }
        );

        // Cancel button
        Button cancelButton = new Button("Cancel");

        cancelButton.setMaxWidth(Double.MAX_VALUE);
        cancelButton.setPrefHeight(45);

        cancelButton.setStyle(
            "-fx-background-color: white;" +
            "-fx-text-fill: " + PINK + ";" +
            "-fx-border-color: " + PINK + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;"
        );

        // CANCEL EVENT
        cancelButton.setOnAction(
            new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent e) {

                    // Restore last saved details
                    nameField.setText(item.itemName);
                    descriptionField.setText(item.description);
                    priceField.setText(String.valueOf(item.price));

                    conditionBox.setValue(item.condition);
                    statusBox.setValue(item.status);
                }
            }
        );

        content.getChildren().addAll(
            form, saveButton, cancelButton
        );

        page.getChildren().add(content);

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: " + CREAM + ";");

        stage.setScene(new Scene(scroll));
    }

    // SAVE CHANGES METHOD
    private void saveChanges() {

        try {

            String name = nameField.getText().trim();

            String description =
                descriptionField.getText().trim();

            double price = Double.parseDouble(
                priceField.getText()
            );

            if (name.isEmpty() || description.isEmpty()
                    || price <= 0
                    || conditionBox.getValue() == null
                    || statusBox.getValue() == null) {

                showAlert("Please enter valid item details.");
                return;
            }

            // Update the same Item object
            item.updateDetails(
                name,
                description,
                price,
                conditionBox.getValue()
            );

            // Change item status
            item.changeStatus(statusBox.getValue());
            
            item.imagePath = selectedImagePath;

            // Open confirmation screen
            showConfirmation();

        } catch (NumberFormatException ex) {

            showAlert("Please enter a valid price.");
        }
    }

    // SCREEN 2: CONFIRMATION
    private void showConfirmation() {

        VBox page = new VBox(20);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(40));
        page.setStyle("-fx-background-color: " + CREAM + ";");

        VBox card = createCard();

        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(520);
        card.setPadding(new Insets(40));

        // Success icon
        Label check = new Label("✓");
        check.setFont(Font.font("Arial", FontWeight.BOLD, 55));
        check.setStyle("-fx-text-fill: " + PINK + ";");

        // Heading
        Label heading = new Label("Item Updated Successfully!");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 23));
        heading.setStyle("-fx-text-fill: " + DARK + ";");

        // Message
        Label message = new Label(
            "Your item details have been successfully updated.\n\n" +
            "Would you like to preview the updated item?"
        );

        message.setWrapText(true);
        message.setAlignment(Pos.CENTER);
        message.setStyle("-fx-text-fill: " + GREY + ";");

        // Preview button
        Button previewButton = createButton("Yes, Preview Item");

        // Continue editing button
        Button editButton = new Button("Continue Editing");

        editButton.setMaxWidth(Double.MAX_VALUE);
        editButton.setPrefHeight(45);

        editButton.setStyle(
            "-fx-background-color: white;" +
            "-fx-text-fill: " + PINK + ";" +
            "-fx-border-color: " + PINK + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;"
        );

        // PREVIEW EVENT
        previewButton.setOnAction(
            new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent e) {

                    showPreviewScreen();
                }
            }
        );

        // CONTINUE EDITING EVENT
        editButton.setOnAction(
            new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent e) {

                    showEditScreen();
                }
            }
        );

        card.getChildren().addAll(
            check,
            heading,
            message,
            previewButton,
            editButton
        );
        
        page.getChildren().add(card);
        stage.setTitle("Reloved! - Item Updated");
        stage.setScene(new Scene(page));
    }

    // SCREEN 3: CUSTOMER ITEM PREVIEW
    private void showPreviewScreen() {

        // Display item information
        item.displayItem();

        VBox page = new VBox(20);
        page.setStyle("-fx-background-color: " + CREAM + ";");

        page.getChildren().add(
            createHeader("Reloved!", "")
        );

        VBox content = new VBox(18);
        content.setPadding(new Insets(30, 35, 30, 35));

        VBox card = createCard();

        Label previewLabel = new Label("ITEM DETAILS");

        previewLabel.setStyle(
            "-fx-text-fill: " + PINK + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13px;"
        );

        // Display uploaded item image
        ImageView productImage = new ImageView();

        productImage.setFitWidth(300);
        productImage.setFitHeight(190);
        productImage.setPreserveRatio(true);

        if (item.imagePath != null) {
            productImage.setImage(new Image(item.imagePath));
        }

        VBox imageBox = new VBox();
        imageBox.setAlignment(Pos.CENTER);
        imageBox.setPrefHeight(190);
        imageBox.setStyle(
            "-fx-background-color: #FBEAF0;" +
            "-fx-background-radius: 12;"
        );

        if (item.imagePath != null) {
            imageBox.getChildren().add(productImage);
        } else {
            Label imageText = new Label("No Image Uploaded");
            imageText.setStyle("-fx-text-fill: " + PINK + ";");
            imageBox.getChildren().add(imageText);
        }

        // Item name
        Label name = new Label(item.itemName);
        name.setFont(Font.font("Arial", FontWeight.BOLD, 25));
        name.setStyle("-fx-text-fill: " + DARK + ";");

        // Price
        Label price = new Label(
            String.format("RM %.2f", item.price)
        );

        price.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        price.setStyle("-fx-text-fill: " + PINK + ";");

        // Status
        Label status = new Label("Status: " + item.status);

        status.setStyle(
            "-fx-text-fill: " + DARK + ";" +
            "-fx-font-size: 14px;"
        );

        // Condition
        Label condition = new Label(
            "Condition: " + item.condition
        );

        // Item ID
        Label id = new Label("Item ID: " + item.itemID);
        id.setStyle("-fx-text-fill: " + GREY + ";");

        // Description
        Label descriptionTitle = createLabel("Description");

        Label description = new Label(item.description);
        description.setWrapText(true);

        description.setStyle(
            "-fx-text-fill: " + GREY + ";" +
            "-fx-font-size: 14px;"
        );

        // Back to Edit button
        Button backButton = createButton("Back to Edit Item");

        // BACK EVENT
        backButton.setOnAction(
            new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent e) {

                    showEditScreen();
                }
            }
        );

        card.getChildren().addAll(
            previewLabel,
            imageBox,
            name,
            price,
            status,
            condition,
            new Separator(),
            descriptionTitle,
            description,
            id,
            backButton
        );

        content.getChildren().add(card);
        page.getChildren().add(content);

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: " + CREAM + ";");

        stage.setTitle("Reloved! - Item Preview");
        stage.setScene(new Scene(scroll));
    }

    // ALERT MESSAGE
    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Invalid Input");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
