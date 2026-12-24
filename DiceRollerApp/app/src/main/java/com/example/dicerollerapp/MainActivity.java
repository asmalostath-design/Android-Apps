package com.example.dicerollerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // مصفوفة فيها الصور الست، الفهرس 0 = النرد 1 ... الفهرس 5 = النرد 6
    private final int[] diceImages = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };

    private ImageView diceImage;
    private final Random random = new Random();
    private int currentRoll = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        Button rollButton = findViewById(R.id.rollButton);

        // استرجاع الرقم لو انقلبت الشاشة
        if (savedInstanceState != null) {
            currentRoll = savedInstanceState.getInt("currentRoll", 1);
        }
        updateDiceImage();

        rollButton.setOnClickListener(v -> {
            currentRoll = random.nextInt(6) + 1; // رقم من 1 إلى 6
            updateDiceImage();
        });
    }

    private void updateDiceImage() {
        diceImage.setImageResource(diceImages[currentRoll - 1]);
        diceImage.setContentDescription(String.valueOf(currentRoll));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("currentRoll", currentRoll);
    }
}