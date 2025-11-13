package com.example.worksheet7;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {
    private EditText editTextAmount;
    private RadioGroup radioGroupConversionType;
    private Button btnConvert;
    private TextView textViewResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_two,container,false);

        editTextAmount = view.findViewById(R.id.editTextAmount);
        radioGroupConversionType = view.findViewById(R.id.radioGroupConversionType);
        btnConvert = view.findViewById(R.id.btnConvert);
        textViewResult = view.findViewById(R.id.textViewResult);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amountStr = editTextAmount.getText().toString();
                //Check for the given amount is empty
                if (amountStr.isEmpty()) {
                    Toast.makeText(getActivity(), "Please enter an amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                double amount;
                //If the given amount is not a number
                try {
                    amount = Double.parseDouble(amountStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(getActivity(), "Invalid amount format", Toast.LENGTH_SHORT).show();
                    return;
                }

                int checkedRadioButtonId = radioGroupConversionType.getCheckedRadioButtonId();

                //If none of the radio buttons are selected
                if(checkedRadioButtonId == -1) {
                    Toast.makeText(getActivity(), "Please select a conversion type", Toast.LENGTH_SHORT).show();
                    return;
                }

                double result;

                //Check if the user click one of the radio buttons
                if (checkedRadioButtonId == R.id.radioButtonUsdToLira) {
                    // Convert USD to Lira
                    result = amount * 28.92;
                } else if (checkedRadioButtonId == R.id.radioButtonLiraToUsd) {
                    // Convert Lira to USD
                    result = amount / 28.92;
                } else {
                    Toast.makeText(getActivity(), "Please select a conversion type", Toast.LENGTH_SHORT).show();
                    return;
                }

                textViewResult.setText(String.format("%.2f", result));
            }
        });
        return view;
    }
}
