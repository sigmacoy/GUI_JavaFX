package _6_LoginForm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controller {
    @FXML
    TextField usernameTextField;
    @FXML
    PasswordField passwordTextField;

    public void login(ActionEvent e){
        String username = usernameTextField.getText();
        String password = passwordTextField.getText();

        if(username.equals("admin") && password.equals("admin")) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login");
            alert.setHeaderText(null);
            alert.setContentText("Login Successful!");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login");
            alert.setHeaderText(null);
            alert.setContentText("Login Failed!");
            alert.showAndWait();
        }
    }

}
