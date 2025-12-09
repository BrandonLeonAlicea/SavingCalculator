package com.example.savingscalculator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class SavingCalculatorController {
    @FXML
    private Label welcomeText;

    @FXML
    private TextField itemBuy;

    @FXML
    private TextField itemCost;

    @FXML
    private TextField months;

    @FXML
    private Label calculatorText2;

    @FXML
    protected void onHelloButtonClick() {

        if (itemBuy.getText().isEmpty()) {

            calculatorText2.setText("Please enter values to calculate");
        } else {

            String getItem = itemBuy.getText();
            double getItemCost = Double.parseDouble(itemCost.getText());
            double getmonths = Double.parseDouble(months.getText());
            double finalprice = getItemCost / getmonths;
            calculatorText2.setText("To buy a " + getItem + " you need to save " + finalprice + " per month!");
        }


    }


    @FXML
    protected void onResetButtonClick() {
        itemBuy.clear();
        itemCost.clear();
        months.clear();

    }


}