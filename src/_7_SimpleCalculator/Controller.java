package _7_SimpleCalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {
    @FXML TextField tfNumber1;
    @FXML TextField tfNumber2;
    @FXML ComboBox<String> cbOperations;
    @FXML Label lblerror;
    @FXML TextField lblResult;

    public void initialize(){
        cbOperations.getItems().addAll("+", "-", "*", "/", "%");
        cbOperations.setValue("+");
        lblerror.setText("");
    }

    public void compute(ActionEvent e){
        double total = 0;
        String op = cbOperations.getValue();

        if(tfNumber1.getText().isEmpty() || tfNumber2.getText().isEmpty()) {
            lblerror.setText("Please enter both numbers!");
            return;
        }

        double num1 = Double.parseDouble(tfNumber1.getText());
        double num2 = Double.parseDouble(tfNumber2.getText());

        if(op.equals("+")){
            total = num1 + num2;
        } else if(op.equals("-")){
            total = num1 - num2;
        } else if(op.equals("*")){
            total = num1 * num2;
        } else if(op.equals("/")){
            if(num2 == 0) {
                lblerror.setText("Cannot divide by zero!");
                return;
            }
            total = num1 / num2;
        } else if(op.equals("%")){
            if(num2 == 0) {
                lblerror.setText("Cannot modulo by zero!");
                return;
            }
            total = num1 % num2;
        }

        if(total == (int) total) {
            lblResult.setText(String.valueOf((int) total));
        } else {
            lblResult.setText(String.format("%.2f", total));
        }
    }
}
