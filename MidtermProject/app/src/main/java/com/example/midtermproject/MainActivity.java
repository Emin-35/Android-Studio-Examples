package com.example.midtermproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Stack;

public class MainActivity extends AppCompatActivity {
    private TextView display;
    private String input = "";
    char[] inputValues;
    private String output = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.textView);

        // Set click listeners for number buttons
        setNumberButtonClickListeners();

        // Set click listeners for operator buttons
        setOperatorButtonClickListeners();

        setEquationButtonClickListeners();

        /* Set click listener for the equal button
           When clicked, check if it's valid expression or the input is empty
           If so throw an error
           If not call solveEquation function
         */
        Button equalButton = findViewById(R.id.buttonEqual);
        equalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!isValidExpression(input) || input.isEmpty())
                    Toast.makeText(MainActivity.this, "Invalid Expression", Toast.LENGTH_SHORT).show();
                else {
                    manageInput();
                    solveEquation(input);
                    output = display.getText().toString();
                    input = output;
                }
            }
        }); //equalButton

        /* Set click listener for the clear button
           Everytime pressed call clearInput function
         */
        Button clearButton = findViewById(R.id.buttonClear);
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearInput();
            }
        }); //clearButton

        /* Set click listener to CE button
           Everytime pressed delete the last value from display screen
           If there is only 1 value and it's not 0, call clear input function
           Else return Toast message
         */
        Button buttonCE = findViewById(R.id.buttonCE);
        buttonCE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //concatenate inputValues[] and update input value
                input = String.valueOf(inputValues);

                //Delete one and update inputValues[]
                if(input.length() > 1) {
                    input = input.substring(0,input.length()-1);
                    display.setText(input);
                    manageInput();
                }
                else if(input.length() == 1 && !input.equals("0")){
                    clearInput();
                }
                else
                    Toast.makeText(MainActivity.this, "Please enter a number", Toast.LENGTH_SHORT).show();
            }
        }); //buttonCE

        /* Each time delete button pressed, delete the last value OF THE DISPLAY TEXT
           Also re-assign the input value to text so that if user press equal button, it returns correct value
           And display the final text.
         */
        Button buttonDel = findViewById(R.id.buttonDel);
        buttonDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = display.getText().toString();
                if(text.length() > 1) {
                    text = text.substring(0,text.length()-1);
                    input = text;
                    display.setText(text);
                    //Update char array
                    manageInput();
                }
                else if(text.length() == 1 && !text.equals("0")){
                    clearInput();
                }
                else
                    Toast.makeText(MainActivity.this, "Please enter a number", Toast.LENGTH_SHORT).show();
            }
        }); //buttonDel

        //When clicked buttonDot, call the onDotButtonFunction()
        Button buttonDot = findViewById(R.id.buttonDot);
        buttonDot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Call onDotButtonFunction
                onDotButtonFunction();
            }
        });

    } //onCreate

    /*  Put the input inside of a char array
        This is for holding the previous step
        5+6 = 11
        output = 11
        inputValues = 5+6
        so when we use CE we can concatenate this array and delete it from there
     */
    private void manageInput() {
        inputValues = input.toCharArray();
    }

    //Check the last token, if the last token does not contains (.) add it and display
    private void onDotButtonFunction() {
        String lastToken = getLastToken();
        if (!lastToken.contains(".")) {
            input += ".";
            display.setText(input);
        }
    }

    //Check last token, and return it
    private String getLastToken() {
        //If the input is empty return nothing
        if (input.isEmpty()) {
            return "";
        }
        //Else return the last token
        else {
            String[] tokens = input.split("(?<=[-+*/^sqrt()])|(?=[-+*/^sqrt()])");
            return tokens[tokens.length - 1];
        }
    }

    /* Add click listener to all number buttons which are 0-1-2.....7-8-9
       Put them in an array
       With for-each loop find their ID's one by one
       Add click listener
       When clicked, add the value to our string and display it on the screen
     */
    private void setNumberButtonClickListeners() {
        int[] numberButtonIds = {R.id.button0, R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6, R.id.button7, R.id.button8, R.id.button9};

        for (int id : numberButtonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    appendInput(((Button) v).getText().toString());
                }
            });
        }
    }

    /* Add click listener to all operator buttons which are add-sub-div-mul...
       Put them in an array
       With for-each loop find their ID's one by one
       Add click listener
       When clicked, add the value to our string and display it on the screen
     */
    private void setOperatorButtonClickListeners() {
        int[] operatorButtonIds = {R.id.buttonAdd, R.id.buttonSubtract, R.id.buttonMultiply,
                R.id.buttonDivide};

        for (int id : operatorButtonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    appendInput(((Button) v).getText().toString());
                }
            });
        }
    }

    /* Add click listener to all equation buttons which are %,1/x,x^2,sqrt(x),+/-...
       Put them in an array
       With for-each loop find their ID's one by one
       Add click listener
       When clicked, call the handleEquationButtonClick function
     */
    private void setEquationButtonClickListeners() {
        int[] equationButtonIds = {R.id.button1X, R.id.buttonX2, R.id.buttonS2,
                R.id.buttonP, R.id.buttonPN};
        for(int id : equationButtonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    handleEquationButtonClick(v.getId());
                }
            });
        }
    }

    private void handleEquationButtonClick(int buttonId) {
        //If the 1/x button clicked
        if (buttonId == R.id.button1X) {
            //If the given expression is valid and equal to 1 as a length
            if(isValidExpression(input) && input.length() == 1) {
                //Turn the given input to double, divide it to 1 and display it on the screen
                double temp = 1 / Double.parseDouble(input);
                input = String.valueOf(temp);
                display.setText(input);
                //Call manageInput
                manageInput();
            }
            //If the given expression is valid and bigger than 1 as a length
            else if(isValidExpression(input) && input.length() > 1){
                //Solve the equation
                solveEquation(input);
                //Get the value that is shown in the display screen and divide to 1
                double temp = 1 / Double.parseDouble(display.getText().toString());
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given equation is not valid, throw this error
            else
                Toast.makeText(MainActivity.this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
        //If the x^2 button clicked
        else if (buttonId == R.id.buttonX2) {
            //If the given expression is valid and equal to 1 as a length
            if(isValidExpression(input) && input.length() == 1) {
                //Turn the given input to double, take square of it and display it on the screen
                double temp = Math.pow(Double.parseDouble(input),2);
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given expression is valid and bigger than 1 as a length
            else if(isValidExpression(input) && input.length() > 1){
                //Solve the equation
                solveEquation(input);
                //Get the value that is shown in the display screen and take square of it
                double temp = Math.pow(Double.parseDouble(display.getText().toString()),2);
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given equation is not valid, throw this error
            else
                Toast.makeText(MainActivity.this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
        //If the sqrt(x) button clicked
        else if (buttonId == R.id.buttonS2) {
            //If the given expression is valid and equal to 1 as a length
            if(isValidExpression(input) && input.length() == 1) {
                //Turn the given input to double, take square-root of it and display it on the screen
                double temp = Math.sqrt(Double.parseDouble(input));
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given expression is valid and bigger than 1 as a length
            else if(isValidExpression(input) && input.length() > 1){
                //Solve the equation
                solveEquation(input);
                //Get the value that is shown in the display screen and take square-root of it
                double temp = Math.sqrt(Double.parseDouble(display.getText().toString()));
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given equation is not valid, throw this error
            else
                Toast.makeText(MainActivity.this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
        //If the % button clicked
        else if (buttonId == R.id.buttonP) {
            //If the given expression is valid and equal to 1 as a length
            if(isValidExpression(input) && input.length() == 1) {
                //Turn the given input to double, take percentage of it and display it on the screen
                double temp = Double.parseDouble(input) / 100;
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given expression is valid and bigger than 1 as a length
            else if(isValidExpression(input) && input.length() > 1){
                //Solve the equation
                solveEquation(input);
                //Turn the given input to double, take percentage of it and display it on the screen
                double temp = Double.parseDouble(display.getText().toString()) / 100;
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given equation is not valid, throw this error
            else
                Toast.makeText(MainActivity.this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
        //If the +/- button clicked
        else if (buttonId == R.id.buttonPN) {
            //If the given expression is valid and equal to 1 as a length
            if(isValidExpression(input) && input.length() == 1) {
                //Turn the given input to double, multiply with -1 of it and display it on the screen
                double temp = (Double.parseDouble(input) * -1);
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given expression is valid and bigger than 1 as a length
            else if(isValidExpression(input) && input.length() > 1){
                //Solve the equation
                solveEquation(input);
                //Turn the given input to double, multiply by -1 and display it on the screen
                double temp = (Double.parseDouble(display.getText().toString()) * -1);
                //Turn the answer to string and display it on the screen
                input = String.valueOf(temp);
                display.setText(input);
                manageInput();
            }
            //If the given equation is not valid, throw this error
            else
                Toast.makeText(MainActivity.this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
    }

    public void solveEquation(String equation) {
        //Stacks to hold numbers and operators
        Stack<Double> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();

        //Split the equation into tokens using regular expressions that contains - + * /
        String[] tokens = equation.split("(?<=[-+*/])|(?=[-+*/])");

        //Process each token
        for (String token : tokens) {
            //Skip empty tokens
            if (token.trim().isEmpty()) {
                continue;
            }

            //Check if the token is an operator
            if (isOperator(token.charAt(0))) {
                //Process operators based on precedence (* and / comes first than - and +)
                while (!operators.isEmpty() && hasPrecedence(token.charAt(0), operators.peek())) {
                    //Call applyOperator function
                    applyOperator(numbers, operators.pop());
                }
                //Push the current operator onto the stack
                operators.push(token.charAt(0));
            } else {
                //Token is a number, push it onto the numbers stack
                numbers.push(Double.parseDouble(token));
            }
        }

        //Process any remaining operators
        while (!operators.isEmpty()) {
            applyOperator(numbers, operators.pop());
        }

        //The final result is the only number left on the stack
        double finalResult = numbers.pop();

        //Display the result
        display.setText(String.valueOf(finalResult));
    }


    /*  Try given string passes on solveEquation function, return true
        If catch any error, return false
        Basically checks the given expression is correct or not
    */
    private boolean isValidExpression(String expression) {
        try {
            solveEquation(expression);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    //Check the operators
    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    //Create the precedence order. * and / comes first that + and -
    private static boolean hasPrecedence(char op1, char op2) {
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) {
            return false;
        }
        return true;
    }

    /*  Take the values from numbers stack
        Depending of the operator between two numbers calculate the answer and push it to stack
        With hasPrecedence function * and / comes first
     */
    private static void applyOperator(Stack<Double> numbers, char operator) {
        double b = numbers.pop();
        double a = numbers.pop();

        if (operator == '+') {
            numbers.push(a + b);
        }
        else if (operator == '-') {
            numbers.push(a - b);
        }
        else if (operator == '*') {
            numbers.push(a * b);
        }
        else if (operator == '/') {
            numbers.push(a / b);
        }
    }

    //When called, adds the values to string and calls the updateDisplay function
    private void appendInput(String value) {
        input += value;
        display.setText(input);
    }

    /* Sets the input length 0
       sets the text 0
       call manageInput()
     */
    private void clearInput() {
        input = "";
        display.setText("0");
        manageInput();
    }
}