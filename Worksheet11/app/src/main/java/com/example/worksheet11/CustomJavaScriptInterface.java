package com.example.worksheet11;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

public class CustomJavaScriptInterface {
    private Context context;
    CustomJavaScriptInterface(Context context) {
        // remember the application's context
        this.context = context;
    }
    @JavascriptInterface
    public void showToast(String toastMsg) {
        // instead of dull JavaScript alert() use flashy Toasts
        Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show();
    }
    @JavascriptInterface
    public String getPhoneNumber(String person) {
        // accept a person's name and fake that you are
        // searching the Android's Contacts Database
        person = person.toLowerCase();
        if (person.equals("jose cuervo"))
            return "555-1111";
        else if (person.equals("waldo"))
            return "555-2222";
        else
            return "555-3333";
    }
}
