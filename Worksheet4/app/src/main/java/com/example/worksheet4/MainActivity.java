package com.example.worksheet4;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ListActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends ListActivity {

    private EditText nameEditText;
    private EditText ageEditText;
    private List<String> listForStrings;
    private ArrayAdapter<String> arrayAdapter;
    private Button addButton;
    private Button removeButton;
    private Button resetButton;
    private int indicator = 0;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameEditText = findViewById(R.id.nameEditText);
        ageEditText = findViewById(R.id.ageEditText);

        addButton = findViewById(R.id.addButton);
        removeButton = findViewById(R.id.removeButton);
        resetButton = findViewById(R.id.resetButton);

        listForStrings = new ArrayList<>();
        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listForStrings);
        setListAdapter(arrayAdapter); // Use the setListAdapter method provided by ListActivity

        //When click add button check if the given age is valid, and add the data in an array
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEditText.getText().toString();
                String ageString = ageEditText.getText().toString();
                int age = 0;
                try {
                    age = Integer.parseInt(ageString);
                } catch (NumberFormatException e) {
                    // Handle the exception
                }
                if (age <= 0) {
                    Toast.makeText(MainActivity.this, "Age must be greater than zero", Toast.LENGTH_SHORT).show();
                } else {
                    listForStrings.add("Name is: "+ name+ ", Age is: "+age);
                    arrayAdapter.notifyDataSetChanged(); // Notify the adapter of data change
                    nameEditText.setText("");
                    ageEditText.setText("");
                }
            }
        });

        //When click reset button, clear the array
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listForStrings.clear();
                arrayAdapter.notifyDataSetChanged(); // Notify the adapter of data change
            }
        });

        //When click remove button check if any line selected if so remove that line else throw exception
        removeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition >= 0) {
                    listForStrings.remove(selectedPosition);
                    arrayAdapter.notifyDataSetChanged(); // Notify the adapter of data change
                    selectedPosition = -1;
                }
                else {
                    Toast.makeText(MainActivity.this, "Please select a line to remove", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    //Check and update user input for selecting a line
    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        selectedPosition = position;
        String text = "You selected Pos: " + position + " "+listForStrings.get(position);
        Toast.makeText(MainActivity.this, text, Toast.LENGTH_SHORT).show();
    }
}
