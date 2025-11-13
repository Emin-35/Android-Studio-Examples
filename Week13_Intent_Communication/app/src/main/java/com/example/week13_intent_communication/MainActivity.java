package com.example.week13_intent_communication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText txtValue1;
    EditText txtValue2;
    TextView txtResult;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtValue1 = (EditText)findViewById(R.id.EditText01);
        txtValue2 = (EditText)findViewById(R.id.EditText02);
        txtResult = (TextView) findViewById(R.id.txtResult);

        btnAdd = (Button) findViewById(R.id.btnAdd);
    }

    public void add(View view) {
        Integer v1 = Integer.parseInt(txtValue1.getText().toString());
        Integer v2 = Integer.parseInt(txtValue2.getText().toString());

        // create intent to call Activity2
        Intent myIntent = new Intent(MainActivity.this, ActivityTwo.class);

        // create a Bundle (MAP) container to ship data
        Bundle myDataBundle = new Bundle();

        // add <key,value> data items to the container
        myDataBundle.putInt("val1", v1);
        myDataBundle.putInt("val2", v2);

        // attach the container to the intent
        myIntent.putExtras(myDataBundle);

        // call Activity2, tell your local listener to wait a
        // response sent to a listener known as 101
        startActivityForResult(myIntent, 101);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        try {
            if ((requestCode == 101 ) && (resultCode == Activity.RESULT_OK)){
                Bundle myResultBundle = data.getExtras();
                Double myResult = myResultBundle.getDouble("result");
                txtResult.setText("Sum is " + myResult);
            }
        }
        catch (Exception e) {
            txtResult.setText("Problems - " + requestCode + " " + resultCode);
        }
    }
}