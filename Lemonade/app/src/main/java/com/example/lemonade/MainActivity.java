package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // المراحل الأربعة
    private static final int SELECT = 0;   // شجرة الليمون
    private static final int SQUEEZE = 1;  // عصر الليمونة
    private static final int DRINK = 2;    // شرب العصير
    private static final int RESTART = 3;  // الكاس الفاضي

    private int lemonadeState = SELECT;
    private int squeezeCount = 0;     // كم مرة ضغط المستخدم
    private int squeezeNeeded = 0;    // كم مرة لازم يضغط (عشوائي)
    private final Random random = new Random();

    private ImageView lemonImage;
    private TextView lemonText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemonImage);
        lemonText = findViewById(R.id.lemonText);

        // استرجاع الحالة لو انقلبت الشاشة
        if (savedInstanceState != null) {
            lemonadeState = savedInstanceState.getInt("state", SELECT);
            squeezeCount = savedInstanceState.getInt("count", 0);
            squeezeNeeded = savedInstanceState.getInt("needed", 0);
        }
        updateUI();

        lemonImage.setOnClickListener(v -> onLemonClicked());
    }

    private void onLemonClicked() {
        switch (lemonadeState) {
            case SELECT:
                // قطفنا ليمونة: نحدد عدد الضغطات العشوائي (من 2 إلى 5)
                squeezeNeeded = random.nextInt(4) + 2;
                squeezeCount = 0;
                lemonadeState = SQUEEZE;
                break;
            case SQUEEZE:
                squeezeCount++;
                if (squeezeCount >= squeezeNeeded) {
                    lemonadeState = DRINK;
                }
                break;
            case DRINK:
                lemonadeState = RESTART;
                break;
            case RESTART:
                lemonadeState = SELECT;
                break;
        }
        updateUI();
    }

    private void updateUI() {
        int imageRes;
        int textRes;

        switch (lemonadeState) {
            case SELECT:
                imageRes = R.drawable.lemon_tree;
                textRes = R.string.lemon_tree_text;
                break;
            case SQUEEZE:
                imageRes = R.drawable.lemon_squeeze;
                textRes = R.string.lemon_squeeze_text;
                break;
            case DRINK:
                imageRes = R.drawable.lemon_drink;
                textRes = R.string.lemon_drink_text;
                break;
            default:
                imageRes = R.drawable.lemon_restart;
                textRes = R.string.lemon_restart_text;
                break;
        }

        lemonImage.setImageResource(imageRes);
        lemonImage.setContentDescription(getString(textRes));
        lemonText.setText(textRes);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("state", lemonadeState);
        outState.putInt("count", squeezeCount);
        outState.putInt("needed", squeezeNeeded);
    }
}