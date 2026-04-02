package _1_NumberCounter;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class Controller {
    @FXML
    Label countLabel;
    Button increaseButton = null, decreaseButton = null;
    int counter = 0;

    public void initialize() {
//        countLabel.setId("lbl_counter");
//        decreaseButton.setId("btn_decrement");
//        increaseButton.setId("btn_increment");
    }

    public void decrement(ActionEvent e){
        counter--;
        countLabel.setText(Integer.toString(counter));
    }
    public void increment(ActionEvent e){
        counter++;
        countLabel.setText(Integer.toString(counter));
    }

    /*
        I like using onAction() methods more than .setOnAction() methods.
        This means I can build my own GUI the way I want, and I learned that
        setId() (setName() on the instructions but this is JavaFX, not Swing)
        is really only useful for CSS styling.

        So why do I think setId() is redundant?
        When I put fx:id in my FXML file or Scene Builder,
        JavaFX automatically gives that ID to my component. I don't need to do
        anything else. When I write label.setId("lbl_counter") in my code,
        I'm just giving it the same name it already has. It's like naming my pet
        "Fluffy" when its collar already says "Fluffy" — I'm not really doing anything new.

        The only time I find setId() actually useful is when I want to change
        a component's ID while the program is running, like switching between
        different CSS styles for light mode and dark mode. For my simple counter
        app with no special CSS, setId() does nothing important.

        The same goes for my choice of onAction() over setOnAction().
        Both ways work fine — it's just about what I prefer.
        Using onAction() in FXML keeps my controller simple and easy to read.

        Soo I'm doing things right. I understand that setId()
        is optional without CSS, and I'm building my GUI in a way that feels
        natural to me.



     */
}
