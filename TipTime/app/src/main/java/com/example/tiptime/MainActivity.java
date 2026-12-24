package com.example.tiptime;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText billInput;
    private TextInputEditText tipInput;
    private SwitchMaterial roundSwitch;
    private TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billInput = findViewById(R.id.billInput);
        tipInput = findViewById(R.id.tipInput);
        roundSwitch = findViewById(R.id.roundSwitch);
        tipResult = findViewById(R.id.tipResult);

        // أي تغيير بالنص بيعيد الحساب فوراً
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                calculateTip();
            }
        };
        billInput.addTextChangedListener(watcher);
        tipInput.addTextChangedListener(watcher);

        // أي تغيير بالـ Switch بيعيد الحساب أيضاً
        roundSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        double bill = parse(billInput.getText());
        double percent = parse(tipInput.getText());

        double tip = bill * percent / 100;
        if (roundSwitch.isChecked()) {
            tip = Math.ceil(tip); // تقريب لأعلى رقم صحيح
        }

        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        tipResult.setText("Tip Amount: " + formatted);
    }

    // تحويل النص لرقم، وإذا كان فاضي أو غلط بيرجع 0
    private double parse(CharSequence text) {
        if (text == null || text.length() == 0) {
            return 0;
        }
        try {
            return Double.parseDouble(text.toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}