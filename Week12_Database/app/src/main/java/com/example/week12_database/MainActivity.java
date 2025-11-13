package com.example.week12_database;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.example.week12_database.R;

import java.io.File;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private TextView msgBox;
    private EditText editName, editLastName;
    private SQLiteDatabase database = null;
    private ListView listView;
    private String path;
    private Button btnRead,btnWrite,btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        msgBox = findViewById(R.id.msgBox);
        editName = findViewById(R.id.editName);
        editLastName = findViewById(R.id.editLastName);
        listView = findViewById(R.id.listView);
        /*
        btnRead = findViewById(R.id.btnRead);
        btnWrite = findViewById(R.id.btnWrite);
        btnDelete = findViewById(R.id.btnDelete);
         */
        File myDbPath = getApplication().getFilesDir();
        path = myDbPath + "/" + "cmpe408"; // name of the database
        msgBox.setText(path);

        // create our database
        try {
            if (!databaseExist()){
                //if we don't have the database
                database = SQLiteDatabase.openDatabase(path,null,SQLiteDatabase.CREATE_IF_NECESSARY);
                Toast.makeText(getApplication(),"data base is created",Toast.LENGTH_LONG).show();
                // Create table
                String table = "create table student (recID integer PRIMARY KEY autoincrement, name text, surname text);";
                // execute the SQL script
                database.execSQL(table); // now we have the table
                Toast.makeText(getApplication(),"table is created",Toast.LENGTH_LONG).show();
                // insert data into the table
                String name= "Istanbul";
                String lastName= "Turkey";

                // write the "insert" script
                String input = "insert into student (name, surname) values ('"+name+"', '"+lastName+"')";
                // execute it
                database.execSQL(input);
                Toast.makeText(getApplication(),"data is inserted",Toast.LENGTH_LONG).show();
                msgBox.setText("We have data in the table");


            }
            else {
                Toast.makeText(getApplication(),"we have a database already",Toast.LENGTH_LONG).show();

            }
        }
        catch (SQLException e){
            msgBox.setText(e.getMessage());
        }
    }

    // helper method to check if we have a database

    private boolean databaseExist(){
        File dbFile = new File(path);
        return dbFile.exists();
    }

    // read from the database and display it on the listview
    public void read(View v){
        database = SQLiteDatabase.openDatabase(path,null,SQLiteDatabase.CREATE_IF_NECESSARY);
        String data = "select * from student";
        Cursor cursor = database.rawQuery(data, null);
        ArrayList<String> students = new ArrayList<>();
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, students);
        while (cursor.moveToNext()){
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String surname = cursor.getString(cursor.getColumnIndexOrThrow("surname"));
            String result = name + "   "+surname;
            students.add(result);

        }
        listView.setAdapter(adapter);
        database.close();
    }
    // insert into the database

    public void write(View v){
        try {
            database = SQLiteDatabase.openDatabase(path, null, SQLiteDatabase.CREATE_IF_NECESSARY);
            String name = editName.getText().toString();
            String lastName = editLastName.getText().toString();
            String input = "insert into student (name, surname) values ('" + name + "', '" + lastName + "')";
            database.execSQL(input);
            Toast.makeText(getApplication(), "Data inserted", Toast.LENGTH_LONG).show();

            // reset fields
            editName.setText("");
            editLastName.setText("");
            database.close();
        }
        catch (SQLException e){
            msgBox.setText(e.getMessage());
        }
    }
    // delete a content from database depending on the surname
    public void delete(View v){
        try {
            database = SQLiteDatabase.openDatabase(path, null, SQLiteDatabase.CREATE_IF_NECESSARY);
            String lastName = editLastName.getText().toString();
            String remove = "delete from student where surname = '" + lastName + "'";
            database.execSQL(remove);
            Toast.makeText(getApplication(), lastName + " is deleted", Toast.LENGTH_LONG).show();

            // reset fields
            editLastName.setText("");
            database.close();
        } catch (SQLException e){
            msgBox.setText(e.getMessage());
        }
    }

}