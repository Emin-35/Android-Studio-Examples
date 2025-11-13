package com.example.week1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity{

    //On click to reset button, sets everything back to zero
    public void resetCalculator(View view) {
        inputFirstNumber.setText("");
        inputSecondNumber.setText("");
        txtDisplay.setText("Your answer is: ");
    }

    //EditText and TextView are studio widgets
    private EditText inputFirstNumber,inputSecondNumber;
    private TextView txtDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Find the buttons and the text by their IDs
        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);

        txtDisplay = findViewById(R.id.txtDisplay);
    }
    //Calculator Function
    public void Calculator(View context) {
        //Obtain a reference to the button that was clicked in the user interface.
        Button button = (Button) context;

        //Save the user inputs
        String inputText1 = inputFirstNumber.getText().toString();
        String inputText2 = inputSecondNumber.getText().toString();

        try {
            //Turn user inputs to integer numbers
            float firstInt = Float.parseFloat(inputText1);
            float secondInt = Float.parseFloat(inputText2);
            float result = 0;

            //Finding the operation
            String operation = button.getTag().toString();

            if(operation.equals("+")) {
                result = firstInt + secondInt;
                txtDisplay.setText("Your answer is: " + String.format("%.4f", result));
            }
            else if (operation.equals("-")) {
                result = firstInt - secondInt;
                txtDisplay.setText("Your answer is: " + String.format("%.4f", result));
            }

            else if (operation.equals("*")) {
                result = firstInt * secondInt;
                txtDisplay.setText("Your answer is: " + String.format("%.4f", result));
            }

            else if (operation.equals("/")) {
                //Condition for dividing 0
                if (secondInt == 0.0) {
                    txtDisplay.setText("You can't divide " + firstInt + " by 0");
                } else {
                    result = firstInt / secondInt;
                    txtDisplay.setText("Your answer is: " + String.format("%.3f", result));
                }
            }
        }
        //Catch exceptions
        catch (NumberFormatException e) {
            // Handle the case where the input is not valid integers
            txtDisplay.setText("Invalid input. Please enter valid integers.");
        }
    }
}