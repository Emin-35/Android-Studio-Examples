package com.example.week4ex2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {

    //Because of normal id, we need to initialize the list
    private ListView myList;
    private TextView txtMsg;
    private ArrayAdapter<String> arrayAdapter;
    private String []items = {"Data 0","Data 1", "Data 2", "Data 3", "Data 4", "Data 5", "Data 6", "Data 7", "Data 8", "Data 9"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myList.findViewById(R.id.myList);
        txtMsg.findViewById(R.id.txtMsg);
        //arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        //Using custom layout with array Adapter
        arrayAdapter = new ArrayAdapter<>(this,R.layout.my_custom_layout,R.id.txtCustomView,items);
        myList.setAdapter(arrayAdapter);
        myList.setOnItemClickListener(this);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String text = "Pos: " + position + " "+items[position];
        txtMsg.setText(text);
    }
}