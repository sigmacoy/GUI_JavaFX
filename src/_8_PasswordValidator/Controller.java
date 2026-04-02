package _8_PasswordValidator;

import javafx.beans.Observable;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {
    @FXML
    private TextField passwordTextField;
    @FXML
    private Label statusLabel;

    public void initialize(){
        passwordTextField.textProperty().addListener((_, _, newValue) ->
                start(newValue)
        );
    }

    private void start(Observable observable) {
    }

    public void start(String password){
        int len = password.length();
        if(len < 8){
            statusLabel.setText("Password must be 8 characters long");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        // check if has 1 digit
        boolean hasDigit = false;
        for(int i = 0; i < len; i++){
            char ch = password.charAt(i);
            if(Character.isDigit(ch)){
                hasDigit = true;
                break;
            }
        }
        if(!hasDigit){
            statusLabel.setText("Password must contain at least one digit");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // check if has 1 special char
        boolean hasSpecial = false;
        for(int i = 0; i < len; i++){
            char ch = password.charAt(i);
            if(!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {
                hasSpecial = true;
                break;
            }
        }
        if(!hasSpecial){
            statusLabel.setText("Password must contain at least one special character");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        if(len >= 8 && hasDigit && hasSpecial){
            statusLabel.setText("Password is valid");
            statusLabel.setStyle("-fx-text-fill: green;");
        }
    }
}
