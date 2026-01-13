
package com.example.modul6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class ConvHomeFragment extends Fragment {

    public ConvHomeFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_conv_home, container, false);

        MaterialCardView cardLength = view.findViewById(R.id.cardLength);
        MaterialCardView cardTemp = view.findViewById(R.id.cardTemp);
        MaterialCardView cardWeight = view.findViewById(R.id.cardWeight);

        cardLength.setOnClickListener(v -> open(new ConvLengthFragment()));
        cardTemp.setOnClickListener(v -> open(new ConvTempFragment()));
        cardWeight.setOnClickListener(v -> open(new ConvWeightFragment()));

        return view;
    }

    private void open(Fragment fragment) {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.conversion_fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
