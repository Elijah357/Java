package org.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.List;


public class HelloController {

    String playerX = "X";
    String playerO = "O";
    String player = playerO;


    List<Button> buttonList = new ArrayList<>();
    int [] [] combos = {
            {0,1,2},
            {3,4,5},
            {6,7,8},
            {0,3,6},
            {1,4,7},
            {2,5,8},
            {2,4,6},
            {0,4,8},

    };
    @FXML
    private Button buttonZero;

    @FXML
    private Button buttonOne;

    @FXML
    private Button buttonTwo;

    @FXML
    private Button buttonThree;

    @FXML
    private Button buttonFour;

    @FXML
    private Button buttonFive;

    @FXML
    private Button buttonSix;

    @FXML
    private Button buttonSeven;

    @FXML
    private Button buttonEight;

    @FXML
    Label result;


    @FXML
    protected void clickXO(ActionEvent event) {
        Button button = (Button) event.getSource();
        decideXorO(button);
        addButtons();
        checkWinner();
    }


    void checkWinner ( ) {
            for ( int [ ] combo: combos ) {
                Button zero = buttonList.get(combo[0]);
                Button one = buttonList.get(combo[1]);
                Button two = buttonList.get(combo[2]);

                if (!zero.getText().isBlank() && !one.getText().isBlank() && !two.getText().isBlank()){
                    if(zero.getText().equals(one.getText()) && zero.getText().equals(two.getText())){
                        result.setText(zero.getText());
                        for ( Button button : buttonList) {
                            button.setDisable(true);
                        }
                    }
                }

            }

    }


    @FXML
    protected void reset (ActionEvent event){
        for (Button button : buttonList) {
            button.setText("");
        }
        result.setText("");
        for ( Button button : buttonList) {
            button.setDisable(false);
        }
    }
    void decideXorO(Button button){
        if (button.getText().equals("") ){
            if(player.equals(playerX)){
                player = playerO;
            }
            else {
                player = playerX;
            }
            button.setText(player);
        }
    }
    void addButtons(){
        buttonList.add(buttonZero);
        buttonList.add(buttonOne);
        buttonList.add(buttonTwo);
        buttonList.add(buttonThree);
        buttonList.add(buttonFour);
        buttonList.add(buttonFive);
        buttonList.add(buttonSix);
        buttonList.add(buttonSeven);
        buttonList.add(buttonEight);
    }
}