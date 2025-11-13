package com.example.week11_webviews;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    //Right click on app folder top left, and add folder called assets
    //From there we can upload our html page code
    WebView myWeb;
    TextView txtMsg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtMsg = findViewById(R.id.txtMsg);

        myWeb = findViewById(R.id.myWeb);
        //Enabling JS
        myWeb.getSettings().setJavaScriptEnabled(true);
        myWeb.setWebViewClient(new WebViewClient());

        /*
            Upload an external web page
            We need permission for accessing the Internet, Go to manifests
            <uses-permission android:name="android.permission.INTERNET"/>

        myWeb.loadUrl("https://bilgi.edu.tr");
        */

        //Giving internal file instead of a webpage url
        //android_asset not android_assets !!!!!
        myWeb.loadUrl("file:///android_asset/ankara.html");
        registerForContextMenu(myWeb);

    }

    // browser navigation implemented through the option-menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.myweb_menu,menu);
        return true;
    }// onCreateOptionsMenu

    //Helper method for selected items
    private boolean menuOption(MenuItem item) {

        //Using IDs
        int option = item.getItemId();
        if(option == R.id.forward_page)
            myWeb.goForward();
        if(option == R.id.back_page)
            myWeb.goBack();
        if(option == R.id.reload_page)
            myWeb.reload();
        if(option == R.id.zoom_in)
            myWeb.zoomIn();
        if(option == R.id.zoom_out)
            myWeb.zoomOut();
        /*
        By using string
        String option = item.getTitle().toString();
        if (option.equals("Forward Page"))
            myWeb.goForward();
        if (option.equals("Back Page"))
            myWeb.goBack();
        if (option.equals("Reload Page"))
            myWeb.reload();
        if (option.equals("Zoom In"))
            myWeb.zoomIn();
        if (option.equals("Zoom Out"))
            myWeb.zoomOut();
         */

        return true;
    }// menuOption

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.myweb_menu,menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        //return super.onContextItemSelected(item);
        return menuOption(item);
    }
}