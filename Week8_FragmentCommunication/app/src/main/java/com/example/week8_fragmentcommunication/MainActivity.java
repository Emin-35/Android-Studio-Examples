package com.example.week8_fragmentcommunication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity implements FirstFragmentListener{

    //Class instances
    private FirstFragment firstFragment = new FirstFragment();
    private SecondFragment secondFragment = new SecondFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //We have nothing in the instance
        if(savedInstanceState == null) {
            //Add first and second fragment
            addFragment(firstFragment, R.id.frameLayout1);
            addFragment(secondFragment, R.id.frameLayout2);
        }
        else {
            //We need type casting
            firstFragment = (FirstFragment) getFragmentID(R.id.frameLayout1);
            secondFragment = (SecondFragment) getFragmentID(R.id.frameLayout2);
        }
    }

    @Override
    public void getMessage(String msg) {
        //Calling the SecondFragment class's public TextView function
        secondFragment.getTextView().setText(msg);
    }

    // !!! Helper method for adding a fragment
    private void addFragment(Fragment fragment, int layoutID) {
        getSupportFragmentManager().beginTransaction().add(layoutID,fragment).commit();
    }

    // !!! Helper method for finding a fragment by ID
    private Fragment getFragmentID(int layoutID) {
        return getSupportFragmentManager().findFragmentById(layoutID);
    }
}