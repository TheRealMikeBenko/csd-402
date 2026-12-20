/*
    Michael Benko
    2026-12-20
    CSD402-302E Java for Programmers (2273-DD)
    Module 11.2 Assignment
*/

package com.michaelbenko.module_11_2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * Demonstrates JavaFX VBox and HBox layout containers using a
 * simple message interface. Users can enter messages and display
 * them in a read-only text area.
 */

public class App extends Application {

    /**
     * Creates and displays the JavaFX message interface.
     *
     * @param stage the primary application window
     */
    @Override
    public void start(Stage stage) {
        
        // VBox arranges the main interface components vertically.
        VBox myVBox = new VBox(10);
        myVBox.setPadding(new Insets(10));

        Label label = new Label("JavaFX Message Demo");
        TextArea messageArea = new TextArea();
        messageArea.setEditable(false);
        VBox.setVgrow(messageArea, Priority.ALWAYS);
        
        // HBox places the message field and Send button side by side.
        HBox inputRow = new HBox(10);
        TextField messageInput = new TextField();
        HBox.setHgrow(messageInput, Priority.ALWAYS);
        Button sendButton = new Button("Send");
        
        // Reject empty or whitespace-only messages and notify the user.
        sendButton.setOnAction(event -> {
            String message = messageInput.getText().trim();

            if (message.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Invalid Message");
                alert.setHeaderText(null);
                alert.setContentText("Please enter a message before sending.");
                alert.showAndWait();
                messageInput.clear();
                messageInput.requestFocus();
                return;
            }

            messageArea.appendText(message + "\n");
            messageInput.clear();
            messageInput.requestFocus();
        });
        
        // Allow Enter in the message field to trigger the Send button.
        messageInput.setOnAction(event -> sendButton.fire());
        inputRow.getChildren().addAll(messageInput, sendButton);
        
        // Add the controls in the order they should appear vertically.
        myVBox.getChildren().add(label);
        myVBox.getChildren().add(messageArea);
        myVBox.getChildren().add(inputRow);        
        
        var scene = new Scene(myVBox, 640, 480);
        stage.setTitle("JavaFX Message Demo");
        stage.setScene(scene);
        stage.show();
    }

    /**
    * Launches the JavaFX application.
    *
    * @param args command-line arguments
    */
    public static void main(String[] args) {
        launch();
    }

}