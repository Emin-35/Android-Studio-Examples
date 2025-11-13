package com.example.week7;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ThirdFragment extends Fragment {
    private Button btnThird;
    private ImageView imageView;
    private View view;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view= inflater.inflate(R.layout.fragment_three_view,container,false);
        btnThird=view.findViewById(R.id.btnThird);
        imageView=view.findViewById(R.id.imageView);
        btnThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.setImageResource(R.drawable.pictureist);
                Toast.makeText(getActivity(),"Third Fragment",Toast.LENGTH_LONG).show();
            }
        });

        return view;
    }
}
