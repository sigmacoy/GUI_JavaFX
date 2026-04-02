package _4_FoodOrderSystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;

public class Controller {
    @FXML CheckBox cPizza;
    @FXML CheckBox cBurger;
    @FXML CheckBox cFries;
    @FXML CheckBox cSoftDrinks;
    @FXML CheckBox cTea;
    @FXML CheckBox cSundae;

    @FXML RadioButton rbNone;
    @FXML RadioButton rb5;
    @FXML RadioButton rb10;
    @FXML RadioButton rb15;

//    @FXML Button btnOrder;
    /*
        An option pane that pops out and displays the total price when the button is clicked.
        If a discount is selected, the percentage amount should be deducted appropriately
        and the new total price should be displayed. The format of the message should
        be "The total price is Php " + amount. Note that the amount displayed should be
        with 2 decimal places

        But JOptionPane doesn't work, it crashes....
        Alert is the alternative...
     */

    public void order(ActionEvent e){
        double total = 0.0;
        if(cPizza.isSelected()) {
            total += 100;
        }
        if(cBurger.isSelected()) {
            total += 80;
        }
        if(cFries.isSelected()) {
            total += 65;
        }
        if(cSoftDrinks.isSelected()) {
            total += 55;
        }
        if(cTea.isSelected()) {
            total += 50;
        }
        if(cSundae.isSelected()) {
            total += 40;
        }

        int c = 0;

        if(rbNone.isSelected()) {
            c++;
        }
        if(rb5.isSelected()) {
            total = total - (total * 0.05);
            c++;
        }
        if(rb10.isSelected()) {
            total = total - (total * 0.1);
            c++;
        }
        if(rb15.isSelected()) {
            total = total - (total * 0.15);
            c++;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        if(c > 1){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Select only one promo discount!");
            alert.showAndWait();
            return;
        }

        alert.setTitle("Total Price");
        alert.setHeaderText(null);
        alert.setContentText("The total price is Php " + String.format("%.2f", total));
        alert.showAndWait();
    }
}
