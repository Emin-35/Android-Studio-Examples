package com.example.worksheet7;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;


public class FirstFragment extends Fragment {

    private Button btnSubmit;
    private EditText editTextName,editTextLastName,editTextAge,editTextID;
    private TextView textViewString;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_one,container,false);

        btnSubmit = view.findViewById(R.id.btnSubmit);
        editTextName = view.findViewById(R.id.editTextName);
        editTextLastName = view.findViewById(R.id.editTextLastName);
        editTextAge = view.findViewById(R.id.editTextAge);
        editTextID = view.findViewById(R.id.editTextID);
        textViewString = view.findViewById(R.id.textViewString);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String studentName = editTextName.getText().toString();
                String studentLastName = editTextLastName.getText().toString();
                String studentAge = editTextAge.getText().toString();
                String studentID = editTextID.getText().toString();

                //If one of the field is empty, throw exception
                if (TextUtils.isEmpty(studentName) || TextUtils.isEmpty(studentLastName) ||
                        TextUtils.isEmpty(studentAge) || TextUtils.isEmpty(studentID)) {
                    Toast.makeText(getActivity(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                }
                //Else write down the student information
                else {
                    String message = "Student Name: " + studentName + "\nStudentLastName: " + studentLastName + "\nStudent Age: " + studentAge + "\nStudentID: "+ studentID;

                    textViewString.setText(message);
                }
            }
        });

        return view;
    }
}
