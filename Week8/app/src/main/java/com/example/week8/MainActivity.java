package com.example.week8;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText txtBox1;
    EditText txtBox2;
    Integer[] arrayPointSize = {10, 20, 30, 40, 50};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtBox1 = (EditText)findViewById(R.id.txtBox1);
        txtBox2 = (EditText)findViewById(R.id.txtBox2);

        // you may register an individual context menu for each view
        // If you long-click txtBox1 or txtBox2, both will create Menu
        registerForContextMenu(txtBox1);
        registerForContextMenu(txtBox2);
    } //onCreate

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        // decide what context menu needs to be made
        if (v.getId() == txtBox1.getId()) {
            // create a menu for txtBox1 box
            populateMyFirstMenu(menu);
        }
        if (v.getId() == txtBox2.getId()){
            // create a menu for txtBox2 box
            populateMySecondMenu(menu);
        }
    }
    private void populateMyFirstMenu(Menu menu){
        int groupId = 0;
        //arguments: groupId, optionId, order, title
        menu.add(groupId, 1, 1, "10 points");
        menu.add(groupId, 2, 2, "20 points");
        menu.add(groupId, 3, 3, "30 points");
        menu.add(groupId, 4, 4, "40 points");
        menu.add(groupId, 5, 5, "50 points");

        //Order turn the order of given item, blue will be before than green and red
        menu.add(groupId, 6, 8, "Red text");
        menu.add(groupId, 7, 7, "Green text");
        menu.add(groupId, 8, 6, "Blue text");
    } //populateMyFirstMenu

    private void populateMySecondMenu(Menu menu){
        int groupId = 0;
        //arguments: groupId, optionId, order, title
        menu.add(groupId, 9, 1, "Bold");
        menu.add(groupId, 10, 2, "Italic");
        menu.add(groupId, 11, 3, "Normal");
    }//populateMySecondMenu

    // called whenever an item in your context menu is selected
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        return applyMenuOption(item);
    }

    // called whenever an item in your options menu is selected
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        return applyMenuOption(item);
    }

    // apply the action associated to selected item
    private boolean applyMenuOption(MenuItem item){
        int menuItemId = item.getItemId(); //1, 2, 3, ...11
        String strMsg2 = txtBox2.getText().toString();
        if (menuItemId <= 5) {
            // first five option are for setting text size (10pt, 20pt, ... )
            int newPointSize = arrayPointSize[menuItemId - 1];
            txtBox1.setTextSize(newPointSize);
            txtBox2.setTextSize(newPointSize);
        }
        else {
            // either change color on txtBox1 or style on txtBox2
            if (menuItemId == 6)
                txtBox1.setTextColor(Color.RED); // red
            else if (menuItemId == 7)
                txtBox1.setTextColor(Color.GREEN); // green
            else if (menuItemId == 8)
                txtBox1.setTextColor(Color.BLUE); // blue
            else if (menuItemId == 9)
                txtBox2.setText(beautify(strMsg2, "BOLD")); //bold
            else if (menuItemId == 10)
                txtBox2.setText(beautify(strMsg2, "ITALIC")); //italic
            else if (menuItemId == 11)
                txtBox2.setText(beautify(strMsg2, "NORMAL")); //normal
        }
        return false;
    } //applyMenuOption

    // changing text style using HTML formatting
    // Spanned is text to which you could add formatting features
    private Spanned beautify (String originalText, String selectedStyle){
        Spanned answer = null;
        if (selectedStyle.equals("BOLD"))
            answer = Html.fromHtml("<b>" + originalText +"</b>");
        else if (selectedStyle.equals("ITALIC"))
            answer = Html.fromHtml("<i>" + originalText +"</i>");
        else if (selectedStyle.equals("NORMAL"))
            answer = Html.fromHtml("<normal>" + originalText +"</normal");
        return answer;
    } //beautify

    //Difference between context menu and option menu is: In context menu you hold and get only the given box's menu items
    //But in option menu you get all the menu items by opening the menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        populateMyFirstMenu(menu);
        return true;
    } //onCreateOptionMenu

} //class