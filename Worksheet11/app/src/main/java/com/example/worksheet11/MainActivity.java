package com.example.worksheet11;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;

public class MainActivity extends Activity {
    @SuppressLint("SetJavaScriptEnabled")
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        WebView webview = (WebView) findViewById(R.id.webView1);
        webview.getSettings().setJavaScriptEnabled(true);
        webview.addJavascriptInterface(new CustomJavaScriptInterface(this),
                "HtmlAndroidBridge");
        // if the HTML file is in the app's memory space use:
        webview.loadUrl("file:///android_asset/my_local_page1.html");
        // if the HTML files are stored in the SD card, use:
        // webview.loadUrl("file:///sdcard/my_local_webpage1.html");

        // CAUTION: Manifest must include
        // <uses-permission android:name="android.permission.INTERNET"/>
        // <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"/>
    }//onCreate
}//class