package com.example.week13_intents;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void goGoogle(View v) {
        String url = "http://google.com";
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
    public void send(View v) {
        String []recipients = {"aaa@gmail.com", "bbb@bilgi.edu.tr"};
        String subject = "Cmpe 408";
        String content = "This is the last lecture";

        Intent intent = new Intent(Intent.ACTION_SEND, Uri.parse("mail to"));
        intent.putExtra(Intent.EXTRA_EMAIL, recipients);
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, content);
        intent.setType("text/plain");
        startActivity(Intent.createChooser(intent,"choose...."));
    }
}