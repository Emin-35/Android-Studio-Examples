package com.example.week4example4;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

public class MainActivity extends Activity implements TextWatcher {
    TextView txtMsg;
    AutoCompleteTextView txtAutoComplete;
    String[] items = {
            "words", "starting", "with", "set", "Setback",
            "Setline", "Setoffs", "Setouts", "Setters", "Setting",
            "Settled", "Settler", "Wordless", "Wordiness", "Adios",
            "example1", "example2", "example3", "example4", "example5",
            "more1", "more2", "more3", "more4", "more5",
            "text1", "text2", "text3", "text4", "text5",
            "array1", "array2", "array3", "array4", "array5",
            "additional1", "additional2", "additional3", "additional4", "additional5"
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtMsg = (TextView) findViewById(R.id.txtMsg);
        txtAutoComplete = (AutoCompleteTextView) findViewById(R.id.autoCompleteTextView1);
        txtAutoComplete.addTextChangedListener(this);
        txtAutoComplete.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_list_item_single_choice, items));
    }//onCreate
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        txtMsg.setText(txtAutoComplete.getText());
    }
    public void beforeTextChanged(CharSequence s, int start, int count,int after) {
// needed for interface, but not used
    }
    public void afterTextChanged(Editable s) {
// needed for interface, but not used
    }

}//class