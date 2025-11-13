package com.example.week4ex1;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ListActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class MainActivity extends ListActivity {

    private String []items = {"Data 0","Data 1", "Data 2", "Data 3", "Data 4", "Data 5", "Data 6", "Data 7", "Data 8", "Data 9"};
    private ArrayAdapter<String> arrayAdaptor;
    private TextView txtMsg;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtMsg = findViewById(R.id.txtMsg);
        //For adaptor we need the layout and the arrays of items(the name of the items)
        arrayAdaptor = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,items);
        setListAdapter(arrayAdaptor);
    }

    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        String text = "Pos: " + position + " "+items[position];
        txtMsg.setText(text);
    }
}