package com.example.week2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    private EditText input;
    private TextView txtDisplay;
    private Button btnSubmit, btnReset, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input = findViewById(R.id.inputName);
        txtDisplay = findViewById(R.id.txtDisplay);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = input.getText().toString();
                txtDisplay.setText(msg);
                Toast.makeText(getApplicationContext(),msg,Toast.LENGTH_LONG).show();
            }
        });

        btnReset = findViewById(R.id.btnReset);
        btnExit = findViewById(R.id.btnExit);

        btnExit.setOnClickListener(this);
        btnReset.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if(v.getId() ==btnReset.getId()) {
            Toast.makeText(getApplicationContext(),"Reset Option",Toast.LENGTH_LONG).show();
        }
        else if(v.getId() ==btnExit.getId())
            Toast.makeText(getApplicationContext(),"Reset Option",Toast.LENGTH_LONG).show();
    }
}