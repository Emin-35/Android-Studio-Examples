package com.example.week6;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AnalogClock;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TabHost;
import android.widget.Toast;

import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private AnalogClock analogClock;
    private TabHost tabHost;
    private Button btnGo,btnDisplay,btnReset;
    private EditText editText;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        analogClock = findViewById(R.id.tabClock);
        //Because it is embedded we use android.R.id.tabhost
        tabHost = findViewById(android.R.id.tabhost);
        editText = findViewById(R.id.editText);
        btnGo = findViewById(R.id.btnGo);
        btnDisplay = findViewById(R.id.btnDisplay);
        btnReset = findViewById(R.id.btnReset);
        imageView = findViewById(R.id.imageView);

        tabHost.setup();
        TabHost.TabSpec tabSpec;

        //Creating a new spec named screen-1 for the clock
        tabSpec = tabHost.newTabSpec("screen-1");
        //Adding layout of this file's layout
        tabSpec.setContent(R.id.tab1);
        //Giving it a name and if we want we can give it an icon
        tabSpec.setIndicator("Clock", null);
        //Adding it to the tab
        tabHost.addTab(tabSpec);

        //Same thing as screen-1 for the login page
        tabSpec = tabHost.newTabSpec("screen-2");
        tabSpec.setContent(R.id.tab2);
        //Giving an icon
        tabSpec.setIndicator("Login",
                getResources().getDrawable(R.drawable.ic_launcher_foreground));
        tabHost.addTab(tabSpec);

        //Screen 3 for displaying picture of Istanbul
        tabSpec = tabHost.newTabSpec("screen-3");
        //Adding layout of this file's layout
        tabSpec.setContent(R.id.tab3);
        //Giving it a name and if we want we can give it an icon
        tabSpec.setIndicator("Display", null);
        //Adding it to the tab
        tabHost.addTab(tabSpec);

        //We can set current tab to show 0 for clock, 1 for login so far so long
        tabHost.setCurrentTab(1);
        //// tabHost.setCurrentTabByTag("screen1"); also works

        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String theUser = editText.getText().toString();
                editText.setText("Hello " + theUser + " \n" + new Date());
                hideVirtualKeyboard();
            }
        });

        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(R.drawable.pictureist);
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageDrawable(null);
            }
        });

        tabHost.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tagId) {
                // do something useful with the selected screen
                String text = "Im currently on: " + tagId + "\nindex: "
                        + tabHost.getCurrentTab();
                switch (tabHost.getCurrentTab()) {
                    case 0: // do something for layout-0
                        hideVirtualKeyboard();
                        break;
                    case 1: // do something for layout-1
                        break;
                }
                //Toast.LENGTH_LONG == 1
                //Toast.LENGTH_SHORT == 0
                Toast.makeText(getApplicationContext(), text, Toast.LENGTH_LONG).show();
            }
        });

    }
    public void hideVirtualKeyboard() {
        // temporarily remove the virtual keyboard
        ((InputMethodManager) getSystemService(Activity.INPUT_METHOD_SERVICE))
                .toggleSoftInput(InputMethodManager.SHOW_IMPLICIT, 0);
    }
    public void showVirtualKeyboard() {
        // no used – shown for completeness
        ((InputMethodManager) getSystemService(Activity.INPUT_METHOD_SERVICE))
                .toggleSoftInput(InputMethodManager.SHOW_IMPLICIT, 0);
    }
}