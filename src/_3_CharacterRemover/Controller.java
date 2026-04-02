package _3_CharacterRemover;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class Controller {
    @FXML
    CheckBox vowelCheckbox;
    @FXML
    CheckBox consonantCheckbox;
    @FXML
    CheckBox numberCheckbox;
//    Button removeButton;
//    Button restoreButton;
    @FXML
    Label textLabel;

    String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public void remove(ActionEvent e) {
        if(vowelCheckbox.isSelected()) {
            txt = txt.replaceAll("[AEIOU]", "");
        }
        if(consonantCheckbox.isSelected()) {
            txt = txt.replaceAll("[BCDFGHJKLMNPQRSTVWXYZ]", "");
        }
        if(numberCheckbox.isSelected()) {
            txt = txt.replaceAll("[0123456789]", "");
        }
        textLabel.setText(txt);
    }
    public void restore(ActionEvent e) {
        txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        textLabel.setText(txt);
    }
}
