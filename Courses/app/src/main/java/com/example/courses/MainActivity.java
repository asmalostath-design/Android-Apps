package com.example.courses;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // عمودين
        recyclerView.setAdapter(new TopicAdapter(loadTopics()));
    }

    private List<Topic> loadTopics() {
        List<Topic> list = new ArrayList<>();
        list.add(new Topic("Architecture", 58, R.drawable.architecture));
        list.add(new Topic("Automotive", 30, R.drawable.automotive));
        list.add(new Topic("Biology", 90, R.drawable.biology));
        list.add(new Topic("Crafts", 121, R.drawable.crafts));
        list.add(new Topic("Business", 78, R.drawable.business));
        list.add(new Topic("Culinary", 118, R.drawable.culinary));
        list.add(new Topic("Design", 423, R.drawable.design));
        list.add(new Topic("Ecology", 28, R.drawable.ecology));
        list.add(new Topic("Engineering", 67, R.drawable.engineering));
        list.add(new Topic("Fashion", 92, R.drawable.fashion));
        list.add(new Topic("Finance", 100, R.drawable.finance));
        list.add(new Topic("Film", 165, R.drawable.film));
        list.add(new Topic("Gaming", 37, R.drawable.gaming));
        list.add(new Topic("Geology", 290, R.drawable.geology));
        return list;
    }
}