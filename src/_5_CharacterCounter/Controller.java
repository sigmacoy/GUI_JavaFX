package _5_CharacterCounter;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Controller {
    @FXML TextArea messageTextArea;
    @FXML TextField characterTextField;
//    @FXML Button countButton;
    @FXML Label countLabel;
    @FXML Label lbl_errorMsg;

    public void initialize() {
        lbl_errorMsg.setText("");
//        lbl_errorMsg.setAlignment(javafx.geometry.Pos.CENTER);
//        lbl_errorMsg.setPrefWidth(300);
    }

    public void count(ActionEvent e){
        if(characterTextField.getText().length() > 1){
            lbl_errorMsg.setText("Enter a single character only!");
            return;
        }
        if(characterTextField.getText().length() == 0){
            lbl_errorMsg.setText("Enter a character!");
            return;
        }
        if(messageTextArea.getText().isEmpty()){
            lbl_errorMsg.setText("Message is empty!");
            return;
        }
        char ch = characterTextField.getText().charAt(0);
        int count = 0;
        for(int i = 0; i < messageTextArea.getText().length(); i++){
            if(messageTextArea.getText().charAt(i) == ch){
                count++;
            }
        }
        countLabel.setText(String.valueOf(count));
    }
}
