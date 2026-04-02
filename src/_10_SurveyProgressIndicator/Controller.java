package _10_SurveyProgressIndicator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;

public class Controller {
    @FXML
    private ProgressBar progressBar;
    @FXML
    private TextField nameField;
    @FXML
    private TextField birthField;
    @FXML
    private TextField genderField;
    @FXML
    private TextField numberField;
    @FXML
    private TextField emailField;
    @FXML private Label messageLabel;

    public void initialize(){
        messageLabel.setText("");
        nameField.textProperty().addListener((obs, old, newVal) -> updateProgress());
        birthField.textProperty().addListener((obs, old, newVal) -> updateProgress());
        genderField.textProperty().addListener((obs, old, newVal) -> updateProgress());
        numberField.textProperty().addListener((obs, old, newVal) -> updateProgress());
        emailField.textProperty().addListener((obs, old, newVal) -> updateProgress());
    }

    private void updateProgress() {
        int filled = 0;
        int total = 5;

        if(!nameField.getText().isEmpty()) filled++;
        if(!birthField.getText().isEmpty()) filled++;
        if(!genderField.getText().isEmpty()) filled++;
        if(!numberField.getText().isEmpty()) filled++;
        if(!emailField.getText().isEmpty()) filled++;

        double progress = (double) filled / total;
        progressBar.setProgress(progress);
    }

    public void submit(ActionEvent event){
        String name = nameField.getText();
        String birth = birthField.getText();
        String gender = genderField.getText();
        String number = numberField.getText();
        String email = emailField.getText();

        if(name.isEmpty() || birth.isEmpty() || gender.isEmpty() || number.isEmpty() || email.isEmpty()){
            messageLabel.setText("All fields are required");
            return;
        }
        messageLabel.setText("Thank you for answering");
    }
}
