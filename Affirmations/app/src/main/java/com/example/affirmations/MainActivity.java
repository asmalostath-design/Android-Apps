package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AffirmationAdapter(loadAffirmations()));
    }

    private List<Affirmation> loadAffirmations() {
        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation("I am strong.", R.drawable.image1));
        list.add(new Affirmation("I believe in myself.", R.drawable.image2));
        list.add(new Affirmation("Each day is a new opportunity to grow and be a better version of myself.", R.drawable.image3));
        list.add(new Affirmation("Every challenge in my life is an opportunity to learn from.", R.drawable.image4));
        list.add(new Affirmation("I have so much to be grateful for.", R.drawable.image5));
        list.add(new Affirmation("Good things are always coming into my life.", R.drawable.image6));
        list.add(new Affirmation("New opportunities await me at every turn.", R.drawable.image7));
        list.add(new Affirmation("I have the courage to follow my heart.", R.drawable.image8));
        list.add(new Affirmation("Things will unfold at precisely the right time.", R.drawable.image9));
        list.add(new Affirmation("I will be present in all the moments that this day brings.", R.drawable.image10));
        return list;
    }
}