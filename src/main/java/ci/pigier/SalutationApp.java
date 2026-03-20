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
        // 1. Création des composants UI
        Label instructionLabel = new Label("Entrez votre nom :");
        TextField nameField = new TextField();
        nameField.setPromptText("Ex: Jean Dupont");

        Button greetButton = new Button("Saluer");
        Label messageLabel = new Label();

        // 2. Gestionnaire d'événement pour le bouton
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

        // 3. Mise en page (Layout)
        VBox root = new VBox(10); // Espacement de 10px entre les éléments
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(instructionLabel, nameField, greetButton, messageLabel);

        // 4. Configuration de la Scène et du Stage
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Application de Salutation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}