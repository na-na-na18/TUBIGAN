package com.template;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class AboutUsController {

    @FXML
    private Button logoutButton;

    @FXML
    private ImageView profileImage;

    // HOME
    @FXML
    private void goHome(ActionEvent event) {
        navigateTo(
                event,
                "/com/template/OrderMain.fxml",
                "Tubigan - Customer Home"
        );
    }

    // ABOUT US
    @FXML
    private void goAbout() {
        showMessage(
                Alert.AlertType.INFORMATION,
                "About Tubigan",
                "Welcome to Tubigan! Fresh water, delivered to your doorstep."
        );
    }

    // CONTACT US
    @FXML
    private void goContact(ActionEvent event) {
        navigateTo(
                event,
                "/com/template/contactUs.fxml",
                "Tubigan - Contact Us"
        );
    }

    // CUSTOMER ACCOUNT
    @FXML
    private void openCustomerAccount(ActionEvent event) {
        navigateTo(
                event,
                "/com/template/customerSetupAccount.fxml",
                "Tubigan - Customer Account"
        );
    }

    // PROFILE IMAGE - TOGGLE LOGOUT BUTTON
    @FXML
    private void toggleLogout(MouseEvent event) {

        System.out.println("Image clicked!");

        if (logoutButton != null) {
            boolean visible = !logoutButton.isVisible();

            logoutButton.setVisible(visible);
            logoutButton.setManaged(visible);
        }
    }

    // LOGOUT - RETURN TO CUSTOMER LOGIN
    @FXML
    private void handleLogout(ActionEvent event) {

        navigateTo(
                event,
                "/com/template/customerLogin.fxml",
                "Tubigan - Customer Login"
        );
    }

    // NAVIGATION METHOD
    private void navigateTo(
            ActionEvent event,
            String fxmlPath,
            String title
    ) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlPath)
            );

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle(title);
            stage.setResizable(false);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

            showMessage(
                    Alert.AlertType.ERROR,
                    "Navigation Error",
                    "Unable to open page: " + e.getMessage()
            );
        }
    }

    // ALERT MESSAGE
    private void showMessage(
            Alert.AlertType type,
            String header,
            String message
    ) {

        Alert alert = new Alert(type);

        alert.setTitle("Tubigan System");
        alert.setHeaderText(header);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
