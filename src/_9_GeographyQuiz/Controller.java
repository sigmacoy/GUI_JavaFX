package _9_GeographyQuiz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;

public class Controller {
    private int panelNumber = 1;
    private int score = 0;
    @FXML private Label scoreLabel;
    @FXML private TextField inputTextField;
    @FXML private Label finalAnswers;

    private Stage stage;
    private Scene scene;
    private Parent root;

    private String []inputs = new String[3];

    public void initialize(){
        updateScoreLabel();
        for(int i = 0; i < 3; i++){
            inputs[i] = "";
        }
    }

    public void updateScoreLabel(){
        scoreLabel.setText("Your score: " + score + " / 3");
    }

    public boolean evaluate(){
        String input = inputTextField.getText();
        if(input.equals("")){
            return false; // dili ka padayon next if empty
        }
        inputs[panelNumber - 1] = input;

        // check total score
        int currScore = 0;
        if(inputs[0].equalsIgnoreCase("Paris")){
            currScore++;
        }
        if(inputs[1].equalsIgnoreCase("Tokyo")){
            currScore++;
        }
        if(inputs[2].equalsIgnoreCase("Berlin")){
            currScore++;
        }

        score = currScore;
        updateScoreLabel();

        return true; // can continue but no plus points
    }

    public void setScore(int score) {
        this.score = score;
        updateScoreLabel();
    }

    public void setPanelNumber(int panelNumber) {
        this.panelNumber = panelNumber;
    }

    public void setInputs(String[] inputs) {
        this.inputs = inputs;
    }

    public void switchToScene2(ActionEvent event) throws IOException {
        if(!evaluate()){
            return;
        }
        if(panelNumber == 1){
            panelNumber++;
        } else if(panelNumber == 3){
            panelNumber--;
        }

        // Load with loader to get controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("scene2.fxml"));
        root = loader.load();

        // Pass current score to next controller
        Controller nextController = loader.getController();
        nextController.setScore(this.score);
        nextController.setPanelNumber(this.panelNumber);
        nextController.setInputs(this.inputs);

        /*
        Static load() = can't access controller.
        Instance loader = can access controller.

        so it's like: communicating between controllers.
         */

        stage = (Stage) ( (Node) event.getSource() ).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void switchToScene1(ActionEvent event) throws IOException {
        if(!evaluate()){
            return;
        }
        panelNumber--;

        // Load with loader to get controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("scene1.fxml"));
        root = loader.load();

        // Pass current score to next controller
        Controller nextController = loader.getController();
        nextController.setScore(this.score);
        nextController.setPanelNumber(this.panelNumber);
        nextController.setInputs(this.inputs);

        stage = (Stage) ( (Node) event.getSource() ).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        updateScoreLabel();
    }

    public void switchToScene3(ActionEvent event) throws IOException {
        if(panelNumber == 2){
            if(!evaluate()){
                return;
            }
            panelNumber++;
        } else if(panelNumber == 4){
            panelNumber--;
        }

        // Load with loader to get controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("scene3.fxml"));
        root = loader.load();

        // Pass current score to next controller
        Controller nextController = loader.getController();
        nextController.setScore(this.score);
        nextController.setPanelNumber(this.panelNumber);
        nextController.setInputs(this.inputs);

        stage = (Stage) ( (Node) event.getSource() ).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        updateScoreLabel();
    }

    public void revealFinalAnswers(){
        String answers = Arrays.toString(inputs);
        answers = answers.substring(1, answers.length() - 1);
        finalAnswers.setText(answers);
    }

    public void switchToScene4(ActionEvent event) throws IOException {
        if(!evaluate()){
            return;
        }
        panelNumber++;

        // Load with loader to get controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("scene4.fxml"));
        root = loader.load();

        // Pass current score to next controller
        Controller nextController = loader.getController();
        nextController.setScore(this.score);
        nextController.setPanelNumber(this.panelNumber);
        nextController.setInputs(this.inputs);

        stage = (Stage) ( (Node) event.getSource() ).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

        // Call AFTER show - FXML is now loaded and injected
        nextController.revealFinalAnswers();
        updateScoreLabel();
    }
}

/*

    Evaluate kada go back or kada go next per question. Thus every back/next the score may or may not change.

 */