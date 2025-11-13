package com.example.week8_fragmentcommunication;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    private EditText editText;
    private Button btnSendMessage;

    //Our Interface
    private FirstFragmentListener firstFragmentListener;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_first,container,false);

        editText = view.findViewById(R.id.editText);
        btnSendMessage = view.findViewById(R.id.btnSendMessage);

        btnSendMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //If the Interface called by first fragment
                if(firstFragmentListener != null) {
                    //getMessage because we have String message in the Interface
                    firstFragmentListener.getMessage(editText.getText().toString());
                }

            }
        });
        return view;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if(context instanceof FirstFragmentListener) {
            //Type casting of the context with our Interface
            firstFragmentListener = (FirstFragmentListener) context;
        }
    }
}
