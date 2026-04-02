package _2_PizzaOrderSystem;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class Controller {
    @FXML
    ComboBox<String> pizzaSizeChoice, pizzaToppingsChoice, extraCheeseChoice;
    @FXML
    Label totalLabel;

    public void initialize(){
        pizzaSizeChoice.getItems().addAll("Small", "Medium", "Large");
        pizzaToppingsChoice.getItems().addAll("Mushroom", "Pepperoni", "Onions");
        extraCheeseChoice.getItems().addAll("Yes", "No");

        totalLabel.setText("$0");
    }

    public void calculateTotal(){
        int total = 0;

        if(pizzaSizeChoice.getValue().equals("Small")){
            total += 10;
        } else if(pizzaSizeChoice.getValue().equals("Medium")){
            total += 15;
        } else if(pizzaSizeChoice.getValue().equals("Large")){
            total += 20;
        }

        total += 2;

        if(extraCheeseChoice.getValue().equals("Yes")){
            total += 3;
        }

        totalLabel.setText("$"+ Integer.toString(total));
    }

}
