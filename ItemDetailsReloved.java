/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testmaven;
import java.io.File;
import javafx.application.Application;
import javafx.application.HostServices;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 *
 * @author ASUS
 */
public class ItemDetailsReloved extends Application {

    // Theme colours
    private final String PINK = "#D6336C";
    private final String CREAM = "#F5F1E7";
    private final String WHITE = "#FFFFFF";
    private final String DARK = "#292D2F";
    private final String GREY = "#777777";

    private Stage stage;

    // Sample item details
    private String itemID = "I001";
    private String itemName = "Baju Kurung Kedah";
    private String description =
            "Never worn. Accidentally bought the wrong size.\n" +
            "Brand: Bayu Somerset.";
    
    private double price = 35.00;
    private String condition = "Like New";
    private String status = "Available";

    // Seller details
    private String sellerName = "Qistina";
    private String sellerContact = "+60123456789";

    // Item image path
    private String imagePath = "C:\\Users\\ASUS\\Downloads\\images.jpeg";
    
    private HostServices hostServices;

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;
        hostServices = getHostServices();
        
        showItemDetails();

        stage.setTitle("Reloved! - Item Details");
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

    // CARD STYLE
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

    // CUSTOMER ITEM DETAILS SCREEN
    private void showItemDetails() {

        VBox page = new VBox(20);
        page.setStyle("-fx-background-color: " + CREAM + ";");

        // Header
        page.getChildren().add(
            createHeader("Reloved!", "Item Details")
        );

        VBox content = new VBox(18);
        content.setPadding(new Insets(30, 35, 30, 35));

        VBox card = createCard();

        // Section title
        Label previewLabel = new Label("ITEM DETAILS");
        previewLabel.setStyle(
            "-fx-text-fill: " + PINK + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13px;"
        );

        // Item image
        VBox imageBox = new VBox();
        imageBox.setAlignment(Pos.CENTER);
        imageBox.setPrefHeight(190);

        imageBox.setStyle(
            "-fx-background-color: #FBEAF0;" +
            "-fx-background-radius: 12;"
        );

        ImageView productImage = new ImageView(
            new Image(new File(imagePath).toURI().toString())
        );

        productImage.setFitWidth(300);
        productImage.setFitHeight(190);
        productImage.setPreserveRatio(true);

        imageBox.getChildren().add(productImage);

        // Item name
        Label name = new Label(itemName);
        name.setFont(Font.font("Arial", FontWeight.BOLD, 25));
        name.setStyle("-fx-text-fill: " + DARK + ";");
        name.setWrapText(true);

        // Price
        Label itemPrice = new Label(
            String.format("RM %.2f", price)
        );

        itemPrice.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        itemPrice.setStyle("-fx-text-fill: " + PINK + ";");

        // Item status
        Label itemStatus = new Label("Status: " + status);
        itemStatus.setStyle(
            "-fx-text-fill: " + DARK + ";" +
            "-fx-font-size: 14px;"
        );

        // Condition
        Label itemCondition = new Label(
            "Condition: " + condition
        );

        itemCondition.setStyle("-fx-text-fill: " + DARK + ";");

        // Item ID
        Label id = new Label("Item ID: " + itemID);
        id.setStyle("-fx-text-fill: " + GREY + ";");

        // Description
        Label descriptionTitle = createLabel("Description");

        Label itemDescription = new Label(description);
        itemDescription.setWrapText(true);
        itemDescription.setStyle(
            "-fx-text-fill: " + GREY + ";" +
            "-fx-font-size: 14px;"
        );

        // Seller information
        Label sellerTitle = createLabel("Seller Information");

        Label seller = new Label(sellerName);
        seller.setStyle("-fx-text-fill: " + DARK + ";");
        Label sellerPhone = new Label("WhatsApp: +60123456789");
        sellerPhone.setStyle(
            "-fx-text-fill: " + GREY + ";" +
            "-fx-font-size: 14px;"
        );

        // Buy button
        Button buyButton = createButton("Buy Now");

        buyButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {

                    if (!status.equals("Available")) {

                        showAlert("Sorry, this item is not available.");

                    } else {

                        showPurchaseConfirmation();

                    }
                }
            }
        );

        // Contact Seller button
        Button contactButton = new Button("Contact Seller");

        contactButton.setMaxWidth(Double.MAX_VALUE);
        contactButton.setPrefHeight(45);

        contactButton.setStyle(
            "-fx-background-color: white;" +
            "-fx-text-fill: " + PINK + ";" +
            "-fx-border-color: " + PINK + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;"
        );

        contactButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    showContactSellerPopup();
                }
            }
        );
        
        // Add components to card
        card.getChildren().addAll(
            previewLabel,
            imageBox,
            name,
            itemPrice,
            itemStatus,
            itemCondition,
            new Separator(),
            descriptionTitle,
            itemDescription,
            new Separator(),
            sellerTitle,
            seller,
            sellerPhone,
            buyButton,
            contactButton,
            id
        );

        content.getChildren().add(card);
        page.getChildren().add(content);

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: " + CREAM + ";");

        stage.setScene(new Scene(scroll));
    }

    // ALERT MESSAGE
    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("ReLoved!");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
    
    private void showPurchaseConfirmation() {

        Stage popup = new Stage();

        popup.setTitle("ReLoved! - Purchase Confirmation");
        popup.initOwner(stage);
        popup.initModality(javafx.stage.Modality.APPLICATION_MODAL);

        VBox page = new VBox(18);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(30));
        page.setStyle("-fx-background-color: " + CREAM + ";");

        VBox card = createCard();
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(420);

        Label heading = new Label("Confirm Your Purchase");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        heading.setStyle("-fx-text-fill: " + DARK + ";");

        Label itemDetails = new Label(
            "Item: " + itemName +
            "\nPrice: RM " + String.format("%.2f", price)
        );

        itemDetails.setStyle(
            "-fx-text-fill: " + GREY + ";" +
            "-fx-font-size: 14px;"
        );

        itemDetails.setAlignment(Pos.CENTER);

        Label message = new Label(
            "Would you like to proceed with your purchase?"
        );

        message.setWrapText(true);
        message.setStyle("-fx-text-fill: " + GREY + ";");

        Button confirmButton = createButton("Confirm Purchase");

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

        confirmButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {

                    popup.close();

                    showAlert(
                        "Your purchase request has been submitted!"
                    );
                }
            }
        );

        cancelButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    popup.close();
                }
            }
        );

        card.getChildren().addAll(
            heading,
            itemDetails,
            message,
            confirmButton,
            cancelButton
        );

        page.getChildren().add(card);

        popup.setScene(new Scene(page, 480, 370));
        popup.setResizable(false);
        popup.showAndWait();
    }
    
    private void showContactSellerPopup() {

        Stage popup = new Stage();

        popup.setTitle("ReLoved! - Contact Seller");
        popup.initOwner(stage);
        popup.initModality(javafx.stage.Modality.APPLICATION_MODAL);

        VBox page = new VBox(18);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(30));
        page.setStyle("-fx-background-color: " + CREAM + ";");

        VBox card = createCard();
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(420);

        Label heading = new Label("Contact Seller");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        heading.setStyle("-fx-text-fill: " + DARK + ";");

        Label message = new Label(
            "You can contact the seller through WhatsApp."
        );
        message.setWrapText(true);
        message.setStyle("-fx-text-fill: " + GREY + ";");

        // WhatsApp icon and phone number
        Label whatsappIcon = new Label("☏");
        whatsappIcon.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        whatsappIcon.setStyle("-fx-text-fill: #25D366;");

        Label phoneNumber = new Label("+60123456789");
        phoneNumber.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        phoneNumber.setStyle("-fx-text-fill: " + DARK + ";");

        HBox contactDetails = new HBox(12, whatsappIcon, phoneNumber);
        contactDetails.setAlignment(Pos.CENTER);
        contactDetails.setPadding(new Insets(15));

        contactDetails.setStyle(
            "-fx-background-color: #F5F1E7;" +
            "-fx-background-radius: 10;"
        );

        Button whatsappButton = createButton("Open WhatsApp");

        Button closeButton = new Button("Close");
        closeButton.setMaxWidth(Double.MAX_VALUE);
        closeButton.setPrefHeight(45);

        closeButton.setStyle(
            "-fx-background-color: white;" +
            "-fx-text-fill: " + PINK + ";" +
            "-fx-border-color: " + PINK + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;"
        );

        whatsappButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {

                    String url =
                        "https://wa.me/60123456789?text=" +
                        java.net.URLEncoder.encode(
                            "Hi, I am interested in your "
                            + itemName + ". Is it still available?",
                            java.nio.charset.StandardCharsets.UTF_8
                        );

                    hostServices.showDocument(url);
                }
            }
        );

        closeButton.setOnAction(
            new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    popup.close();
                }
            }
        );

        card.getChildren().addAll(
            heading,
            message,
            contactDetails,
            whatsappButton,
            closeButton
        );

        page.getChildren().add(card);

        popup.setScene(new Scene(page, 480, 350));
        popup.setResizable(false);
        popup.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

    

