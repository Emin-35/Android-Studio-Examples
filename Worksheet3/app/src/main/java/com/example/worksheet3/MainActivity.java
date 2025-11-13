package com.example.worksheet3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    RadioButton radEspresso,radDecaf,radTurkish;
    CheckBox chkCream,chkSugar;
    Button btnPay, btnReset, btnExit, btnToast;
    EditText totalCups;

    public double total = 0.0; // Total price as a class-level variable
    public int totalNumberofCups = 0; //Initial cup value is 0
    public String payment = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radEspresso = findViewById(R.id.radEspresso);
        radDecaf = findViewById(R.id.radDecaf);
        radTurkish = findViewById(R.id.radTurkish);

        chkCream = findViewById(R.id.chkCream);
        chkSugar = findViewById(R.id.chkSugar);

        btnPay = findViewById(R.id.btnPay);
        btnReset = findViewById(R.id.btnReset);
        btnExit = findViewById(R.id.btnExit);
        btnToast = findViewById(R.id.btnToast);

        totalCups = findViewById(R.id.totalCups);

        //Making this so that user can only select one radio button
        radEspresso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radDecaf.setChecked(false);
                radTurkish.setChecked(false);
            }
        });
        radDecaf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radEspresso.setChecked(false);
                radTurkish.setChecked(false);
            }
        });
        radTurkish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radEspresso.setChecked(false);
                radDecaf.setChecked(false);
            }
        });

        //Adding click listener on pay button
        btnPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String msg = "";
                //Initial value of total and dummyNumber(Its for checking if a coffee option is selected)
                total = 0;
                int dummyNumber = 0;
                //Turn the given cup number into int.
                totalNumberofCups = Integer.parseInt(totalCups.getText().toString());
                //When ever radio-buttons or checkboxes are active, edit int total value and msg string
                if (radEspresso.isChecked()) {
                    total += 100.0 * totalNumberofCups;
                    msg = "Total Price: $"+ total +" of "+totalNumberofCups+" cups Espresso";
                    dummyNumber = 1;
                    payment = "You're being charged total of: "+total+"$ for selecting "+totalNumberofCups+" cups of "+radEspresso.getText().toString();
                }
                else if (radDecaf.isChecked()) {
                    total += 150.0 * totalNumberofCups;
                    msg = "Total Price: $"+ total +" of "+totalNumberofCups+" cups Decaf";
                    dummyNumber = 1;
                    payment = "You're being charged total of: "+total+"$ for selecting "+totalNumberofCups+" cups of "+radDecaf.getText().toString();
                }
                else if (radTurkish.isChecked()) {
                    total += 250.0 * totalNumberofCups;
                    msg = "Total Price: $"+ total +" of "+totalNumberofCups+" cups Turkish Coffee";
                    dummyNumber = 1;
                    payment = "You're being charged total of: "+total+"$ for selecting "+totalNumberofCups+" cups of "+radTurkish.getText().toString();
                }
                //If nothing is selected
                if (dummyNumber == 1) {
                    if (chkCream.isChecked()) {
                        msg += " & Cream ";
                    }
                    else if (chkSugar.isChecked()){
                        msg += " & Sugar";
                    }
                }
                else
                    msg = "Please select a coffee type.";

                //Print the final text
                Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Clear the selected RadioButton by unchecking all RadioButtons in the RadioGroup
                radDecaf.setChecked(false);
                radEspresso.setChecked(false);
                radTurkish.setChecked(false);

                // Clear the CheckBoxes
                chkCream.setChecked(false);
                chkSugar.setChecked(false);

                // Clear the EditText
                totalCups.setText("1");
                payment = "";
            }
        });

        //Exit button will close the app
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnToast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Print the final text
                Toast.makeText(getApplicationContext(), payment, Toast.LENGTH_SHORT).show();
            }
        });
    }
}