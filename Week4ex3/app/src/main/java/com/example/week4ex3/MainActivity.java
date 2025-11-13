package com.example.week4ex3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener, AdapterView.OnItemClickListener {
    private Spinner mySpinner;
    private GridView myGrid;
    private TextView txtMsg;
    private ArrayAdapter<String> arrayAdapter;
    private String []items = {"Data 0","Data 1", "Data 2", "Data 3", "Data 4", "Data 5", "Data 6", "Data 7", "Data 8", "Data 9"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //mySpinner = findViewById(R.id.mySpinner);
        myGrid = findViewById(R.id.myGrid);
        txtMsg = findViewById(R.id.txtMsg);
        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,items);
        /*
        mySpinner.setAdapter(arrayAdapter);
        mySpinner.setOnItemSelectedListener(this);
         */
        myGrid.setAdapter(arrayAdapter);
        myGrid.setOnItemClickListener(this);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String text = "Pos: " + position + " "+items[position];
        txtMsg.setText(text);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String text = "Pos: " + position + " "+items[position];
        txtMsg.setText(text);
    }
}