package com.example.example11;

import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    CheckBox chkCream,chkSugar,chkMilk,chkExtra;

    Button btnPay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chkCream = findViewById(R.id.chkCream);
        chkSugar = findViewById(R.id.chkSugar);
        chkMilk = findViewById(R.id.chkMilk);
        chkExtra = findViewById(R.id.chkExtra);

        btnPay = findViewById(R.id.btnPay);

        btnPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String msg = "Coffee ";
                if (chkCream.isChecked()) {
                    msg += " & Cream ";
                }
                if (chkSugar.isChecked()){
                    msg += " & Sugar";
                }
                if (chkMilk.isChecked()){
                    msg += " & Milk";
                }
                if (chkExtra.isChecked()){
                    msg += " & Extra";
                }
                Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_SHORT).show();
            }
        });
    }
}