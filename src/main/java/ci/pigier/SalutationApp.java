package ci.pigier;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SalutationApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label instructionLabel = new Label("Entrez votre nom :");
        TextField nameField = new TextField();
        nameField.setPromptText("Ex: Jean Dupont");

        Button greetButton = new Button("Saluer");
        Label messageLabel = new Label();

        // MODIFICATION ICI : Ajout d'un ID pour cibler ce label dans les tests
        messageLabel.setId("messageLabel");

        greetButton.setOnAction(event -> {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                messageLabel.setText("Veuillez entrer un nom.");
                messageLabel.setStyle("-fx-text-fill: red;");
            } else {
                messageLabel.setText("Bonjour, " + name + " !");
                messageLabel.setStyle("-fx-text-fill: green;");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(instructionLabel, nameField, greetButton, messageLabel);

        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Application de Salutation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
