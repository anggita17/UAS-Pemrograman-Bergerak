
package com.example.modul6;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class ConvWeightFragment extends Fragment {

    public ConvWeightFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_conv_weight, container, false);

        TextInputEditText etValue = view.findViewById(R.id.etValue);
        Spinner spFrom = view.findViewById(R.id.spFrom);
        Spinner spTo = view.findViewById(R.id.spTo);
        TextView tvResult = view.findViewById(R.id.tvResult);
        Button btnConvert = view.findViewById(R.id.btnConvert);
        Button btnReset = view.findViewById(R.id.btnReset);

        String[] units = {"kg", "g", "lb"};
        ArrayAdapter<String> ad = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, units);
        spFrom.setAdapter(ad);
        spTo.setAdapter(ad);
        spFrom.setSelection(0);
        spTo.setSelection(1);

        btnConvert.setOnClickListener(v -> {
            String valStr = etValue.getText() != null ? etValue.getText().toString().trim() : "";
            if (TextUtils.isEmpty(valStr)) {
                etValue.setError("Nilai wajib diisi");
                etValue.requestFocus();
                return;
            }
            try {
                double value = Double.parseDouble(valStr);
                String from = spFrom.getSelectedItem().toString();
                String to = spTo.getSelectedItem().toString();

                double kg = toKg(value, from);
                double out = fromKg(kg, to);

                tvResult.setText(String.format(Locale.getDefault(),
                        "%.4f %s", out, to));
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(), "Input tidak valid", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            etValue.setText("");
            tvResult.setText("Hasil: -");
            spFrom.setSelection(0);
            spTo.setSelection(1);
            etValue.requestFocus();
        });

        return view;
    }

    private double toKg(double v, String unit) {
        switch (unit) {
            case "g": return v / 1000.0;
            case "lb": return v * 0.45359237;
            default: return v; // kg
        }
    }

    private double fromKg(double kg, String unit) {
        switch (unit) {
            case "g": return kg * 1000.0;
            case "lb": return kg / 0.45359237;
            default: return kg; // kg
        }
    }
}
