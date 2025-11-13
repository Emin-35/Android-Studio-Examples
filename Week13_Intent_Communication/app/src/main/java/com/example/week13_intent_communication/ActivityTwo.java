package com.example.week13_intent_communication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class ActivityTwo extends Activity {
    EditText dataReceived;
    Button btnDone;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_two);
        dataReceived = (EditText) findViewById(R.id.etDataReceived);
        btnDone = (Button) findViewById(R.id.btnDone);

        // pick call made to Activity2 via Intent
        Intent myLocalIntent = getIntent();
        // look into the bundle sent to Activity2 for data items
        Bundle myBundle = myLocalIntent.getExtras();
        Integer v1 = myBundle.getInt("val1");
        Integer v2 = myBundle.getInt("val2");

        // operate on the input data
        Integer vResult = v1 + v2;

        // for illustration purposes. show data received & result
        dataReceived.setText("Data received is \n"
                + "val1= " + v1 + "\nval2= " + v2
                + "\n\nresult= " + vResult);
        // add to the bundle the computed result
        myBundle.putDouble("vresult", vResult);
        // attach updated bumble to invoking intent
        myLocalIntent.putExtras(myBundle);
        // return sending an OK signal to calling activity
        setResult(Activity.RESULT_OK, myLocalIntent);
        // experiment: remove comment
        // finish();

    }//onCreate

    public void done(View view) {
        finish();
    }
}